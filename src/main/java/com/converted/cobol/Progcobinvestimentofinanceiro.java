package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOBINVESTIMENTOFINANCEIRO.
 * Orquestra a leitura de dados de investimento, o cálculo de juros e a geração de um relatório.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcobinvestimentofinanceiro.java
 */
public class Progcobinvestimentofinanceiro {

    private static final String INPUT_FILE = "INVEST.DAT";
    private static final String OUTPUT_FILE = "REPORT.TXT";

    private final InvestmentRepository investmentRepository;
    private final InvestmentCalculationService calculationService;
    private final InvestmentReportGenerator reportGenerator;

    /**
     * Construtor do serviço de aplicação. Inicializa os colaboradores (serviços, repositórios).
     */
    public Progcobinvestimentofinanceiro() {
        this.investmentRepository = new InvestmentRepository();
        this.calculationService = new InvestmentCalculationService();
        this.reportGenerator = new InvestmentReportGenerator();
    }

    /**
     * Orquestra o fluxo de alto nível, espelhando a lógica do parágrafo 1000-MAIN-PROCESS do COBOL.
     * Este método não contém regras de negócio, apenas coordena as chamadas aos componentes corretos.
     */
    public void run() {
        try {
            // Corresponde a OPEN INPUT INVEST-FILE e ao loop de leitura.
            List<Investment> investments = investmentRepository.loadAll(INPUT_FILE);

            ReportTotals totals = new ReportTotals();
            List<InvestmentCalculationResult> results = new ArrayList<>();

            // Corresponde ao PERFORM 3000-PROCESS-RECORDS.
            for (Investment investment : investments) {
                // Corresponde ao PERFORM 3100-CALCULATE-INVESTMENT.
                InvestmentCalculationResult result = calculationService.calculate(investment);
                results.add(result);
                totals.accumulate(result);
            }

            // Corresponde a OPEN OUTPUT REPORT-FILE, WRITE-HEADER, WRITE-DETAIL, GENERATE-FOOTER.
            reportGenerator.generate(OUTPUT_FILE, results, totals);

            System.out.println("Processamento concluído. Relatório gerado em " + OUTPUT_FILE);

        } catch (IOException e) {
            System.err.println("Erro durante o processamento dos arquivos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Ponto de entrada da aplicação. Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobinvestimentofinanceiro().run();
    }
}

// ── Entidade/Value Object de Domínio ── SEM "public" (package-private) ──────────────────
/**
 * Representa um único registro de investimento lido do arquivo de entrada (INVEST-RECORD).
 * É um Value Object imutável, pois seus valores não mudam após a criação.
 */
class Investment {
    private final int clientId;
    private final String clientName;
    private final BigDecimal principal;
    private final BigDecimal rate;
    private final int years;

    Investment(int clientId, String clientName, BigDecimal principal, BigDecimal rate, int years) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.principal = principal;
        this.rate = rate;
        this.years = years;
    }

    int getClientId() { return clientId; }
    String getClientName() { return clientName; }
    BigDecimal getPrincipal() { return principal; }
    BigDecimal getRate() { return rate; }
    int getYears() { return years; }
}

// ── Value Object de Resultado ── SEM "public" (package-private) ──────────────────────
/**
 * Representa o resultado do cálculo de investimento para um registro (WS-CALCULATION-VARS).
 * Também é um Value Object imutável.
 */
class InvestmentCalculationResult {
    private final Investment sourceInvestment;
    private final BigDecimal interestEarned;
    private final BigDecimal finalBalance;

    InvestmentCalculationResult(Investment sourceInvestment, BigDecimal interestEarned, BigDecimal finalBalance) {
        this.sourceInvestment = sourceInvestment;
        this.interestEarned = interestEarned;
        this.finalBalance = finalBalance;
    }

