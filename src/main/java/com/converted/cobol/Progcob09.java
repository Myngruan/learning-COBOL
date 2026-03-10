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
 * @author auto-converted from LUCAS LRM
 */
public class Progcob09 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-PRODUTO  PIC X(20)       VALUE SPACES.
    private String wrkProduto = "";
    // 77 WRK-UF       PIC X(02)       VALUE SPACES.
    private String wrkUf = "";
    // 77 WRK-VALOR    PIC 9(06)V99    VALUE ZEROS.
    private BigDecimal wrkValor = BigDecimal.ZERO;
    // 77 WRK-FRETE    PIC 9(04)V99    VALUE ZEROS.
    private BigDecimal wrkFrete = BigDecimal.ZERO;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Lógica principal do programa, convertida da PROCEDURE DIVISION.
     */
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            // COBOL: DISPLAY 'PRODUTO: '
            System.out.print("PRODUTO: ");
            // COBOL: ACCEPT WRK-PRODUTO.
            wrkProduto = scanner.nextLine();

            // COBOL: DISPLAY 'VALOR: '
            System.out.print("VALOR: ");
            // COBOL: ACCEPT WRK-VALOR.
            // Handle "DECIMAL-POINT IS COMMA" by replacing comma with dot for Java parsing.
            String valorInput = scanner.nextLine().trim().replace(".", "").replace(',', '.');
            try {
                wrkValor = new BigDecimal(valorInput);
            } catch (NumberFormatException e) {
                System.err.println("ERRO: Valor de entrada inválido. Usando 0.");
                // wrkValor remains its initial value of BigDecimal.ZERO
            }

            // COBOL: DISPLAY 'ESTADO A ENTREGAR: '
            System.out.print("ESTADO A ENTREGAR: ");
            // COBOL: ACCEPT WRK-UF.
            // Convert to uppercase for case-insensitive comparison
            wrkUf = scanner.nextLine().trim().toUpperCase();

            // COBOL: EVALUATE WRK-UF
            // Converted to an if-else if-else chain as per migration rules for Strings.
            if ("SP".equals(wrkUf)) {
                // WHEN 'SP'
                // COMPUTE WRK-FRETE = WRK-VALOR * 1,05
                wrkFrete = wrkValor.multiply(new BigDecimal("1.05")).setScale(2, RoundingMode.HALF_UP);
            } else if ("RJ".equals(wrkUf)) {
                // WHEN 'RJ'
                // COMPUTE WRK-FRETE = WRK-VALOR * 1,10
                wrkFrete = wrkValor.multiply(new BigDecimal("1.10")).setScale(2, RoundingMode.HALF_UP);
            } else if ("MG".equals(wrkUf)) {
                // WHEN 'MG'
                // COMPUTE WRK-FRETE = WRK-VALOR * 1,15
                wrkFrete = wrkValor.multiply(new BigDecimal("1.15")).setScale(2, RoundingMode.HALF_UP);
            } else {
                // WHEN OTHER
                System.out.println("NAO PODEMOS ENTREGAR ");
                // wrkFrete remains at its initial value of zero, so it won't be displayed later.
            }

            // COBOL: DISPLAY '==================='.
            System.out.println("===================");

            // COBOL: IF WRK-FRETE NOT EQUAL 0
            if (wrkFrete.compareTo(BigDecimal.ZERO) != 0) {
                // Format output to use comma as decimal separator, mimicking "DECIMAL-POINT IS COMMA".
                DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
                DecimalFormat df = new DecimalFormat("0.00", symbols);

                // COBOL: DISPLAY 'VALOR DO FRETE COM PRODUTO ' WRK-FRETE
                System.out.println("VALOR DO FRETE COM PRODUTO " + df.format(wrkFrete));
            }
        }
        // COBOL: STOP RUN.
        // The run() method ends, and the try-with-resources block closes the scanner.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob09().run();
    }
}