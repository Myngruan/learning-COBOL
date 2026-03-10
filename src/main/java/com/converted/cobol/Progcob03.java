package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Optional;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB03.
 * Orquestra a leitura de um arquivo de operações, o processamento dos cálculos
 * e a gravação de um relatório de saída.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob03.java
 */
public class Progcob03 {

    private final OperationRecordReader recordReader;
    private final ReportWriter reportWriter;
    private final CalculationService calculationService;

    /**
     * Constrói o serviço de aplicação, inicializando seus colaboradores.
     */
    public Progcob03() {
        this.recordReader = new OperationRecordReader("ENTRADA.DAT");
        this.reportWriter = new ReportWriter("SAIDA.DAT");
        this.calculationService = new CalculationService();
    }

    /**
     * Orquestra o fluxo de alto nível, correspondendo ao parágrafo 000-PRINCIPAL do COBOL.
     * Este método não contém regras de negócio.
     */
    public void run() {
        try {
            initialize();
            processAllRecords();
        } catch (IOException e) {
            System.err.println("Erro de I/O durante a execução: " + e.getMessage());
        } finally {
            finalizeProcessing();
        }
    }

    /**
     * Corresponde ao parágrafo 100-INICIALIZAR.
     * Prepara os recursos, como a criação de um arquivo de entrada de exemplo e a abertura dos arquivos.
     * @throws IOException se houver um erro ao abrir os arquivos.
     */
    private void initialize() throws IOException {
        createDummyInputFileIfNotExists();
        recordReader.open();
        reportWriter.open();
    }

    /**
     * Corresponde ao laço principal do parágrafo 200-PROCESSAR.
     * Lê registros um a um, processa e grava o resultado até o fim do arquivo.
     * @throws IOException se houver um erro de leitura ou escrita.
     */
    private void processAllRecords() throws IOException {
        Optional<OperationRecord> recordOpt;
        while ((recordOpt = recordReader.readNext()).isPresent()) {
            OperationRecord record = recordOpt.get();
            CalculationResult result = calculationService.calculate(record);
            reportWriter.writeResult(result);
        }
    }

    /**
     * Corresponde ao parágrafo 300-FINALIZAR.
     * Fecha os arquivos de entrada e saída.
     */
    private void finalizeProcessing() {
        try {
            recordReader.close();
        } catch (IOException e) {
            System.err.println("Erro ao fechar arquivo de entrada: " + e.getMessage());
        }
        try {
            reportWriter.close();
        } catch (IOException e) {
            System.err.println("Erro ao fechar arquivo de saída: " + e.getMessage());
        }
    }

    /**
     * Método utilitário para criar um arquivo de entrada de exemplo se ele não existir.
     * Facilita a execução do programa convertido.
     */
    private void createDummyInputFileIfNotExists() {
        File inputFile = new File("ENTRADA.DAT");
        if (!inputFile.exists()) {
            System.out.println("Arquivo ENTRADA.DAT não encontrado. Criando um arquivo de exemplo.");
            try (PrintWriter writer = new PrintWriter(new FileWriter(inputFile))) {
                writer.println("S0010000200"); // 100 + 200 = 300
                writer.println("U0050000150"); // 500 - 150 = 350
                writer.println("M0002500010"); // 25 * 10 = 250
                writer.println("D0100000005"); // 1000 / 5 = 200
                writer.println("D0012300000"); // 123 / 0 = 0 (Division by zero test)
            } catch (IOException e) {
                System.err.println("Falha ao criar arquivo de entrada de exemplo: " + e.getMessage());
            }
        }
    }

    /**
     * Ponto de entrada da aplicação. Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob03().run();
    }
}

// ── Value Object ── SEM "public" (package-private) ──────────────────────────
/**
 * Representa um único registro do arquivo de entrada (ENTRADA.DAT).
 * É um Value Object imutável, modelado como um record Java.
 * Corresponde à estrutura WS-REG-ENTRADA.
 *
 * @param operationType O tipo de operação ('S', 'U', 'M', 'D').
 * @param value1 O primeiro valor da operação.
 * @param value2 O segundo valor da operação.
 */
record OperationRecord(char operationType, BigDecimal value1, BigDecimal value2) {}

// ── Value Object ── SEM "public" (package-private) ──────────────────────────
/**
 * Representa o resultado de um cálculo, contendo o registro original e o valor calculado.
 * É um Value Object imutável.
 *
 * @param originalRecord O registro de operação que originou este resultado.
 * @param resultValue O valor BigDecimal resultante do cálculo.
 */
record CalculationResult(OperationRecord originalRecord, BigDecimal resultValue) {}

// ── Serviço de Domínio ── SEM "public" (package-private) ───────────────────
/**
 * Encapsula a lógica de negócio principal: os cálculos matemáticos.
 * Corresponde aos parágrafos 210-SOMAR, 220-SUBTRAIR, 230-MULTIPLICAR e 240-DIVIDIR.
 */
class CalculationService {

