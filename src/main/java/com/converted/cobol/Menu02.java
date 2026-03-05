package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: MENU02
 * OBJETIVO: LISTANDO O CARDAPIO
 * @author auto-converted from LUCAS
 */
public class Menu02 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * Corresponds to: 77 WRK-OPCAO PIC X(1).
     */
    private String wrkOpcao = "";

    /**
     * Corresponds to: 77 WRK-TITULO PIC X(20).
     */
    private String wrkTitulo = "";

    // ── Inner classes para tipos auxiliares ───────────────────────────────

    /**
     * Helper class to hold ANSI escape codes for terminal control,
     * emulating COBOL's screen color capabilities.
     */
    static class AnsiConsole {
        public static final String RESET = "\u001B[0m";
        
        // COBOL color 2 (GREEN) for background is ANSI code 42
        public static final String BACKGROUND_GREEN = "\u001B[42m";

        /**
         * Clears the terminal screen. Equivalent to BLANK SCREEN.
         */
        public static void clearScreen() {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }

        /**
         * Positions the cursor at a given line and column.
         * @param line The line number (1-based).
         * @param column The column number (1-based).
         */
        public static void positionCursor(int line, int column) {
            System.out.printf("\033[%d;%dH", line, column);
        }
    }

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Main execution logic, equivalent to the COBOL PROCEDURE DIVISION.
     */
    public void run() {
        // COBOL: MOVE '- MENU - ' TO WRK-TITULO.
        wrkTitulo = "- MENU - ";
        
        // COBOL: DISPLAY TELA.
        // COBOL: ACCEPT MENU.
        // These two COBOL verbs are combined as they operate on the same screen.
        displayAndAcceptMenu();
        
        // COBOL: STOP RUN.
        // The program finishes after accepting the input.
    }

    // ── Parágrafos/Telas convertidos ──────────────────────────────────────

    /**
     * Handles the SCREEN SECTION logic for TELA and MENU.
     * It displays the screen layout and accepts user input.
     */
    private void displayAndAcceptMenu() {
        // From SCREEN SECTION: 01 TELA.
        // 05 LIMPA-TELA.
        //    10 BLANK SCREEN.
        AnsiConsole.clearScreen();

        //    10 LINE 01 COLUMN 01 PIC X(20) ERASE EOL
        //       BACKGROUND-COLOR 2 FROM WRK-TITULO.
        AnsiConsole.positionCursor(1, 1);
        // Using String.format to pad the string to 20 characters, simulating PIC X(20) and ERASE EOL
        System.out.print(AnsiConsole.BACKGROUND_GREEN + String.format("%-20s", wrkTitulo) + AnsiConsole.RESET);

        // From SCREEN SECTION: 01 MENU.
        //    05 LINE 07 COLUMN 15 VALUE '1 - INCLUIR'.
        AnsiConsole.positionCursor(7, 15);
        System.out.print("1 - INCLUIR");

        //    05 LINE 08 COLUMN 15 VALUE '2 - CONSULTAR'.
        AnsiConsole.positionCursor(8, 15);
        System.out.print("2 - CONSULTAR");

        //    05 LINE 09 COLUMN 15 VALUE '3 - ALTERAR'.
        AnsiConsole.positionCursor(9, 15);
        System.out.print("3 - ALTERAR");

        //    05 LINE 10 COLUMN 15 VALUE '4 - EXCLUIR'.
        AnsiConsole.positionCursor(10, 15);
        System.out.print("4 - EXCLUIR");

        //    05 LINE 11 COLUMN 15 VALUE '5 - RELATORIO'.
        AnsiConsole.positionCursor(11, 15);
        System.out.print("5 - RELATORIO");

        //    05 LINE 12 COLUMN 15 VALUE 'X - SAIDA'.
        AnsiConsole.positionCursor(12, 15);
        System.out.print("X - SAIDA");

        //    05 LINE 14 COLUMN 15 VALUE 'OPCAO: '.
        AnsiConsole.positionCursor(14, 15);
        System.out.print("OPCAO: ");

        //    05 LINE 14 COLUMN 23 USING WRK-OPCAO.
        // The cursor is now at line 14, column 23, ready for input.
        try (Scanner scanner = new Scanner(System.in)) {
            String input = scanner.nextLine();
            if (input != null && !input.isEmpty()) {
                // PIC X(1) takes the first character
                wrkOpcao = input.substring(0, 1);
            } else {
                wrkOpcao = " "; // Default to space if input is empty
            }
        }
        
        // The original program does not use the input value, so we simply terminate.
        // For a real application, a switch or if/else block would follow here.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Entry point for the application.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        new Menu02().run();
    }
}