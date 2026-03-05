package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB14
 * <p>
 * OBJETIVO: RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10
 * UTILIZAR O PERFORM - VARYING
 *
 * @author auto-converted from LUCAS LRM
 */
public class Progcob14 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NUMERO	PIC 9(02)	VALUE ZEROS.
    private int wrkNumero = 0;

    // 77 WRK-CONTADOR	PIC 9(02)	VALUE 1.
    private int wrkContador = 1;

    // 77 WRK-RESUL	PIC 9(02)	VALUE ZEROS.
    private int wrkResul = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Main execution logic, equivalent to the COBOL PROCEDURE DIVISION's main paragraph.
     */
    public void run() {
        // Corresponds to 0001-PRINCIPAL
        perform0100Inicializar();
        if (wrkNumero > 0) {
            perform0200Processar();
        }
        perform0300Finalizar();
        // STOP RUN is implicit at the end of this method.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponds to COBOL paragraph 0100-INICIALIZAR.
     * Prompts the user for a number.
     */
    private void perform0100Inicializar() {
        // Use try-with-resources for the Scanner to ensure it's closed automatically.
        try (Scanner scanner = new Scanner(System.in)) {
            // DISPLAY 'DIGITE UM NUMERO PARA REALIZAR A TABUADA: '.
            System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
            
            // ACCEPT WRK-NUMERO.
            if (scanner.hasNextInt()) {
                wrkNumero = scanner.nextInt();
            } else {
                // Handle non-integer input gracefully, similar to how COBOL might fail.
                System.out.println("\nEntrada inválida. O programa será encerrado.");
                wrkNumero = 0; // Ensure the processing block is skipped.
            }
        }
    }

    /**
     * Corresponds to COBOL paragraph 0200-PROCESSAR.
     * Generates and displays the multiplication table.
     */
    private void perform0200Processar() {
        // PERFORM VARYING WRK-CONTADOR FROM 1 BY 1 UNTIL WRK-CONTADOR > 10
        for (wrkContador = 1; wrkContador <= 10; wrkContador++) {
            // COMPUTE WRK-RESUL = WRK-NUMERO * WRK-CONTADOR
            wrkResul = wrkNumero * wrkContador;

            // The original COBOL 'DISPLAY WRK-NUMERO ' x ' WRK-CONTADOR' seems incomplete.
            // To fulfill the program's stated objective ("GERAR A TABUADA"), the result is also displayed.
            System.out.println(wrkNumero + " x " + wrkContador + " = " + wrkResul);
        }
        // END-PERFORM.
    }

    /**
     * Corresponds to COBOL paragraph 0300-FINALIZAR.
     * Displays the end-of-processing message.
     */
    private void perform0300Finalizar() {
        // DISPLAY '=========================================='
        System.out.println("==========================================");
        // DISPLAY 'FINAL DE PROCESSAMENTO'
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Entry point for the application.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        new Progcob14().run();
    }
}