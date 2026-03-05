package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB08
 * <p>
 * AUTHOR: LUCAS LRM
 * DATA: 18/11/2020
 * OBJETIVO: RECEBER 02 NOTAS, MEDIA E IMPRIMIR
 * UTILIZAR OS COMANDOS IF/ELSE/ENDIF
 *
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
    public void run() {
        // A cláusula SPECIAL-NAMES DECIMAL-POINT IS COMMA afeta a interpretação
        // de literais no COBOL e a formatação de saída. Em Java, usamos o ponto
        // decimal padrão para literais e formatamos a saída para usar vírgula.

        try (Scanner scanner = new Scanner(System.in)) {
            // ACCEPT WRK-NOTA1.
            if (scanner.hasNextInt()) {
                wrkNota1 = scanner.nextInt();
            }

            // ACCEPT WRK-NOTA2.
            if (scanner.hasNextInt()) {
                wrkNota2 = scanner.nextInt();
            }
        }

        // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
        // A conversão para BigDecimal é feita para garantir a precisão decimal.
        // A escala é definida como 1 para corresponder a PIC 9(02)V9.
        BigDecimal nota1Bd = new BigDecimal(wrkNota1);
        BigDecimal nota2Bd = new BigDecimal(wrkNota2);
        wrkMedia = nota1Bd.add(nota2Bd)
                         .divide(new BigDecimal("2"), 1, RoundingMode.HALF_UP);

        // DISPLAY 'MEDIA: ' WRK-MEDIA.
        // Formatando a saída para usar vírgula como separador decimal,
        // emulando o comportamento do 'DECIMAL-POINT IS COMMA'.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        DecimalFormat df = new DecimalFormat("0,0", symbols);
        System.out.println("MEDIA: " + df.format(wrkMedia));

        // EVALUETE - IF PESADO
        evaluateMedia();

        // STOP RUN.
        // O método run() termina, efetivamente parando a execução do programa.
    }

    /**
     * Corresponde ao bloco EVALUATE da PROCEDURE DIVISION.
     * A estrutura if-else-if é a tradução mais direta e segura para
     * faixas de valores com BigDecimal, já que switch expressions não
     * suportam ranges de BigDecimal diretamente.
     */
    private void evaluateMedia() {
        // Constantes para comparação, melhorando a legibilidade e precisão.
        final BigDecimal VAL_10 = new BigDecimal("10.0");
        final BigDecimal VAL_9_9 = new BigDecimal("9.9");
        final BigDecimal VAL_6 = new BigDecimal("6.0");
        final BigDecimal VAL_5_9 = new BigDecimal("5.9");
        final BigDecimal VAL_2 = new BigDecimal("2.0");

        // EVALUATE WRK-MEDIA
        // WHEN 10
        if (wrkMedia.compareTo(VAL_10) == 0) {
            System.out.println("APROVADO + BONUS");
        // WHEN 6 THRU 9,9
        } else if (wrkMedia.compareTo(VAL_6) >= 0 && wrkMedia.compareTo(VAL_9_9) <= 0) {
            System.out.println("SITUACAO: APROVADO");
        // WHEN 2 THRU 5,9
        } else if (wrkMedia.compareTo(VAL_2) >= 0 && wrkMedia.compareTo(VAL_5_9) <= 0) {
            System.out.println("RECUPERACAO");
        // WHEN OTHER
        } else {
            System.out.println("REPROVADO");
        }
        // END-EVALUATE.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob08().run();
    }
}