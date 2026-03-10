package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB10.
 * Orquestra a leitura de um arquivo de compras de clientes, o processamento
 * dos dados e a geração de um relatório de saída com totais.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob10.java
 */
public class Progcob10 {

    private static final String INPUT_FILE_NAME = "ENTRADA.DAT";
    private static final String OUTPUT_FILE_NAME = "SAIDA.TXT";

    // Colaboradores declarados como package-private abaixo neste mesmo arquivo
    private final PurchaseRepository purchaseRepository;
    private final SalesReportService salesReportService;

    /**
     * Construtor do serviço de aplicação. Inicializa seus colaboradores.
     */
    public Progcob10() {
        // Injeção de dependência manual para manter o exemplo simples.
        this.purchaseRepository = new PurchaseRepository();
        this.salesReportService = new SalesReportService();
    }

    /**
     * Orquestra o fluxo de alto nível do programa: carregar dados, gerar relatório e finalizar.
     * Este método corresponde ao parágrafo 1000-PRINCIPAL do COBOL.
     */
    public void run() {
        // Simula a criação de um arquivo de entrada para o exemplo ser executável.
        createSampleInputFile();

        // Carrega todos os registros de compra do arquivo de entrada.
        List<Purchase> purchases = purchaseRepository.loadAllPurchases(INPUT_FILE_NAME);

        // Gera o relatório com base nos dados carregados.
        SalesReport report = salesReportService.generateReport(purchases, OUTPUT_FILE_NAME);

        // Exibe as estatísticas finais, correspondendo ao 2300-FINALIZAR.
        displayFinalStats(report);
    }

    /**
     * Ponto de entrada da aplicação Java.
     * Apenas instancia e executa o serviço de aplicação.
     *
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob10().run();
    }

    /**
     * Exibe as estatísticas finais do processamento no console.
     * Corresponde à seção DISPLAY do parágrafo 2300-FINALIZAR.
     *
     * @param report O relatório contendo as estatísticas.
     */
    private void displayFinalStats(SalesReport report) {
        System.out.println("REGISTROS LIDOS    : " + report.getRecordsRead());
        System.out.println("REGISTROS GRAVADOS : " + report.getRecordsWritten());
    }

    /**
     * Método auxiliar para criar um arquivo de entrada de exemplo,
     * permitindo que o programa seja executado de forma autônoma.
     */
    private void createSampleInputFile() {
        File inputFile = new File(INPUT_FILE_NAME);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile))) {
            writer.write("00001CLIENTE NOME UM      00015007520231025"); // 1500.75
            writer.newLine();
            writer.write("00002CLIENTE NOME DOIS    00002500020231026"); //  250.00
            writer.newLine();
            writer.write("00003CLIENTE NOME TRES    00123456720231027"); // 12345.67
            writer.newLine();
            writer.write("00004CLIENTE NOME QUATRO  00000099920231028"); //    9.99
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Erro ao criar arquivo de entrada de exemplo: " + e.getMessage());
        }
    }
}

// ── Entidade de Domínio (ou Value Object neste caso) ── SEM "public" ────────
/**
 * Representa um registro de compra lido do arquivo de entrada (REG-ENTRADA).
 * Como não possui um ciclo de vida complexo, atua mais como um Value Object.
 */
class Purchase {
    private final String customerId;
    private final String customerName;
    private final BigDecimal purchaseValue;
    private final String purchaseDate; // Mantido como String (YYYYMMDD)

    Purchase(String customerId, String customerName, BigDecimal purchaseValue, String purchaseDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.purchaseValue = purchaseValue;
        this.purchaseDate = purchaseDate;
    }

    String getCustomerId() {
        return customerId;
    }

    String getCustomerName() {
        return customerName;
    }

    BigDecimal getPurchaseValue() {
        return purchaseValue;
    }

    String getPurchaseDate() {
        return purchaseDate;
    }

    /**
     * Formata a data do formato YYYYMMDD para DD/MM/YYYY.
     * @return A data formatada.
     */
    String getFormattedPurchaseDate() {
        if (purchaseDate != null && purchaseDate.length() == 8) {
            String year = purchaseDate.substring(0, 4);
            String month = purchaseDate.substring(4, 6);
            String day = purchaseDate.substring(6, 8);
            return day + "/" + month + "/" + year;
        }
        return "  /  /    "; // Retorno padrão em caso de data inválida
    }
}

// ── Repositório ── SEM "public" ──────────────────────────────────────────────
/**
 * Responsável por carregar os dados de compras do arquivo de entrada.
 * Encapsula a lógica de I/O e parsing do arquivo de dados.
 * Corresponde à lógica de OPEN INPUT e READ do COBOL.
 */
class PurchaseRepository {

