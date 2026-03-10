package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Optional;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB12.
 * Orquestra a leitura de transações, o processamento e a geração de um relatório de saída.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob12.java
 */
public class Progcob12 {

    private final TransactionFileHandler fileHandler;
    private final TransactionProcessingService processingService;

    /**
     * Construtor que inicializa os serviços necessários.
     */
    public Progcob12() {
        this.fileHandler = new TransactionFileHandler("ENTRADA.DAT", "SAIDA.DAT");
        this.processingService = new TransactionProcessingService();
    }

    /**
     * Ponto de entrada para a execução do programa.
     * Instancia o serviço de aplicação e invoca o método run.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        Progcob12 app = new Progcob12();
        app.run();
    }

    /**
     * Orquestra o fluxo de alto nível do programa:
     * 1. Abre os arquivos de entrada e saída.
     * 2. Lê os registros de transação em um loop.
     * 3. Processa cada transação para calcular o novo saldo.
     * 4. Escreve o resultado formatado no arquivo de saída.
     * 5. Fecha os arquivos.
     */
    public void run() {
        try {
            fileHandler.openFiles();
            // COBOL: PERFORM 100-INICIO THRU 100-FIM.
            // COBOL: PERFORM 200-PROCESSA THRU 200-FIM UNTIL WS-EOF = 'S'.
            // COBOL: PERFORM 300-FINALIZA THRU 300-FIM.
            processAllTransactions();
        } catch (IOException e) {
            System.err.println("Erro de I/O ao processar arquivos: " + e.getMessage());
        } finally {
            fileHandler.closeFiles();
        }
    }

    /**
     * Loop principal de processamento, lendo e processando cada registro.
     * Corresponde ao parágrafo 200-PROCESSA do COBOL.
     */
    private void processAllTransactions() throws IOException {
        Optional<TransactionRecord> recordOpt;
        while ((recordOpt = fileHandler.readTransactionRecord()).isPresent()) {
            TransactionRecord record = recordOpt.get();
            TransactionResult result = processingService.process(record);
            fileHandler.writeReportLine(result);
        }
    }
}

// ── Value Object ── SEM "public" (package-private) ──────────────────────────
/**
 * Representa um registro de transação lido do arquivo de entrada (ENTRADA.DAT).
 * É um objeto de valor imutável.
 * Corresponde à estrutura REG-ENTRADA na FD ENTRADA.
 */
record TransactionRecord(
    String customerName,
    BigDecimal initialBalance,
    int transactionCode,
    BigDecimal transactionValue
) {}

// ── Value Object ── SEM "public" (package-private) ──────────────────────────
/**
 * Representa o resultado do processamento de uma transação.
 * Contém todos os dados necessários para gerar uma linha no relatório de saída.
 * É um objeto de valor imutável.
 */
record TransactionResult(
    String customerName,
    BigDecimal initialBalance,
    String transactionType,
    BigDecimal transactionValue,
    BigDecimal finalBalance
) {}

// ── Serviço de Domínio ── SEM "public" (package-private) ───────────────────
/**
 * Encapsula a lógica de negócio principal para processar uma transação.
 * Corresponde à lógica dentro do parágrafo 200-PROCESSA.
 */
class TransactionProcessingService {

    private static final int CREDIT_CODE = 1;
    private static final int DEBIT_CODE = 2;

    /**
     * Processa um registro de transação e retorna o resultado.
     * @param record O registro de transação a ser processado.
     * @return Um TransactionResult com o saldo calculado e o tipo de transação.
     */
    public TransactionResult process(TransactionRecord record) {
        BigDecimal finalBalance;
        String transactionType;

        // COBOL: IF COD-TRANS-ENT = 1 ... ELSE IF COD-TRANS-ENT = 2 ...
        if (record.transactionCode() == CREDIT_CODE) {
            // COBOL: ADD VALOR-TRANS-ENT TO SALDO-ENT GIVING WS-SALDO-ATUAL.
            finalBalance = record.initialBalance().add(record.transactionValue());
            transactionType = "CREDITO";
        } else if (record.transactionCode() == DEBIT_CODE) {
            // COBOL: SUBTRACT VALOR-TRANS-ENT FROM SALDO-ENT GIVING WS-SALDO-ATUAL.
            finalBalance = record.initialBalance().subtract(record.transactionValue());
            transactionType = "DEBITO";
        } else {
            // COBOL: ELSE MOVE SALDO-ENT TO WS-SALDO-ATUAL.
            finalBalance = record.initialBalance();
            transactionType = "INVALIDO"; // Tipo de transação desconhecido
        }

        return new TransactionResult(
            record.customerName(),
            record.initialBalance(),
            transactionType,
            record.transactionValue(),
            finalBalance
        );
    }
}

// ── Repositório / File Handler ── SEM "public" (package-private) ───────────
/**
 * Responsável por toda a interação com os arquivos de entrada e saída.
 * Encapsula a complexidade de ler dados de formato fixo e escrever relatórios formatados.
 */
class TransactionFileHandler {

    private final String inputFile;
    private final String outputFile;
    private final ReportFormatter reportFormatter;
    private BufferedReader reader;
    private BufferedWriter writer;

    TransactionFileHandler(String inputFile, String outputFile) {
        this.inputFile = inputFile;
        this.outputFile = outputFile;
        this.reportFormatter = new ReportFormatter();
    }

    /**
     * Abre os arquivos de entrada e saída.
     * Corresponde a OPEN INPUT ENTRADA e OPEN OUTPUT SAIDA.
     */
    public void openFiles() throws IOException {
        reader = new BufferedReader(new FileReader(inputFile));
        writer = new BufferedWriter(new FileWriter(outputFile));
    }

