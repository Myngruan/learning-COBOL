package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Objects;

/**
 * Serviço de aplicação principal para o programa COBOL INCLUINDOREGISTROS.
 * Orquestra a leitura de um arquivo de entrada, processamento de registros e
 * gravação em um arquivo de saída.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Incluindoregistros.java
 */
public class Incluindoregistros {

    private final RegistroRepository registroRepository;
    private final ProcessamentoService processamentoService;
    private final ConsoleLogger consoleLogger;

    /**
     * Construtor que inicializa os serviços e repositórios necessários.
     */
    public Incluindoregistros() {
        this.registroRepository = new RegistroRepository("ENTRADA.DAT", "SAIDA.DAT");
        this.processamentoService = new ProcessamentoService();
        this.consoleLogger = new ConsoleLogger();
    }

    /**
     * Orquestra o fluxo de alto nível, correspondendo ao parágrafo 1000-PRINCIPAL do COBOL.
     * Este método não contém regras de negócio, apenas coordena as operações.
     */
    public void run() {
        // Corresponde a 1100-INICIALIZA
        initialize();

        // Corresponde a 1200-PROCESSA
        Contadores contadores = processRecords();

        // Corresponde a 1300-FINALIZA
        finalizeProcessing(contadores);
    }

    /**
     * Ponto de entrada da aplicação.
     * Apenas instancia o serviço de aplicação e invoca o método run.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Incluindoregistros().run();
    }

    /**
     * Etapa de inicialização: exibe mensagem inicial e abre os arquivos.
     */
    private void initialize() {
        consoleLogger.logInicio();
        try {
            registroRepository.openFiles();
        } catch (IOException e) {
            consoleLogger.logErro("Falha ao abrir arquivos: " + e.getMessage());
            System.exit(1); // Termina a execução em caso de erro de I/O na abertura.
        }
    }

    /**
     * Processa todos os registros do arquivo de entrada em um loop.
     * @return Um objeto Contadores com o total de registros lidos e gravados.
     */
    private Contadores processRecords() {
        Contadores contadores = new Contadores();
        Registro registroEntrada;

        try {
            // Loop corresponde a PERFORM UNTIL WS-EOF = 'S'
            while ((registroEntrada = registroRepository.readNext()) != null) {
                contadores.incrementarLidos();

                // Corresponde a 2000-PROCESSA-REGISTRO
                BigDecimal valorAjustado = processamentoService.aplicarAjuste(registroEntrada.getValor());
                String valorFormatado = processamentoService.formatarValorParaRelatorio(valorAjustado);

                RegistroSaida registroSaida = new RegistroSaida(
                    registroEntrada.getCodigo(),
                    registroEntrada.getNome(),
                    valorFormatado
                );

                registroRepository.write(registroSaida);
                contadores.incrementarGravados();
            }
        } catch (IOException e) {
            consoleLogger.logErro("Erro durante o processamento de registros: " + e.getMessage());
        }
        return contadores;
    }

    /**
     * Etapa de finalização: fecha os arquivos e exibe o resumo do processamento.
     * @param contadores Os contadores de registros lidos e gravados.
     */
    private void finalizeProcessing(Contadores contadores) {
        try {
            registroRepository.closeFiles();
        } catch (IOException e) {
            consoleLogger.logErro("Aviso: Falha ao fechar arquivos: " + e.getMessage());
        }
        consoleLogger.logFim(contadores.getLidos(), contadores.getGravados());
    }
}

// ── Entidade de Domínio ── SEM "public" (package-private) ──────────────────
/**
 * Representa um registro de entrada (REG-ENTRADA).
 * É um Value Object, pois seu valor é definido por seus atributos.
 */
final class Registro {
    private final int codigo;    // Mapeia ENT-CODIGO PIC 9(05)
    private final String nome;   // Mapeia ENT-NOME PIC X(30)
    private final BigDecimal valor; // Mapeia ENT-VALOR PIC S9(07)V99

    Registro(int codigo, String nome, BigDecimal valor) {
        this.codigo = codigo;
        this.nome = Objects.requireNonNull(nome, "Nome não pode ser nulo");
        this.valor = Objects.requireNonNull(valor, "Valor não pode ser nulo");
    }

    int getCodigo() {
        return codigo;
    }

    String getNome() {
        return nome;
    }

    BigDecimal getValor() {
        return valor;
    }
}

// ── Value Object para Saída ── SEM "public" (package-private) ──────────────
/**
 * Representa um registro de saída (REG-SAIDA) pronto para ser escrito.
 */
final class RegistroSaida {
    private final int codigo;           // Mapeia SAI-CODIGO PIC 9(05)
    private final String nome;          // Mapeia SAI-NOME PIC X(30)
    private final String valorFormatado; // Mapeia SAI-VALOR-FORMATADO PIC X(15)

    RegistroSaida(int codigo, String nome, String valorFormatado) {
        this.codigo = codigo;
        this.nome = nome;
        this.valorFormatado = valorFormatado;
    }

    /**
     * Formata o objeto em uma string de largura fixa para o arquivo de saída.
     * @return A linha formatada.
     */
    String toFileFormat() {
        // %-30s para preencher com espaços à direita (left-align)
        // %05d para preencher com zeros à esquerda
        // %15s para preencher com espaços à esquerda (right-align)
        return String.format("%05d%-30s%15s", codigo, nome, valorFormatado);
    }
}