    /**
     * Executa o cálculo apropriado com base no tipo de operação do registro.
     * @param record O registro de operação a ser processado.
     * @return Um CalculationResult contendo o registro original e o resultado.
     */
    CalculationResult calculate(OperationRecord record) {
        BigDecimal result;

        // Corresponde ao EVALUATE WS-OPERACAO
        if (record.operationType() == 'S') {
            // 210-SOMAR
            result = record.value1().add(record.value2());
        } else if (record.operationType() == 'U') {
            // 220-SUBTRAIR
            result = record.value1().subtract(record.value2());
        } else if (record.operationType() == 'M') {
            // 230-MULTIPLICAR
            result = record.value1().multiply(record.value2());
        } else if (record.operationType() == 'D') {
            // 240-DIVIDIR
            if (record.value2().compareTo(BigDecimal.ZERO) == 0) {
                // IF WS-VALOR2 = ZERO
                result = BigDecimal.ZERO;
            } else {
                // ELSE
                // A variável COBOL WS-RESULTADO PIC S9(07)V99 implica 2 casas decimais.
                result = record.value1().divide(record.value2(), 2, RoundingMode.HALF_UP);
            }
        } else {
            // Operação desconhecida, tratando como zero para segurança.
            result = BigDecimal.ZERO;
        }

        return new CalculationResult(record, result);
    }
}

// ── Repositório / File Handler ── SEM "public" (package-private) ───────────
/**
 * Responsável pela leitura e parsing do arquivo de entrada (ENTRADA.DAT).
 * Abstrai os detalhes de I/O do arquivo de entrada.
 * Corresponde às operações READ no parágrafo 400-LER-ARQUIVO.
 */
class OperationRecordReader {

    private final String filePath;
    private BufferedReader reader;

    OperationRecordReader(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Abre o arquivo de entrada para leitura.
     * @throws IOException se o arquivo não puder ser aberto.
     */
    void open() throws IOException {
        this.reader = new BufferedReader(new FileReader(filePath));
    }

    /**
     * Lê a próxima linha do arquivo e a converte em um OperationRecord.
     * @return Um Optional contendo o registro, ou um Optional vazio se o fim do arquivo for alcançado.
     * @throws IOException se ocorrer um erro de leitura.
     */
    Optional<OperationRecord> readNext() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            // Corresponde ao AT END
            return Optional.empty();
        }
        return Optional.of(parseLine(line));
    }

    /**
     * Converte uma linha de texto em um objeto OperationRecord.
     * @param line A linha lida do arquivo.
     * @return O objeto OperationRecord correspondente.
     */
    private OperationRecord parseLine(String line) {
        // Layout do registro: X(1) 9(5) 9(5)
        char operationType = line.charAt(0);
        BigDecimal value1 = new BigDecimal(line.substring(1, 6));
        BigDecimal value2 = new BigDecimal(line.substring(6, 11));
        return new OperationRecord(operationType, value1, value2);
    }

    /**
     * Fecha o arquivo de entrada.
     * @throws IOException se ocorrer um erro ao fechar o leitor.
     */
    void close() throws IOException {
        if (reader != null) {
            reader.close();
        }
    }
}

// ── Repositório / File Handler ── SEM "public" (package-private) ───────────
/**
 * Responsável por formatar e escrever os resultados no arquivo de saída (SAIDA.DAT).
 * Abstrai os detalhes de I/O do arquivo de saída.
 * Corresponde às operações WRITE no parágrafo 500-GRAVAR-SAIDA.
 */
class ReportWriter {

    private final String filePath;
    private BufferedWriter writer;

    ReportWriter(String filePath) {
        this.filePath = filePath;
    }

    /**
     * Abre o arquivo de saída para escrita.
     * @throws IOException se o arquivo não puder ser aberto.
     */
    void open() throws IOException {
        this.writer = new BufferedWriter(new FileWriter(filePath));
    }

    /**
     * Formata e escreve uma linha no relatório de saída.
     * @param result O resultado do cálculo a ser escrito.
     * @throws IOException se ocorrer um erro de escrita.
     */
    void writeResult(CalculationResult result) throws IOException {
        OperationRecord record = result.originalRecord();

        // Formata os valores para corresponder ao layout do WS-REG-SAIDA
        String val1Str = String.format("%05d", record.value1().intValue());
        String val2Str = String.format("%05d", record.value2().intValue());

        // Formata o resultado para corresponder a PIC -9(07).99
        // %+11.2f -> + (sinal sempre visível), 11 (largura total), .2 (duas casas decimais), f (float/double)
        // Usamos Locale.US para garantir que o separador decimal seja '.'
        String resultStr = String.format(Locale.US, "%+11.2f", result.resultValue());

        // Monta a linha de saída final
        // LAYOUT: OP(1) + SPACE(5) + VAL1(5) + SPACE(5) + VAL2(5) + SPACE(5) + RESULT(11)
        String outputLine = String.format("%c     %s     %s     %s",
            record.operationType(),
            val1Str,
            val2Str,
            resultStr
        );

        writer.write(outputLine);
        writer.newLine();
    }

    /**
     * Fecha o arquivo de saída.
     * @throws IOException se ocorrer um erro ao fechar o escritor.
     */
    void close() throws IOException {
        if (writer != null) {
            writer.close();
        }
    }
}