    Investment getSourceInvestment() { return sourceInvestment; }
    BigDecimal getInterestEarned() { return interestEarned; }
    BigDecimal getFinalBalance() { return finalBalance; }
}

// ── Agregador de Totais ── SEM "public" (package-private) ───────────────────────────
/**
 * Mantém os totais acumulados para o rodapé do relatório (WS-TOTALS).
 * É um objeto de estado, modificado durante o processamento.
 */
class ReportTotals {
    private BigDecimal totalPrincipal = BigDecimal.ZERO;
    private BigDecimal totalInterest = BigDecimal.ZERO;
    private BigDecimal totalBalance = BigDecimal.ZERO;

    /**
     * Acumula os valores de um resultado de cálculo nos totais gerais.
     * Corresponde às cláusulas ADD na PROCEDURE DIVISION.
     * @param result O resultado do cálculo a ser acumulado.
     */
    void accumulate(InvestmentCalculationResult result) {
        this.totalPrincipal = this.totalPrincipal.add(result.getSourceInvestment().getPrincipal());
        this.totalInterest = this.totalInterest.add(result.getInterestEarned());
        this.totalBalance = this.totalBalance.add(result.getFinalBalance());
    }

    BigDecimal getTotalPrincipal() { return totalPrincipal; }
    BigDecimal getTotalInterest() { return totalInterest; }
    BigDecimal getTotalBalance() { return totalBalance; }
}


// ── Repositório ── SEM "public" (package-private) ───────────────────────────
/**
 * Responsável por ler e parsear o arquivo de dados de investimento (INVEST-FILE).
 * Encapsula os detalhes de I/O de entrada.
 */
class InvestmentRepository {

    /**
     * Lê todos os registros do arquivo de investimento e os converte em uma lista de objetos Investment.
     * Corresponde ao `OPEN INPUT` e ao loop de `READ` do COBOL.
     * @param filePath O caminho para o arquivo "INVEST.DAT".
     * @return Uma lista de objetos Investment.
     * @throws IOException Se ocorrer um erro de leitura.
     */
    List<Investment> loadAll(String filePath) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) {
            return reader.lines()
                         .map(this::parseRecord)
                         .collect(Collectors.toList());
        }
    }

    /**
     * Converte uma única linha do arquivo de dados em um objeto Investment.
     * @param line A string de 48 caracteres do arquivo.
     * @return Um objeto Investment populado.
     */
    private Investment parseRecord(String line) {
        // INV-CLIENT-ID      PIC 9(5).    (Pos 1-5)
        int clientId = Integer.parseInt(line.substring(0, 5));
        // INV-CLIENT-NAME    PIC X(30).   (Pos 6-35)
        String clientName = line.substring(5, 35).trim();
        // INV-PRINCIPAL      PIC 9(7)V99. (Pos 36-44)
        BigDecimal principal = new BigDecimal(line.substring(35, 42) + "." + line.substring(42, 44));
        // INV-RATE           PIC 9(2)V99. (Pos 45-48)
        BigDecimal rate = new BigDecimal(line.substring(44, 46) + "." + line.substring(46, 48));
        // INV-YEARS          PIC 9(2).    (Pos 49-50)
        int years = Integer.parseInt(line.substring(48, 50));

        return new Investment(clientId, clientName, principal, rate, years);
    }
}

// ── Serviço de Domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula as regras de negócio para cálculo de investimentos.
 * Corresponde à lógica do parágrafo 3100-CALCULATE-INVESTMENT.
 */
class InvestmentCalculationService {

    /**
     * Calcula o juro simples e o saldo final para um dado investimento.
     * @param investment O objeto de investimento a ser processado.
     * @return Um objeto com os resultados do cálculo.
     */
    InvestmentCalculationResult calculate(Investment investment) {
        // COMPUTE WS-INTEREST-EARNED = INV-PRINCIPAL * (INV-RATE / 100) * INV-YEARS.
        BigDecimal rateAsDecimal = investment.getRate().divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
        BigDecimal yearsAsDecimal = new BigDecimal(investment.getYears());
        BigDecimal interestEarned = investment.getPrincipal()
                                              .multiply(rateAsDecimal)
                                              .multiply(yearsAsDecimal)
                                              .setScale(2, RoundingMode.HALF_UP);

        // COMPUTE WS-FINAL-BALANCE = INV-PRINCIPAL + WS-INTEREST-EARNED.
        BigDecimal finalBalance = investment.getPrincipal().add(interestEarned);

        return new InvestmentCalculationResult(investment, interestEarned, finalBalance);
    }
}

