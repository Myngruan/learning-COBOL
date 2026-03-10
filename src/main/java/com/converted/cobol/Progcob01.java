package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB01.
 * Orquestra a leitura de um arquivo de clientes, o processamento e a geração de um relatório.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob01.java
 */
public class Progcob01 {

    private final CustomerRepository customerRepository;
    private final CustomerReportService customerReportService;
    private final ReportWriter reportWriter;

    /**
     * Construtor que inicializa os serviços e repositórios necessários.
     */
    public Progcob01() {
        // Injeção de dependência manual para os componentes do sistema.
        this.customerRepository = new CustomerRepository("CADCLI.DAT");
        this.customerReportService = new CustomerReportService();
        this.reportWriter = new ReportWriter("RELCLI.TXT");
    }

    /**
     * Orquestra o fluxo de alto nível do programa, seguindo a lógica da PROCEDURE DIVISION.
     * 1. Inicializa o processo.
     * 2. Carrega os dados dos clientes.
     * 3. Gera o conteúdo do relatório.
     * 4. Escreve o relatório em um arquivo.
     * 5. Finaliza e exibe estatísticas.
     */
    public void run() {
        System.out.println("INICIO DO PROCESSAMENTO DO PROGCOB01");
        try {
            // Corresponde a PERFORM 2200-PROCESSAR (leitura e processamento em loop)
            List<Customer> customers = customerRepository.loadAll();

            // Corresponde a 2210-MONTA-DETALHE (lógica de formatação)
            ReportData report = customerReportService.generateReport(customers);

            // Corresponde a WRITE REG-REL (escrita no arquivo de saída)
            reportWriter.write(report);

            // Corresponde a 2300-FINALIZAR (exibição de totais)
            displaySummary(customers.size(), report.detailLines().size());

        } catch (IOException e) {
            System.err.println("ERRO CRITICO DURANTE O PROCESSAMENTO: " + e.getMessage());
            // Em um sistema real, logaríamos o stack trace.
            // e.printStackTrace();
        } finally {
            System.out.println("FIM DO PROCESSAMENTO DO PROGCOB01");
        }
    }

    /**
     * Exibe a mensagem de resumo, análoga à seção 2300-FINALIZAR.
     * @param recordsRead Número de registros lidos.
     * @param recordsWritten Número de registros escritos.
     */
    private void displaySummary(int recordsRead, int recordsWritten) {
        String summaryMessage = String.format("REGISTROS LIDOS: %05d | REGISTROS ESCRITOS: %05d", recordsRead, recordsWritten);
        System.out.println(summaryMessage);
    }

    /**
     * Ponto de entrada da aplicação.
     * Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        // Simula a criação de um arquivo de entrada para o exemplo funcionar.
        createSampleInputFile();
        new Progcob01().run();
    }

    /**
     * Método auxiliar para criar um arquivo de entrada de exemplo (CADCLI.DAT).
     * Em um ambiente real, este arquivo já existiria.
     */
    private static void createSampleInputFile() {
        String content =
            "00001JOAO DA SILVA                        RUA DAS FLORES, 123                  (11)9999-8888  198001152023102000150000000075050\n" +
            "00002MARIA OLIVEIRA SANTOS                AV. PAULISTA, 1000 - APTO 55         (11)8888-7777  1992052020231101000250000000120000\n" +
            "00003PEDRO ALVES PEREIRA                  PRACA DA SE, S/N                     (21)7777-6666  1975113020230915000080000000000000\n" +
            "00004ANA CLARA SOUZA                      RODOVIA ANHANGUERA, KM 30            (19)6666-5555  2001022820231110000500000000450075\n";
        try {
            Files.write(Paths.get("CADCLI.DAT"), content.getBytes());
        } catch (IOException e) {
            System.err.println("Falha ao criar arquivo de entrada de exemplo: " + e.getMessage());
        }
    }
}

// ── Entidade de Domínio ── SEM "public" (package-private) ──────────────────
/**
 * Entidade que representa um Cliente (REG-CLI).
 * Contém os dados de um cliente lidos do arquivo de entrada.
 * É um record para imutabilidade e concisão.
 *
 * @param id Código do cliente (CLI-CODIGO).
 * @param name Nome do cliente (CLI-NOME).
 * @param address Endereço do cliente (CLI-ENDERECO).
 * @param phone Telefone do cliente (CLI-TELEFONE).
 * @param birthDate Data de nascimento (CLI-DATA-NASC).
 * @param lastPurchaseDate Data da última compra (CLI-DATA-ULT-COMPRA).
 * @param purchaseLimit Limite de compras (CLI-LIMITE-COMPRAS).
 * @param balance Saldo devedor (CLI-SALDO-DEVEDOR).
 */
record Customer(
    String id,
    String name,
    String address,
    String phone,
    String birthDate,
    String lastPurchaseDate,
    BigDecimal purchaseLimit,
    BigDecimal balance
) {
    // Construtor canônico implícito é suficiente.
}

// ── Repositório ── SEM "public" (package-private) ───────────────────────────
/**
 * Responsável por ler os dados do arquivo de clientes (CADCLI).
 * Encapsula os detalhes de I/O e parsing do arquivo de entrada.
 */
class CustomerRepository {
    private final String inputFileName;

    CustomerRepository(String inputFileName) {
        this.inputFileName = Objects.requireNonNull(inputFileName);
    }