    /**
     * Lê o arquivo de entrada e converte cada linha em um objeto Purchase.
     * Corresponde ao parágrafo 3100-LER-ARQUIVO em um loop.
     *
     * @param fileName O nome do arquivo de entrada.
     * @return Uma lista de objetos Purchase.
     */
    List<Purchase> loadAllPurchases(String fileName) {
        List<Purchase> purchases = new ArrayList<>();
        File inputFile = new File(fileName);

        if (!inputFile.exists()) {
            System.err.println("Arquivo de entrada nao encontrado: " + fileName);
            return purchases;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() >= 42) { // Garante que a linha tem o tamanho mínimo esperado
                    purchases.add(parseLine(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo de entrada: " + e.getMessage());
        }
        return purchases;
    }

    /**
     * Converte uma única linha do arquivo de entrada em um objeto Purchase.
     *
     * @param line A linha de texto a ser parseada.
     * @return Um novo objeto Purchase.
     */
    private Purchase parseLine(String line) {
        String customerId = line.substring(0, 5);
        String customerName = line.substring(5, 25).trim();
        String valueStr = line.substring(25, 34);
        String purchaseDate = line.substring(34, 42);

        // Converte o valor S9(07)V99 para BigDecimal
        BigDecimal purchaseValue = new BigDecimal(valueStr.substring(0, 7) + "." + valueStr.substring(7));

        return new Purchase(customerId, customerName, purchaseValue, purchaseDate);
    }
}

// ── Serviço de Domínio ── SEM "public" ──────────────────────────────────────
/**
 * Encapsula a lógica de negócio para gerar o relatório de vendas.
 * Corresponde aos parágrafos de processamento e gravação da PROCEDURE DIVISION.
 */
class SalesReportService {

    private final ReportFormatter formatter = new ReportFormatter();

    /**
     * Gera o relatório de vendas com base em uma lista de compras.
     * Orquestra a escrita do cabeçalho, linhas de detalhe e totalizador.
     * Corresponde aos parágrafos 2200-PROCESSAR, 3200-CABECALHO, 3300-GRAVAR-ARQUIVO e 3400-TOTALIZADOR.
     *
     * @param purchases A lista de compras a serem processadas.
     * @param outputFileName O nome do arquivo de saída.
     * @return Um objeto SalesReport com as estatísticas do processamento.
     */
    SalesReport generateReport(List<Purchase> purchases, String outputFileName) {
        BigDecimal totalGeneral = BigDecimal.ZERO;
        int recordsWritten = 0;
        int recordsRead = purchases.size();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {
            // Corresponde a 3200-CABECALHO
            writer.write(formatter.getHeader1());
            writer.newLine();
            writer.write(formatter.getHeader2());
            writer.newLine();
            writer.newLine(); // Linha em branco após cabeçalho

            // Corresponde ao loop em 3300-GRAVAR-ARQUIVO
            for (Purchase purchase : purchases) {
                // MOVE CORRESPONDING e ADD
                totalGeneral = totalGeneral.add(purchase.getPurchaseValue());

                // WRITE REG-SAIDA FROM WS-LINHA-DETALHE
                String detailLine = formatter.formatDetailLine(purchase);
                writer.write(detailLine);
                writer.newLine();
                recordsWritten++;
            }

            // Corresponde a 3400-TOTALIZADOR
            String totalLine = formatter.formatTotalLine(totalGeneral);
            writer.newLine(); // Linha em branco antes do total
            writer.write(totalLine);
            writer.newLine();

        } catch (IOException e) {
            System.err.println("Erro ao gravar o arquivo de saida: " + e.getMessage());
        }

        return new SalesReport(recordsRead, recordsWritten);
    }
}

// ── Classe Auxiliar de Formatação ── SEM "public" ───────────────────────────
/**
 * Responsável por formatar as linhas do relatório (cabeçalho, detalhe, total).
 * Isola a complexidade da formatação de strings da lógica de negócio.
 * Representa as estruturas WS-CABECALHO, WS-LINHA-DETALHE e WS-LINHA-TOTAL.
 */
class ReportFormatter {

    private final DecimalFormat valueFormatter;

    ReportFormatter() {
        // Formato PIC Z.ZZZ.ZZ9,99 -> #,##0.00 em Java com locale US
        // Para garantir a saída exata do COBOL (ponto como separador de milhar e vírgula como decimal)
        // usamos DecimalFormatSymbols.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        this.valueFormatter = new DecimalFormat("#,##0.00", symbols);
        this.valueFormatter.setRoundingMode(RoundingMode.HALF_UP);
        this.valueFormatter.setMinimumFractionDigits(2);
        this.valueFormatter.setMaximumIntegerDigits(9);
    }

    /**
     * Retorna a primeira linha do cabeçalho (WS-CABECALHO-1).
     */
    String getHeader1() {
        return "                  RELATORIO DE COMPRAS DE CLIENTES";
    }

    /**
     * Retorna a segunda linha do cabeçalho (WS-CABECALHO-2).
     */
    String getHeader2() {
        return "CODIGO  NOME DO CLIENTE         DATA COMPRA   VALOR COMPRA";
    }

    /**
     * Formata uma linha de detalhe para o relatório (WS-LINHA-DETALHE).
     *
     * @param purchase O objeto de compra com os dados.
     * @return A linha de detalhe formatada.
     */
    String formatDetailLine(Purchase purchase) {
        String formattedValue = String.format("%15s", valueFormatter.format(purchase.getPurchaseValue()));

        return String.format("%-7s %-23s %-13s %s",
            purchase.getCustomerId(),
            purchase.getCustomerName(),
            purchase.getFormattedPurchaseDate(),
            formattedValue
        );
    }

    /**
     * Formata a linha de total do relatório (WS-LINHA-TOTAL).
     *
     * @param total O valor total a ser formatado.
     * @return A linha de total formatada.
     */
    String formatTotalLine(BigDecimal total) {
        String formattedTotal = String.format("%15s", valueFormatter.format(total));
        return String.format("TOTAL GERAL........................................: %s", formattedTotal);
    }
}

// ── Value Object para Resultado ── SEM "public" ─────────────────────────────
/**
 * Um Value Object simples para encapsular os resultados do processamento do relatório.
 * Corresponde ao WS-CONTADORES.
 */
class SalesReport {
    private final int recordsRead;
    private final int recordsWritten;

    SalesReport(int recordsRead, int recordsWritten) {
        this.recordsRead = recordsRead;
        this.recordsWritten = recordsWritten;
    }

    int getRecordsRead() {
        return recordsRead;
    }

    int getRecordsWritten() {
        return recordsWritten;
    }
}