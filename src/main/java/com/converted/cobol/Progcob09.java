package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB09
 * <p>
 * OBJETIVO: RECEBER PRODUTO, VALOR E CALCULAR O FRETE
 * UTILIZAR COMANDO EVALUATE
 *
 * @author auto-converted
 */
public class Progcob09 {

    // ── Campos de trabalho (WORKING-STORAGE SECTION) ──────────────────────
    // 77 WRK-PRODUTO  PIC X(20)       VALUE SPACES.
    private String wrkProduto = "";

    // 77 WRK-UF       PIC X(02)       VALUE SPACES.
    private String wrkUf = "";

    // 77 WRK-VALOR    PIC 9(06)V99    VALUE ZEROS.
    private BigDecimal wrkValor = BigDecimal.ZERO;

    // 77 WRK-FRETE    PIC 9(04)V99    VALUE ZEROS.
    private BigDecimal wrkFrete = BigDecimal.ZERO;

    // ── Ponto de entrada (PROCEDURE DIVISION) ─────────────────────────────
    public void run() {
        // Scanner configurado para usar vírgula como separador decimal,
        // conforme a cláusula COBOL "DECIMAL-POINT IS COMMA".
        try (Scanner scanner = new Scanner(System.in).useLocale(new Locale("pt", "BR"))) {

            System.out.print("PRODUTO: ");
            wrkProduto = scanner.nextLine();

            System.out.print("VALOR: ");
            if (scanner.hasNextBigDecimal()) {
                wrkValor = scanner.nextBigDecimal();
            } else {
                System.err.println("ERRO: Valor de entrada inválido.");
                return; // Equivalente a STOP RUN em caso de erro
            }
            scanner.nextLine(); // Consome o restante da linha após ler o número

            System.out.print("ESTADO A ENTREGAR: ");
            // Converte para maiúsculas para uma comparação robusta
            wrkUf = scanner.nextLine().toUpperCase();

            // COBOL: EVALUATE WRK-UF
            // Mapeado para uma expressão switch do Java 21
            switch (wrkUf) {
                case "SP" ->
                    // COBOL: COMPUTE WRK-FRETE = WRK-VALOR * 1,05
                    wrkFrete = wrkValor.multiply(new BigDecimal("1.05"));
                case "RJ" ->
                    // COBOL: COMPUTE WRK-FRETE = WRK-VALOR * 1,10
                    wrkFrete = wrkValor.multiply(new BigDecimal("1.10"));
                case "MG" ->
                    // COBOL: COMPUTE WRK-FRETE = WRK-VALOR * 1,15
                    wrkFrete = wrkValor.multiply(new BigDecimal("1.15"));
                default ->
                    // COBOL: WHEN OTHER
                    System.out.println("NAO PODEMOS ENTREGAR ");
            }

            // Garante que a escala do resultado corresponda à definição COBOL (PIC 9(04)V99)
            wrkFrete = wrkFrete.setScale(2, RoundingMode.HALF_UP);

            System.out.println("===================");

            // COBOL: IF WRK-FRETE NOT EQUAL 0
            if (wrkFrete.compareTo(BigDecimal.ZERO) != 0) {
                System.out.println("VALOR DO FRETE COM PRODUTO " + formatDecimal(wrkFrete));
            }
        }
        // COBOL: STOP RUN.
        // O método termina, finalizando a execução.
    }

    /**
     * Formata um BigDecimal para uma String com vírgula como separador decimal,
     * para emular o comportamento do DISPLAY COBOL com "DECIMAL-POINT IS COMMA".
     *
     * @param value O valor BigDecimal a ser formatado.
     * @return A string formatada.
     */
    private String formatDecimal(BigDecimal value) {
        if (value == null) {
            return "0,00";
        }
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);
        return df.format(value);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob09().run();
    }
}