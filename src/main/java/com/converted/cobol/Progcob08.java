package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB08
 * AUTHOR: LUCAS LRM
 * DATA: 18/11/2020
 * OBJETIVO: RECEBER 02 NOTAS, MEDIA E IMPRIMIR
 * UTILIZAR OS COMANDOS IF/ELSE/ENDIF
 * @author auto-converted
 */
public class Progcob08 {

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Ponto de entrada principal da lógica do programa.
     */
    public void run() {
        // Em um ambiente de mainframe, ACCEPT geralmente lê da entrada padrão (SYSIN).
        // Usamos um Scanner para emular esse comportamento.
        try (Scanner scanner = new Scanner(System.in)) {
            // --- WORKING-STORAGE SECTION (variáveis locais) ---
            // 77 WRK-NOTA1 PIC 9(02) VALUE ZEROS.
            int wrkNota1 = 0;
            // 77 WRK-NOTA2 PIC 9(02) VALUE ZEROS.
            int wrkNota2 = 0;
            // 77 WRK-MEDIA PIC 9(02)V9 VALUE ZEROS.
            BigDecimal wrkMedia;

            // --- PROCEDURE DIVISION ---
            // ACCEPT WRK-NOTA1.
            if (scanner.hasNextInt()) {
                wrkNota1 = scanner.nextInt();
            }

            // ACCEPT WRK-NOTA2.
            if (scanner.hasNextInt()) {
                wrkNota2 = scanner.nextInt();
            }

            // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
            BigDecimal nota1Bd = new BigDecimal(wrkNota1);
            BigDecimal nota2Bd = new BigDecimal(wrkNota2);
            BigDecimal divisor = new BigDecimal("2");
            // A PIC 9(02)V9 define uma escala de 1 casa decimal.
            wrkMedia = nota1Bd.add(nota2Bd).divide(divisor, 1, RoundingMode.HALF_UP);

            // DISPLAY 'MEDIA: ' WRK-MEDIA.
            // O COBOL especifica "DECIMAL-POINT IS COMMA", então formatamos a saída para corresponder.
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
            symbols.setDecimalSeparator(',');
            DecimalFormat df = new DecimalFormat("0.0", symbols);
            System.out.println("MEDIA: " + df.format(wrkMedia));

            // EVALUATE WRK-MEDIA
            evaluateMedia(wrkMedia);
        }
        // STOP RUN é implícito ao final do método.
    }

    /**
     * Emula a lógica do comando EVALUATE do COBOL.
     * @param media A média calculada a ser avaliada.
     */
    private void evaluateMedia(BigDecimal media) {
        // WHEN 10
        if (media.compareTo(new BigDecimal("10.0")) == 0) {
            System.out.println("APROVADO + BONUS");
        // WHEN 6 THRU 9,9 (6.0 a 9.9)
        } else if (isBetween(media, "6.0", "9.9")) {
            System.out.println("SITUACAO: APROVADO");
        // WHEN 2 THRU 5,9 (2.0 a 5.9)
        } else if (isBetween(media, "2.0", "5.9")) {
            System.out.println("RECUPERACAO");
        // WHEN OTHER
        } else {
            System.out.println("REPROVADO");
        }
    }

    /**
     * Verifica se um BigDecimal está dentro de um intervalo inclusivo.
     * @param value O valor a ser verificado.
     * @param start O início do intervalo (como String).
     * @param end O fim do intervalo (como String).
     * @return true se o valor estiver no intervalo, false caso contrário.
     */
    private boolean isBetween(BigDecimal value, String start, String end) {
        BigDecimal startBd = new BigDecimal(start);
        BigDecimal endBd = new BigDecimal(end);
        return value.compareTo(startBd) >= 0 && value.compareTo(endBd) <= 0;
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método principal para execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception se ocorrer um erro durante a execução.
     */
    public static void main(String[] args) throws Exception {
        new Progcob08().run();
    }
}