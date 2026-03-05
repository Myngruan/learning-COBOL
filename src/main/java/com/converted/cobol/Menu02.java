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

    // ── Inner classes para emulação de tela (SCREEN SECTION) ──────────────
    
    /**
     * Helper class to emulate COBOL SCREEN SECTION functionalities using ANSI escape codes.
     * This provides basic screen clearing, coloring, and positioning for modern terminals.
     */
    static class ConsoleUI {
        public static final String ANSI_RESET = "\u001B[0m";
        public static final String ANSI_CLS = "\033[H\033[2J";
        public static final String ANSI_ERASE_EOL = "\u001B[K";

        /**
         * Clears the console screen.
         * Corresponds to BLANK SCREEN.
         */
        public static void clearScreen() {
            System.out.print(ANSI_CLS);
            System.out.flush();
        }

        /**
         * Maps COBOL color numbers to ANSI background color codes.
         * COBOL Colors: 1-AZUL, 2-VERDE, 3-AZUL CLARO, 4-VERMELHO, 5-ROXO, 6-DOURADO, 7-CINZA
         * @param cobolColor The color number from COBOL (1-7).
         * @return The corresponding ANSI background color code.
         */
        private static String getAnsiBackgroundColor(int cobolColor) {
            return switch (cobolColor) {
                case 1 -> "\u001B[44m"; // Blue
                case 2 -> "\u001B[42m"; // Green
                case 3 -> "\u001B[46m"; // Cyan (Azul Claro)
                case 4 -> "\u001B[41m"; // Red
                case 5 -> "\u001B[45m"; // Magenta (Roxo)
                case 6 -> "\u001B[43m"; // Yellow (Dourado)
                case 7 -> "\u001B[47m"; // White (Cinza)
                default -> ""; // No color
            };
        }

        /**
         * Displays the screen title area defined in 'TELA'.
         * @param title The text to display in the title area.
         */
        public static void displayTela(String title) {
            // 10 BLANK SCREEN.
            clearScreen();

            // 10 LINE 01 COLUMN 01 PIC X(20) ERASE EOL BACKGROUND-COLOR 2 FROM WRK-TITULO.
            // We simulate LINE 01 COLUMN 01 by printing at the top of the cleared screen.
            String bgColor = getAnsiBackgroundColor(2); // Green
            System.out.print(bgColor + title + ANSI_ERASE_EOL + ANSI_RESET);
            // The COBOL screen section doesn't automatically add a newline, but for console
            // flow, it's better to move to the next line after printing the header.
            System.out.println();
        }

        /**
         * Displays the menu options and accepts user input, as defined in 'MENU'.
         * @return The single character option entered by the user.
         */
        public static String acceptMenu() {
            // Simulate positioning by printing newlines.
            // Title is on line 1. Menu starts on line 7. Print 5 blank lines for lines 2-6.
            for (int i = 2; i < 7; i++) {
                System.out.println();
            }

            // Display static menu items, simulating COLUMN 15 with 14 spaces of padding.
            String padding = " ".repeat(14);
            System.out.println(padding + "1 - INCLUIR");    // LINE 07
            System.out.println(padding + "2 - CONSULTAR");  // LINE 08
            System.out.println(padding + "3 - ALTERAR");    // LINE 09
            System.out.println(padding + "4 - EXCLUIR");    // LINE 10
            System.out.println(padding + "5 - RELATORIO");  // LINE 11
            System.out.println(padding + "X - SAIDA");      // LINE 12

            System.out.println(); // Blank line for LINE 13

            // Display prompt and get input for WRK-OPCAO.
            // LINE 14 COLUMN 15 VALUE 'OPCAO: '.
            // LINE 14 COLUMN 23 USING WRK-OPCAO.
            System.out.print(padding + "OPCAO: ");
            
            String option;
            try (Scanner scanner = new Scanner(System.in)) {
                String input = scanner.nextLine().toUpperCase();
                if (input != null && !input.isEmpty()) {
                    option = input.substring(0, 1);
                } else {
                    // COBOL would typically read a space if nothing is entered.
                    option = " ";
                }
            }
            return option;
        }
    }

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Main execution logic, equivalent to the PROCEDURE DIVISION.
     */
    public void run() {
        // MOVE '- MENU - ' TO WRK-TITULO.
        this.wrkTitulo = "- MENU - ";

        // DISPLAY TELA.
        ConsoleUI.displayTela(this.wrkTitulo);

        // ACCEPT MENU.
        this.wrkOpcao = ConsoleUI.acceptMenu();

        // STOP RUN.
        // The program finishes when the run() method returns.
        // The chosen option is stored in wrkOpcao but not used further in this program.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    public static void main(String[] args) {
        new Menu02().run();
    }
}