    /**
     * Carrega todos os registros de clientes do arquivo de entrada.
     * Corresponde ao loop principal em 2200-PROCESSAR.
     *
     * @return Uma lista de entidades {@link Customer}.
     * @throws IOException Se ocorrer um erro de leitura do arquivo.
     */
    List<Customer> loadAll() throws IOException {
        List<Customer> customers = new ArrayList<>();
        // Corresponde a OPEN INPUT CADCLI e CLOSE CADCLI
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(inputFileName))) {
            String line;
            // Corresponde a READ CADCLI e ao loop PERFORM UNTIL WS-EOF = 'S'
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                customers.add(parseLine(line));
            }
        }
        return customers;
    }

    /**
     * Converte uma linha do arquivo de entrada em um objeto Customer.
     * @param line A linha de texto do arquivo.
     * @return Um objeto {@link Customer} populado.
     */
    private Customer parseLine(String line) {
        // Mapeamento dos campos do REG-CLI usando substring
        return new Customer(
            line.substring(0, 5),                               // CLI-CODIGO
            line.substring(5, 45).trim(),                       // CLI-NOME
            line.substring(45, 95).trim(),                      // CLI-ENDERECO
            line.substring(95, 110).trim(),                     // CLI-TELEFONE
            line.substring(110, 118),                           // CLI-DATA-NASC
            line.substring(118, 126),                           // CLI-DATA-ULT-COMPRA
            parseDecimal(line.substring(126, 135), 2), // CLI-LIMITE-COMPRAS (9(7)V99)
            parseDecimal(line.substring(135, 144), 2)  // CLI-SALDO-DEVEDOR (9(7)V99)
        );
    }

    /**
     * Converte uma string numérica (sem ponto decimal) em um BigDecimal.
     * @param value A string a ser convertida.
     * @param scale O número de casas decimais.
     * @return O valor como {@link BigDecimal}.
     */
    private BigDecimal parseDecimal(String value, int scale) {
        return new BigDecimal(value).movePointLeft(scale);
    }
}

// ── Serviço de Domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula as regras de negócio para a geração do relatório de clientes.
 * Responsável por formatar cabeçalhos, linhas de detalhe e rodapés.
 */
class CustomerReportService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormatSymbols SYMBOLS = new DecimalFormatSymbols(new Locale("pt", "BR"));
    private static final DecimalFormat CURRENCY_FORMATTER = new DecimalFormat("#,##0.00", SYMBOLS);

    /**
     * Gera os dados completos do relatório a partir de uma lista de clientes.
     * Corresponde à lógica de 2100-INICIALIZAR (cabeçalho) e 2210-MONTA-DETALHE.
     *
     * @param customers A lista de clientes a ser processada.
     * @return Um objeto {@link ReportData} contendo o relatório formatado.
     */
    ReportData generateReport(List<Customer> customers) {
        String header = createHeader();
        List<String> detailLines = new ArrayList<>();
        for (Customer customer : customers) {
            detailLines.add(formatDetailLine(customer));
        }
        // Este programa COBOL não tem um rodapé, mas a estrutura permite.
        return new ReportData(header, detailLines);
    }

    /**
     * Cria o cabeçalho do relatório, análogo a WS-CABECALHO-1 e WS-CABECALHO-2.
     * @return O cabeçalho formatado como uma string.
     */
    private String createHeader() {
        String currentDate = LocalDate.now().format(DATE_FORMATTER);
        String header1 = String.format("RELATORIO DE CLIENTES - EMITIDO EM: %s", currentDate);
        String header2 = "-----------------------------------------------------------------------------------------";
        String header3 = String.format("%-5s %-40s %15s %15s", "COD.", "NOME DO CLIENTE", "LIMITE CRED.", "SALDO DEV.");
        String header4 = "-----------------------------------------------------------------------------------------";
        return header1 + "\n" + header2 + "\n" + header3 + "\n" + header4;
    }

    /**
     * Formata uma linha de detalhe do relatório para um único cliente.
     * Corresponde à lógica de MOVEs em 2210-MONTA-DETALHE.
     *
     * @param customer O cliente para o qual a linha será gerada.
     * @return A linha de detalhe formatada.
     */
    private String formatDetailLine(Customer customer) {
        // Corresponde a MOVE CLI-CODIGO TO DET-CODIGO, etc.
        String formattedLimit = CURRENCY_FORMATTER.format(customer.purchaseLimit());
        String formattedBalance = CURRENCY_FORMATTER.format(customer.balance());

        return String.format("%-5s %-40.40s %15s %15s",
            customer.id(),
            customer.name(),
            formattedLimit,
            formattedBalance
        );
    }
}

// ── Value Object / DTO ── SEM "public" (package-private) ───────────────────
/**
 * Um Value Object (ou Data Transfer Object) que encapsula os dados de um relatório.
 * Contém o cabeçalho e a lista de linhas de detalhe.
 *
 * @param header O cabeçalho completo do relatório.
 * @param detailLines As linhas de detalhe do relatório.
 */
record ReportData(String header, List<String> detailLines) {
    // Construtor canônico implícito é suficiente.
}

// ── Manipulador de I/O ── SEM "public" (package-private) ───────────────────
/**
 * Responsável por escrever o conteúdo de um relatório em um arquivo de saída (RELCLI).
 * Isola completamente a lógica de escrita em disco.
 */
class ReportWriter {
    private final String outputFileName;

    ReportWriter(String outputFileName) {
        this.outputFileName = Objects.requireNonNull(outputFileName);
    }

    /**
     * Escreve os dados do relatório no arquivo de saída.
     * Corresponde a OPEN OUTPUT RELCLI, WRITE REG-REL e CLOSE RELCLI.
     *
     * @param report O objeto {@link ReportData} a ser escrito.
     * @throws IOException Se ocorrer um erro durante a escrita do arquivo.
     */
    void write(ReportData report) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(outputFileName))) {
            // Escreve o cabeçalho
            writer.write(report.header());
            writer.newLine();

            // Escreve as linhas de detalhe
            for (String line : report.detailLines()) {
                writer.write(line);
                writer.newLine();
            }
        }
    }
}