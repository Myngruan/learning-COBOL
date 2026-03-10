package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB09.
 * Orquestra a leitura de dados de clientes, o cálculo de saldos e a geração de um relatório.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob09.java
 */
public class Progcob09 {

    private final CustomerRepository customerRepository;
    private final StatementService statementService;

    /**
     * Construtor que inicializa os serviços e repositórios necessários.
     */
    public Progcob09() {
        // A implementação do ReportGenerator é injetada aqui.
        // Para este exemplo, ele escreve na saída padrão.
        ReportGenerator reportGenerator = new ConsoleReportGenerator();
        this.customerRepository = new CustomerRepository();
        this.statementService = new StatementService(reportGenerator);
    }

    /**
     * Orquestra o fluxo de alto nível, espelhando a lógica do parágrafo 000-PRINCIPAL.
     * 1. Carrega os dados dos clientes.
     * 2. Gera o relatório de saldos.
     */
    public void run() {
        try {
            // Simula a abertura dos arquivos e inicialização
            statementService.initializeReport();

            // Simula a leitura de todos os registros do arquivo CADCLI
            List<Customer> customers = customerRepository.findAll();

            // Simula o loop principal de processamento (200-PROCESSAR)
            statementService.generateStatementsFor(customers);

        } catch (Exception e) {
            System.err.println("ERRO DURANTE A EXECUCAO: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Simula o 300-FINALIZAR (fechamento de arquivos)
            statementService.finalizeReport();
        }
    }

    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        Progcob09 app = new Progcob09();
        app.run();
    }
}

// ── Entidade de domínio ── SEM "public" (package-private) ──────────────────
/**
 * Entidade que representa um Cliente, correspondendo ao registro REG-CLI.
 * Contém os dados e as regras de negócio intrínsecas a um cliente,
 * como o cálculo de seu próprio saldo.
 */
class Customer {
    private final String id; // CAD-COD-CLI
    private final String name; // CAD-NOME-CLI
    private final BigDecimal purchaseAmount; // CAD-VLR-COMPRA
    private final BigDecimal paidAmount; // CAD-VLR-PAGO

    Customer(String id, String name, BigDecimal purchaseAmount, BigDecimal paidAmount) {
        this.id = id;
        this.name = name;
        this.purchaseAmount = purchaseAmount;
        this.paidAmount = paidAmount;
    }

    /**
     * Calcula o saldo do cliente, espelhando a lógica do parágrafo 400-CALCULAR-SALDO.
     * A regra é: Saldo = Valor da Compra - Valor Pago.
     * @return O saldo calculado como um BigDecimal.
     */
    public BigDecimal calculateBalance() {
        return this.purchaseAmount.subtract(this.paidAmount);
    }

    String getId() {
        return id;
    }

    String getName() {
        return name;
    }

    BigDecimal getPurchaseAmount() {
        return purchaseAmount;
    }

    BigDecimal getPaidAmount() {
        return paidAmount;
    }
}

// ── Repositório ── SEM "public" (package-private) ───────────────────────────
/**
 * Responsável por carregar os dados dos clientes.
 * Abstrai a fonte de dados, que no original era um arquivo indexado (CADCLI).
 * Para este exemplo, os dados são simulados em memória.
 */
class CustomerRepository {

    /**
     * Carrega todos os registros de clientes. No programa original, isso seria
     * um loop de leitura do arquivo CADCLI.
     * @return Uma lista de entidades Customer.
     */
    List<Customer> findAll() {
        // Simulação da leitura do arquivo CADCLI.
        // Os valores BigDecimal são criados a partir de Strings para garantir precisão.
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("00001", "JOAO DA SILVA", new BigDecimal("1500.50"), new BigDecimal("1000.00")));
        customers.add(new Customer("00002", "MARIA APARECIDA", new BigDecimal("250.00"), new BigDecimal("250.00")));
        customers.add(new Customer("00003", "JOSE DE OLIVEIRA", new BigDecimal("3450.75"), new BigDecimal("3000.75")));
        customers.add(new Customer("00004", "ANA PEREIRA", new BigDecimal("500.00"), new BigDecimal("600.00")));
        customers.add(new Customer("00005", "CARLOS ALBERTO", new BigDecimal("123.45"), new BigDecimal("0.00")));
        return customers;
    }
}

// ── Serviço de domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula a lógica de negócio de geração do relatório de saldos.
 * Orquestra a formatação do cabeçalho, das linhas de detalhe e do rodapé.
 */
class StatementService {

    private final ReportGenerator reportGenerator;
    private int processedRecordsCount;

