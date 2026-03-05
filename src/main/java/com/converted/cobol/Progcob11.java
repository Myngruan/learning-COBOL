package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB11
 * <p>
 * COBOL Source Comments:
 * <pre>
 * AUTHOR: LUCAS  LRM
 * DATA: 27/11/2020
 * OBJETIVO 1: RECEBER LARGURA E COMPRIMENTO
 * OBJETIVO 2: CALCULAR AREA
 * </pre>
 * @author auto-converted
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

    /**
     * Ponto de entrada principal, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // O try-with-resources garante que o Scanner será fechado ao final.
        try (Scanner scanner = new Scanner(System.in)) {
            // COBOL: SPECIAL-NAMES. DECIMAL-POINT IS COMMA.
            // Configura o Scanner para usar um Locale que reconhece a vírgula como separador decimal.
            scanner.useLocale(new Locale("pt", "BR"));

            // COBOL: DISPLAY 'LARGURA: '
            System.out.print("LARGURA: ");
            // COBOL: ACCEPT WRK-LARGURA.
            wrkLargura = readBigDecimal(scanner);

            // COBOL: DISPLAY 'COMPRIMENTO: '
            System.out.print("COMPRIMENTO: ");
            // COBOL: ACCEPT WRK-COMPRIMENTO.
            wrkComprimento = readBigDecimal(scanner);

            // COBOL: IF WRK-LARGURA > 0 AND WRK-COMPRIMENTO > 0
            if (wrkLargura.compareTo(BigDecimal.ZERO) > 0 && wrkComprimento.compareTo(BigDecimal.ZERO) > 0) {
                // COBOL: COMPUTE WRK-AREA = (WRK-LARGURA * WRK-COMPRIMENTO)
                // A multiplicação de dois BigDecimals com escala 2 resulta em uma escala 4.
                // É necessário ajustar a escala para 2 para corresponder ao PIC 9(03)V99 de WRK-AREA.
                wrkArea = wrkLargura.multiply(wrkComprimento).setScale(2, RoundingMode.HALF_UP);

                // COBOL: DISPLAY '---------------'
                System.out.println("---------------");
                // COBOL: DISPLAY 'AREA: ' WRK-AREA
                System.out.println("AREA: " + formatDecimal(wrkArea));
            } else {
                // COBOL: ELSE
                // COBOL: DISPLAY 'FALTA INFORMAR ALGO'
                System.out.println("FALTA INFORMAR ALGO");
            }
            // COBOL: END-IF.
        }
        // COBOL: STOP RUN.
        // O método run() termina, finalizando a execução.
    }

    // ── Métodos auxiliares ───────────────────────────────────────────────

    /**
     * Lê um BigDecimal do console, simulando o verbo COBOL 'ACCEPT'.
     * Trata entradas inválidas retornando BigDecimal.ZERO.
     * @param scanner O Scanner de entrada.
     * @return O BigDecimal lido ou BigDecimal.ZERO em caso de erro.
     */
    private BigDecimal readBigDecimal(Scanner scanner) {
        try {
            if (scanner.hasNextBigDecimal()) {
                return scanner.nextBigDecimal();
            } else {
                // Consome o token inválido para evitar loops infinitos.
                if (scanner.hasNext()) {
                    scanner.next();
                }
                return BigDecimal.ZERO;
            }
        } catch (InputMismatchException e) {
            // Consome o token inválido em caso de exceção.
            if (scanner.hasNext()) {
                scanner.next();
            }
            return BigDecimal.ZERO;
        }
    }

    /**
     * Formata um BigDecimal para exibição, usando vírgula como separador decimal.
     * Simula o verbo COBOL 'DISPLAY' com 'DECIMAL-POINT IS COMMA'.
     * @param value O valor a ser formatado.
     * @return A representação em String do valor com vírgula decimal.
     */
    private String formatDecimal(BigDecimal value) {
        // Garante a escala de 2 casas decimais, conforme PIC V99.
        return value.setScale(2, RoundingMode.HALF_UP).toPlainString().replace('.', ',');
    }

    // ── main ─────────────────────────────────────────────────────────────

    /**
     * Método principal para iniciar a execução do programa convertido.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob11().run();
    }
}