// ── Repositório ── SEM "public" (package-private) ───────────────────────────
/**
 * Responsável por toda a interação com os arquivos de entrada e saída.
 * Isola a lógica de I/O do resto da aplicação.
 */
class RegistroRepository {
    private final String inputFile;
    private final String outputFile;
    private BufferedReader reader;
    private BufferedWriter writer;

    RegistroRepository(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
    }

    /**
     * Abre os arquivos de entrada e saída. Corresponde a OPEN INPUT/OUTPUT.
     * @throws IOException se ocorrer um erro ao abrir os arquivos.
     */
    void openFiles() throws IOException {
        reader = Files.newBufferedReader(Paths.get(inputFile));
        writer = Files.newBufferedWriter(Paths.get(outputFile));
    }

    /**
     * Lê a próxima linha do arquivo de entrada e a converte em um objeto Registro.
     * @return Um objeto Registro ou null se o fim do arquivo for alcançado (AT END).
     * @throws IOException se ocorrer um erro de leitura.
     */
    Registro readNext() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return null; // Corresponde a AT END
        }
        return parseLineToRegistro(line);
    }

    /**
     * Escreve um registro formatado no arquivo de saída. Corresponde a WRITE.
     * @param registro O registro de saída a ser escrito.
     * @throws IOException se ocorrer um erro de escrita.
     */
    void write(RegistroSaida registro) throws IOException {
        writer.write(registro.toFileFormat());
        writer.newLine();
    }

    /**
     * Fecha os arquivos. Corresponde a CLOSE.
     * @throws IOException se ocorrer um erro ao fechar os arquivos.
     */
    void closeFiles() throws IOException {
        if (reader != null) {
            reader.close();
        }
        if (writer != null) {
            writer.close();
        }
    }

    /**
     * Converte uma linha de texto do arquivo de entrada em um objeto Registro.
     * @param line A linha lida do arquivo.
     * @return O objeto Registro populado.
     */
    private Registro parseLineToRegistro(String line) {
        // Garante que a linha tenha o tamanho esperado para evitar StringIndexOutOfBoundsException
        String paddedLine = String.format("%-44s", line);

        String codigoStr = paddedLine.substring(0, 5);
        String nome = paddedLine.substring(5, 35).trim();
        String valorStr = paddedLine.substring(35, 44);

        int codigo = Integer.parseInt(codigoStr);
        // Converte S9(07)V99 para BigDecimal. Ex: "000123456" -> 1234.56
        BigDecimal valor = new BigDecimal(valorStr).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        return new Registro(codigo, nome, valor);
    }
}

// ── Serviço de Domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula as regras de negócio do programa.
 */
class ProcessamentoService {

    private final DecimalFormat formatadorValor;

    ProcessamentoService() {
        // Formato COBOL: Z.ZZZ.ZZ9,99-
        // O padrão Java correspondente usa ',' para agrupamento e '.' para decimal.
        // O símbolo negativo é tratado separadamente para corresponder ao trailing minus.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.of("pt", "BR"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        this.formatadorValor = new DecimalFormat("#.##0,00", symbols);
        this.formatadorValor.setMinimumFractionDigits(2);
        this.formatadorValor.setPositiveSuffix(" "); // Adiciona espaço para positivos
        this.formatadorValor.setNegativeSuffix("-"); // Adiciona '-' para negativos
    }

    /**
     * Aplica a regra de negócio de ajuste de valor.
     * Corresponde a: COMPUTE WS-VALOR-TEMP = WS-VALOR-TEMP * 1.10.
     * @param valorOriginal O valor a ser ajustado.
     * @return O novo valor com o ajuste aplicado.
     */
    BigDecimal aplicarAjuste(BigDecimal valorOriginal) {
        return valorOriginal.multiply(new BigDecimal("1.10")).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Formata um valor BigDecimal para a representação de string do relatório.
     * Corresponde a: MOVE WS-VALOR-TEMP TO WS-VALOR-EDITADO.
     * @param valor O valor a ser formatado.
     * @return A string formatada.
     */
    String formatarValorParaRelatorio(BigDecimal valor) {
        // O formatador já lida com o sinal no sufixo.
        // Para negativos, ele usará o valor absoluto e adicionará o sufixo negativo.
        return formatadorValor.format(valor.abs());
    }
}

// ── Classe Auxiliar de Log ── SEM "public" (package-private) ───────────────
/**
 * Responsável por exibir mensagens no console. Isola as operações de DISPLAY.
 */
class ConsoleLogger {
    void logInicio() {
        System.out.println("INICIO DO PROCESSAMENTO - INCLUINDO REGISTROS");
    }

    void logFim(int lidos, int gravados) {
        System.out.println("FIM DO PROCESSAMENTO");
        System.out.println("REGISTROS LIDOS: " + lidos);
        System.out.println("REGISTROS GRAVADOS: " + gravados);
    }

    void logErro(String mensagem) {
        System.err.println("ERRO: " + mensagem);
    }
}

// ── Classe Auxiliar de Estado ── SEM "public" (package-private) ────────────
/**
 * Armazena os contadores de processamento, correspondendo a WS-CONTADORES.
 */
class Contadores {
    private int lidos = 0;
    private int gravados = 0;

    void incrementarLidos() {
        this.lidos++;
    }

    void incrementarGravados() {
        this.gravados++;
    }

    int getLidos() {
        return lidos;
    }

    int getGravados() {
        return gravados;
    }
}