    StatementService(ReportGenerator reportGenerator) {
        this.reportGenerator = reportGenerator;
        this.processedRecordsCount = 0;
    }

    /**
     * Prepara o relatório, imprimindo o cabeçalho.
     * Corresponde a parte do parágrafo 100-INICIALIZAR.
     */
    void initializeReport() {
        reportGenerator.printHeader();
    }

    /**
     * Processa uma lista de clientes e gera as linhas de detalhe do relatório.
     * Corresponde ao loop em 200-PROCESSAR que chama 400-CALCULAR-SALDO e 500-MONTAR-RELATORIO.
     * @param customers A lista de clientes a ser processada.
     */
    void generateStatementsFor(List<Customer> customers) {
        for (Customer customer : customers) {
            BigDecimal balance = customer.calculateBalance(); // Lógica de 400-CALCULAR-SALDO
            reportGenerator.printDetailLine(customer, balance); // Lógica de 500-MONTAR-RELATORIO
            processedRecordsCount++; // WS-CONT-REG
        }
    }

    /**
     * Finaliza o relatório, imprimindo o rodapé com o total de registros.
     * Corresponde a parte do parágrafo 300-FINALIZAR.
     */
    void finalizeReport() {
        reportGenerator.printFooter(processedRecordsCount);
    }
}

// ── Interface de Infraestrutura ── SEM "public" (package-private) ───────────
/**
 * Define o contrato para um gerador de relatórios, abstraindo o destino da saída
 * (console, arquivo, etc.).
 */
interface ReportGenerator {
    void printHeader();
    void printDetailLine(Customer customer, BigDecimal balance);
    void printFooter(int recordCount);
}

// ── Implementação de Infraestrutura ── SEM "public" (package-private) ───────
/**
 * Implementação de ReportGenerator que escreve o relatório na saída padrão (console).
 * Esta classe lida com todos os detalhes de formatação, mantendo a lógica de
 * negócio isolada.
 */
class ConsoleReportGenerator implements ReportGenerator {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat CURRENCY_FORMATTER = new DecimalFormat("#,##0.00");
    private static final String SEPARATOR = "--------------------------------------------------------------------------------";

    /**
     * Imprime o cabeçalho do relatório, incluindo a data atual.
     * Corresponde à lógica de formatação em 100-INICIALIZAR.
     */
    @Override
    public void printHeader() {
        String formattedDate = LocalDate.now().format(DATE_FORMATTER);
        System.out.println("PROGCOB09 - RELATORIO DE SALDOS DE CLIENTES      DATA: " + formattedDate);
        System.out.println(SEPARATOR);
        System.out.println("CODIGO   NOME DO CLIENTE              VLR COMPRA    VLR PAGO      SALDO");
        System.out.println(SEPARATOR);
    }

    /**
     * Formata e imprime uma linha de detalhe para um cliente.
     * Corresponde à lógica de MOVE e WRITE em 500-MONTAR-RELATORIO.
     * @param customer O cliente cujos dados serão impressos.
     * @param balance O saldo já calculado do cliente.
     */
    @Override
    public void printDetailLine(Customer customer, BigDecimal balance) {
        // Formata os valores para exibição
        String formattedPurchase = formatCurrency(customer.getPurchaseAmount());
        String formattedPaid = formatCurrency(customer.getPaidAmount());
        String formattedBalance = formatCurrency(balance);

        // Monta a linha com espaçamento fixo para alinhar as colunas
        String line = String.format("%-8s %-28s %12s %12s %12s",
            customer.getId(),
            customer.getName(),
            formattedPurchase,
            formattedPaid,
            formattedBalance
        );
        System.out.println(line);
    }

    /**
     * Imprime o rodapé do relatório com o total de registros processados.
     * Corresponde à lógica de DISPLAY em 300-FINALIZAR.
     * @param recordCount O número total de registros de clientes processados.
     */
    @Override
    public void printFooter(int recordCount) {
        System.out.println(SEPARATOR);
        System.out.println("TOTAL DE REGISTROS PROCESSADOS: " + String.format("%05d", recordCount));
    }

    /**
     * Formata um valor BigDecimal para o padrão monetário, incluindo sinal.
     * @param value O valor a ser formatado.
     * @return Uma string formatada.
     */
    private String formatCurrency(BigDecimal value) {
        // Garante duas casas decimais
        BigDecimal scaledValue = value.setScale(2, RoundingMode.HALF_UP);
        String formatted = CURRENCY_FORMATTER.format(scaledValue);
        
        // Adiciona o sinal negativo no final, se necessário (estilo contábil)
        if (scaledValue.signum() < 0) {
            return formatted.replace("-", "") + "-";
        }
        return formatted;
    }
}