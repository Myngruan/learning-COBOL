package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBTEMPODECASAESTRUTURADO
 * @author auto-converted
 */
public class Progcobtempodecasaestruturado {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    /**
     * Mapeia o grupo 01 WRK-DATASISTEMA.
     */
    private static class WrkDatasistema {
        int wrkAno = 0;
        int wrkMes = 0;
        int wrkDia = 0;
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private String wrkNome = "";
    private int wrkAnoentrada = 0;
    private BigDecimal wrkSalario = BigDecimal.ZERO;
    private BigDecimal wrkAumento = BigDecimal.ZERO;
    private int wrkTempocasa = 0;
    private final WrkDatasistema wrkDatasistema = new WrkDatasistema();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Ponto de entrada principal da lógica de negócios, equivalente ao parágrafo 0000-PRINCIPAL.
     */
    public void run() {
        // O bloco try-with-resources garante que o Scanner seja fechado.
        try (Scanner scanner = new Scanner(System.in)) {
            principal(scanner);
        } catch (Exception e) {
            System.err.println("Erro durante a execução: " + e.getMessage());
            // Em um sistema real, um log mais robusto seria usado.
        }
    }

    /**
     * Parágrafo principal que orquestra a execução.
     * @param scanner Instância do Scanner para entrada do console.
     */
    private void principal(Scanner scanner) {
        iniciar(scanner);
        processar();
        finalizar();
        // COBOL: STOP RUN é implícito ao final deste método.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Equivalente ao parágrafo 0100-INICIAR.
     * Obtém a data do sistema e a entrada do usuário.
     * @param scanner Instância do Scanner para ler a entrada do console.
     */
    private void iniciar(Scanner scanner) {
        // ACCEPT WRK-DATASISTEMA FROM DATE YYYYMMDD
        LocalDate hoje = LocalDate.now();
        wrkDatasistema.wrkAno = hoje.getYear();
        wrkDatasistema.wrkMes = hoje.getMonthValue();
        wrkDatasistema.wrkDia = hoje.getDayOfMonth();

        System.out.println("==========================================");
        System.out.printf("DATA ATUAL: %02d/%02d/%04d%n", wrkDatasistema.wrkDia, wrkDatasistema.wrkMes, wrkDatasistema.wrkAno);
        System.out.println("==========================================");

        // ACCEPT WRK-NOME
        System.out.print("NOME DO FUNCIONARIO: ");
        wrkNome = scanner.nextLine();

        // ACCEPT WRK-ANOENTRADA
        System.out.println("ANO DE ENTRADA NA EMPRESA ");
        try {
            wrkAnoentrada = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Ano de entrada inválido. Usando 0.");
            wrkAnoentrada = 0;
        }

        // ACCEPT WRK-SALARIO
        System.out.println("SALARIO ATUAL ");
        try {
            // COBOL: DECIMAL-POINT IS COMMA.
            // Lê como String, remove separadores de milhar e substitui vírgula por ponto.
            String salarioInput = scanner.nextLine().replace(".", "").replace(',', '.');
            wrkSalario = new BigDecimal(salarioInput);
        } catch (NumberFormatException e) {
            System.err.println("Salário inválido. Usando 0.00.");
            wrkSalario = BigDecimal.ZERO;
        }
        // Garante a escala correta para o salário.
        wrkSalario = wrkSalario.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Equivalente ao parágrafo 0200-PROCESSAR.
     * Calcula o tempo de casa e o aumento salarial correspondente.
     */
    private void processar() {
        // COMPUTE WRK-TEMPOCASA = WRK-ANO - WRK-ANOENTRADA
        wrkTempocasa = wrkDatasistema.wrkAno - wrkAnoentrada;

        // EVALUATE WRK-TEMPOCASA
        if (wrkTempocasa <= 1) { // WHEN 0 THRU 1
            wrkAumento = BigDecimal.ZERO;
        } else if (wrkTempocasa <= 5) { // WHEN 2 THRU 5
            wrkAumento = wrkSalario.multiply(new BigDecimal("0.05"));
        } else if (wrkTempocasa <= 15) { // WHEN 6 THRU 15
            wrkAumento = wrkSalario.multiply(new BigDecimal("0.10"));
        } else { // WHEN OTHER
            wrkAumento = wrkSalario.multiply(new BigDecimal("0.15"));
        }

        // Garante que o resultado do aumento tenha a escala correta (2 casas decimais).
        wrkAumento = wrkAumento.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Equivalente ao parágrafo 0300-FINALIZAR.
     * Exibe os resultados calculados.
     */
    private void finalizar() {
        System.out.println("==========================================");
        System.out.printf("TEMPO DE CASA %d ANO(S)%n", wrkTempocasa);

        // Formata o BigDecimal para exibição com vírgula decimal, como no COBOL.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        DecimalFormat df = new DecimalFormat("0.00", symbols);
        System.out.println("AUMENTO DE SALARIO DE " + df.format(wrkAumento));
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método main para executar a aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobtempodecasaestruturado().run();
    }
}