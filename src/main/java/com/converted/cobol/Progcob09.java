package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB09
 * @author auto-converted
 * @version 1.0
 * @since 2023-10-27
 *
 * OBJETIVO: RECEBER PRODUTO, VALOR E CALCULAR O FRETE
 * UTILIZAR COMANDO EVALUATE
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
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // O Locale pt-BR é usado para interpretar a vírgula como ponto decimal na entrada,
        // conforme a cláusula "SPECIAL-NAMES. DECIMAL-POINT IS COMMA."
        Locale localeBrasil = new Locale("pt", "BR");
        
        try (Scanner scanner = new Scanner(System.in).useLocale(localeBrasil)) {
            // DISPLAY 'PRODUTO: '
            System.out.print("PRODUTO: ");
            // ACCEPT WRK-PRODUTO.
            wrkProduto = scanner.nextLine();

            // DISPLAY 'VALOR: '
            System.out.print("VALOR: ");
            // ACCEPT WRK-VALOR.
            if (scanner.hasNextBigDecimal()) {
                wrkValor = scanner.nextBigDecimal();
            }
            scanner.nextLine(); // Consome o caractere de nova linha pendente

            // DISPLAY 'ESTADO A ENTREGAR: '
            System.out.print("ESTADO A ENTREGAR: ");
            // ACCEPT WRK-UF.
            // Converte para maiúsculas para garantir a comparação, como no COBOL.
            wrkUf = scanner.nextLine().toUpperCase();

            // EVALUATE WRK-UF
            // Convertido para uma expressão switch do Java 21.
            switch (wrkUf) {
                case "SP" ->
                    // COMPUTE WRK-FRETE = WRK-VALOR * 1,05
                    wrkFrete = wrkValor.multiply(new BigDecimal("1.05"));
                case "RJ" ->
                    // COMPUTE WRK-FRETE = WRK-VALOR * 1,10
                    wrkFrete = wrkValor.multiply(new BigDecimal("1.10"));
                case "MG" ->
                    // COMPUTE WRK-FRETE = WRK-VALOR * 1,15
                    wrkFrete = wrkValor.multiply(new BigDecimal("1.15"));
                default ->
                    // WHEN OTHER
                    // DISPLAY 'NAO PODEMOS ENTREGAR '
                    System.out.println("NAO PODEMOS ENTREGAR ");
            }

            System.out.println("===================");

            // IF WRK-FRETE NOT EQUAL 0
            if (wrkFrete.compareTo(BigDecimal.ZERO) != 0) {
                // Garante que o resultado tenha a escala correta (2 casas decimais),
                // como definido por PIC 9(04)V99.
                BigDecimal freteFinal = wrkFrete.setScale(2, RoundingMode.HALF_UP);

                // Formata a saída para usar vírgula como separador decimal.
                NumberFormat formatadorNumero = NumberFormat.getNumberInstance(localeBrasil);
                formatadorNumero.setMinimumFractionDigits(2);
                formatadorNumero.setMaximumFractionDigits(2);

                // DISPLAY 'VALOR DO FRETE COM PRODUTO ' WRK-FRETE
                System.out.println("VALOR DO FRETE COM PRODUTO " + formatadorNumero.format(freteFinal));
            }
        }
        // STOP RUN.
        // O programa termina ao final do método run.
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