// ── Gerador de Relatório ── SEM "public" (package-private) ──────────────────
/**
 * Responsável por gerar o arquivo de relatório formatado (REPORT-FILE).
 * Encapsula os detalhes de I/O de saída e formatação de strings.
 */
class InvestmentReportGenerator {

    private static final DecimalFormat CURRENCY_FORMAT = new DecimalFormat("#,##0.00");
    private static final DecimalFormat RATE_FORMAT = new DecimalFormat("0.00");

    /**
     * Gera o relatório completo, incluindo cabeçalho, linhas de detalhe e rodapé.
     * @param filePath O caminho para o arquivo "REPORT.TXT".
     * @param results A lista de resultados de cálculo a serem impressos.
     * @param totals Os totais acumulados para o rodapé.
     * @throws IOException Se ocorrer um erro de escrita.
     */
    void generate(String filePath, List<InvestmentCalculationResult> results, ReportTotals totals) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(filePath))) {
            writeHeader(writer);
            for (InvestmentCalculationResult result : results) {
                writeDetailLine(writer, result);
            }
            writeFooter(writer, totals);
        }
    }

    /**
     * Escreve o cabeçalho do relatório. Corresponde a 2100-WRITE-HEADER.
     */
    private void writeHeader(BufferedWriter writer) throws IOException {
        writer.write("================================================================================");
        writer.newLine();
        writer.write("                      RELATORIO DE INVESTIMENTOS FINANCEIROS                      ");
        writer.newLine();
        writer.write("================================================================================");
        writer.newLine();
        writer.write(String.format("%-5s %-30s %12s %6s %5s %15s %15s",
                "ID", "NOME DO CLIENTE", "PRINCIPAL", "TAXA", "ANOS", "JUROS", "SALDO FINAL"));
        writer.newLine();
        writer.write("----- ------------------------------ ------------ ------ ----- --------------- ---------------");
        writer.newLine();
    }

    /**
     * Formata e escreve uma única linha de detalhe do relatório. Corresponde a 3200-WRITE-DETAIL-LINE.
     */
    private void writeDetailLine(BufferedWriter writer, InvestmentCalculationResult result) throws IOException {
        Investment data = result.getSourceInvestment();
        String line = String.format("%-5d %-30s %12s %5s%% %5d %15s %15s",
                data.getClientId(),
                data.getClientName(),
                formatCurrency(data.getPrincipal()),
                RATE_FORMAT.format(data.getRate()),
                data.getYears(),
                formatCurrency(result.getInterestEarned()),
                formatCurrency(result.getFinalBalance())
        );
        writer.write(line);
        writer.newLine();
    }

    /**
     * Escreve o rodapé do relatório com os totais. Corresponde a 4000-GENERATE-FOOTER.
     */
    private void writeFooter(BufferedWriter writer, ReportTotals totals) throws IOException {
        writer.write("----- ------------------------------ ------------ ------ ----- --------------- ---------------");
        writer.newLine();
        String footerLine = String.format("%-36s %12s %18s %15s",
                "TOTAIS:",
                formatCurrency(totals.getTotalPrincipal()),
                formatCurrency(totals.getTotalInterest()),
                formatCurrency(totals.getTotalBalance())
        );
        writer.write(footerLine);
        writer.newLine();
        writer.write("================================================================================");
        writer.newLine();
    }

    /**
     * Helper para formatar valores BigDecimal em um formato monetário com preenchimento.
     */
    private String formatCurrency(BigDecimal value) {
        return CURRENCY_FORMAT.format(value);
    }
}