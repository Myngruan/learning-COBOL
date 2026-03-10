package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB08
 * @author auto-converted
 */
public class Progcob08 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NOTA1 PIC 9(02) VALUE ZEROS.
    private int wrkNota1 = 0;
    // 77 WRK-NOTA2 PIC 9(02) VALUE ZEROS.
    private int wrkNota2 = 0;
    // 77 WRK-MEDIA PIC 9(02)V9 VALUE ZEROS.
    private BigDecimal wrkMedia = BigDecimal.ZERO;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Lógica principal do programa, convertida da PROCEDURE DIVISION.
     */
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            // COBOL: ACCEPT WRK-NOTA1.
            // Lê o primeiro número da entrada padrão.
            if (scanner.hasNextInt()) {
                wrkNota1 = scanner.nextInt();
            }

            // COBOL: ACCEPT WRK-NOTA2.
            // Lê o segundo número da entrada padrão.
            if (scanner.hasNextInt()) {
                wrkNota2 = scanner.nextInt();
            }

            // COBOL: COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
            // A conversão para BigDecimal garante a precisão decimal.
            BigDecimal nota1Bd = new BigDecimal(wrkNota1);
            BigDecimal nota2Bd = new BigDecimal(wrkNota2);
            BigDecimal sum = nota1Bd.add(nota2Bd);
            // A PIC 9(02)V9 indica uma casa decimal, então a escala é 1.
            wrkMedia = sum.divide(new BigDecimal("2"), 1, RoundingMode.HALF_UP);

            // COBOL: DISPLAY 'MEDIA: ' WRK-MEDIA.
            // A cláusula DECIMAL-POINT IS COMMA é ignorada para a saída padrão em Java.
            System.out.println("MEDIA: " + wrkMedia.toPlainString());

            // COBOL: EVALUATE WRK-MEDIA ... END-EVALUATE.
            // Convertido para uma estrutura if-else if-else para lidar com ranges e BigDecimal.
            evaluateMedia();
        }
        // COBOL: STOP RUN.
        // O método run() termina, finalizando a execução do programa.
    }

    /**
     * Simula a lógica do comando EVALUATE do COBOL.
     */
    private void evaluateMedia() {
        // Constantes para as comparações, melhorando a legibilidade.
        final BigDecimal VAL_10 = new BigDecimal("10.0");
        final BigDecimal VAL_9_9 = new BigDecimal("9.9");
        final BigDecimal VAL_6_0 = new BigDecimal("6.0");
        final BigDecimal VAL_5_9 = new BigDecimal("5.9");
        final BigDecimal VAL_2_0 = new BigDecimal("2.0");

        // WHEN 10
        if (wrkMedia.compareTo(VAL_10) == 0) {
            System.out.println("APROVADO + BONUS");
        // WHEN 6 THRU 9,9
        } else if (wrkMedia.compareTo(VAL_6_0) >= 0 && wrkMedia.compareTo(VAL_9_9) <= 0) {
            System.out.println("SITUACAO: APROVADO");
        // WHEN 2 THRU 5,9
        } else if (wrkMedia.compareTo(VAL_2_0) >= 0 && wrkMedia.compareTo(VAL_5_9) <= 0) {
            System.out.println("RECUPERACAO");
        // WHEN OTHER
        } else {
            System.out.println("REPROVADO");
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception para conformidade com as regras de geração.
     */
    public static void main(String[] args) throws Exception {
        new Progcob08().run();
    }
}