    /**
     * Fecha os arquivos, garantindo que os recursos sejam liberados.
     * Corresponde a CLOSE ENTRADA, SAIDA.
     */
    public void closeFiles() {
        try {
            if (reader != null) {
                reader.close();
            }
        } catch (IOException e) {
            System.err.println("Erro ao fechar arquivo de entrada: " + e.getMessage());
        }
        try {
            if (writer != null) {
                writer.close();
            }
        } catch (IOException e) {
            System.err.println("Erro ao fechar arquivo de saída: " + e.getMessage());
        }
    }

    /**
     * Lê um único registro do arquivo de entrada e o converte em um objeto TransactionRecord.
     * Corresponde a READ ENTRADA AT END MOVE 'S' TO WS-EOF.
     * @return Um Optional contendo o TransactionRecord se a leitura for bem-sucedida, ou um Optional vazio se o fim do arquivo for alcançado.
     */
    public Optional<TransactionRecord> readTransactionRecord() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return Optional.empty(); // Fim do arquivo (WS-EOF = 'S')
        }
        return Optional.of(parseRecord(line));
    }

    /**
     * Escreve uma linha formatada no arquivo de relatório de saída.
     * Corresponde a WRITE REG-SAIDA FROM WS-REG-SAIDA.
     * @param result O resultado da transação a ser formatado e escrito.
     */
    public void writeReportLine(TransactionResult result) throws IOException {
        String formattedLine = reportFormatter.formatLine(result);
        writer.write(formattedLine);
        writer.newLine();
    }

    /**
     * Converte uma linha de texto de formato fixo em um objeto TransactionRecord.
     * @param line A linha lida do arquivo.
     * @return Um objeto TransactionRecord populado.
     */
    private TransactionRecord parseRecord(String line) {
        // Garante que a linha tenha o comprimento esperado para evitar StringIndexOutOfBoundsException
        String paddedLine = String.format("%-42s", line);

        // COBOL: NOME-ENT PIC X(20).
        String customerName = paddedLine.substring(0, 20).trim();
        // COBOL: SALDO-ENT PIC 9(08)V99.
        BigDecimal initialBalance = parseCobolNumeric(paddedLine.substring(20, 30));
        // COBOL: COD-TRANS-ENT PIC 9(02).
        int transactionCode = Integer.parseInt(paddedLine.substring(30, 32));
        // COBOL: VALOR-TRANS-ENT PIC 9(08)V99.
        BigDecimal transactionValue = parseCobolNumeric(paddedLine.substring(32, 42));

        return new TransactionRecord(customerName, initialBalance, transactionCode, transactionValue);
    }

    /**
     * Converte uma string numérica no formato COBOL (ex: "0000150000" para 1500.00) em um BigDecimal.
     * @param cobolNumber A string numérica de 10 dígitos.
     * @return O valor correspondente em BigDecimal.
     */
    private BigDecimal parseCobolNumeric(String cobolNumber) {
        String integerPart = cobolNumber.substring(0, 8);
        String fractionalPart = cobolNumber.substring(8, 10);
        return new BigDecimal(integerPart + "." + fractionalPart);
    }
}

// ── Serviço de Domínio / Utilitário ── SEM "public" (package-private) ──────
/**
 * Responsável por formatar um objeto TransactionResult em uma string de relatório.
 * Isola a lógica de formatação de apresentação da lógica de I/O.
 * Corresponde à montagem da área WS-REG-SAIDA.
 */
class ReportFormatter {

    private final DecimalFormat moneyFormatter;

    public ReportFormatter() {
        // Configura o formatador para replicar a máscara COBOL "Z.ZZZ.ZZ9,99"
        // Locale pt_BR usa '.' como separador de milhar e ',' como separador decimal.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.of("pt", "BR"));
        this.moneyFormatter = new DecimalFormat("###,##0.00", symbols);
    }

    /**
     * Formata um TransactionResult em uma única linha de string para o relatório.
     * @param result O objeto de resultado da transação.
     * @return A linha formatada do relatório.
     */
    public String formatLine(TransactionResult result) {
        // COBOL: MOVE NOME-ENT TO NOME-SAI.
        String name = result.customerName();
        // COBOL: MOVE SALDO-ENT TO SALDO-ANT-SAI.
        String initialBalance = formatAndPadMoney(result.initialBalance());
        // COBOL: MOVE "CREDITO" / "DEBITO" TO TIPO-TRANS-SAI.
        String transactionType = result.transactionType();
        // COBOL: MOVE VALOR-TRANS-ENT TO VALOR-TRANS-SAI.
        String transactionValue = formatAndPadMoney(result.transactionValue());
        // COBOL: MOVE WS-SALDO-ATUAL TO SALDO-ATUAL-SAI.
        String finalBalance = formatAndPadMoney(result.finalBalance());

        // Monta a linha final com espaçamento fixo, similar ao WS-REG-SAIDA
        return String.format("%-20s  %s  %-10s  %s  %s",
            name,
            initialBalance,
            transactionType,
            transactionValue,
            finalBalance
        );
    }

    /**
     * Formata um valor BigDecimal e o preenche com espaços à esquerda para corresponder
     * ao tamanho do campo no relatório COBOL (12 caracteres).
     * @param value O valor a ser formatado.
     * @return A string formatada e preenchida.
     */
    private String formatAndPadMoney(BigDecimal value) {
        String formatted = moneyFormatter.format(value);
        // PIC Z.ZZZ.ZZ9,99 tem 12 caracteres de largura
        return String.format("%12s", formatted);
    }
}