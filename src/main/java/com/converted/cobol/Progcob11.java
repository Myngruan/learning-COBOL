package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Convertido do programa COBOL: PROGCOB11
 * <p>
 * OBJETIVO 1: RECEBER LARGURA E COMPRIMENTO
 * OBJETIVO 2: CALCULAR AREA
 *
 * @author auto-converted (original: LUCAS LRM)
 */
public class Progcob11 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-LARGURA      PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkLargura = BigDecimal.ZERO;

    // 77 WRK-COMPRIMENTO  PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkComprimento = BigDecimal.ZERO;

    // 77 WRK-AREA         PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkArea = BigDecimal.ZERO;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        // A cláusula "SPECIAL-NAMES. DECIMAL-POINT IS COMMA." é implementada
        // configurando o Locale para pt-BR, que usa vírgula como separador decimal.
        Locale localePtBr = new Locale("pt", "BR");

        try (Scanner scanner = new Scanner(System.in).useLocale(localePtBr)) {
            // Início da PROCEDURE DIVISION
            
            System.out.print("LARGURA: ");
            // ACCEPT WRK-LARGURA.
            try {
                wrkLargura = scanner.nextBigDecimal();
            } catch (InputMismatchException e) {
                // Se a entrada não for um número válido, permanece como ZERO.
            }


            System.out.print("COMPRIMENTO: ");
            // ACCEPT WRK-COMPRIMENTO.
            try {
                wrkComprimento = scanner.nextBigDecimal();
            } catch (InputMismatchException e) {
                // Se a entrada não for um número válido, permanece como ZERO.
            }

            // IF WRK-LARGURA > 0 AND WRK-COMPRIMENTO > 0
            if (wrkLargura.compareTo(BigDecimal.ZERO) > 0 && wrkComprimento.compareTo(BigDecimal.ZERO) > 0) {
                // COMPUTE WRK-AREA = (WRK-LARGURA * WRK-COMPRIMENTO)
                // O PIC de destino 9(03)V99 requer uma escala de 2.
                wrkArea = wrkLargura.multiply(wrkComprimento).setScale(2, RoundingMode.HALF_UP);

                System.out.println("---------------");
                
                // DISPLAY 'AREA: ' WRK-AREA
                // Formata a saída para corresponder ao PIC 9(03)V99 com vírgula decimal.
                DecimalFormatSymbols symbols = new DecimalFormatSymbols(localePtBr);
                DecimalFormat df = new DecimalFormat("000.00", symbols);
                System.out.println("AREA: " + df.format(wrkArea));
            } else {
                // ELSE
                System.out.println("FALTA INFORMAR ALGO");
            }
            // END-IF.

        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
        // STOP RUN.
        // O método run() termina, finalizando a execução do programa.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Progcob11().run();
    }
}