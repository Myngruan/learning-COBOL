package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: SUBMENU
 * @author auto-converted
 */
public class Submenu {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private String wrkOpcao = "";
    private String wrkModulo = "";
    private String wrkTecla = ""; // Not used in the original logic, but declared
    private String wrkOpcaoRelato = "";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            // Corresponds to 0001-PRINCIPAL SECTION
            principal();
        } finally {
            // Ensure resources are closed even if an error occurs
            TerminalUI.close();
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponds to 0001-PRINCIPAL SECTION.
     */
    private void principal() {
        iniciar();
        processar();
        finalizar();
        // Corresponds to STOP RUN
    }

    /**
     * Corresponds to 1000-INICIAR.
     */
    private void iniciar() {
        // The original COBOL code has a logical gap. It evaluates WRK-OPCAO
        // but never accepts input for it. The only ACCEPT is for WRK-OPCAO-RELATO
        // inside a specific branch (WHEN 5).
        // To make this program runnable, we will simulate the main menu input here.
        // TODO: Replace this with the actual main menu logic if it becomes available.

        wrkModulo = "MÓDULO DE RELATÓRIOS"; // Example value for the header

        // Corresponds to DISPLAY TELA
        TerminalUI.displayTela(wrkModulo);

        // This part is added to bridge the logical gap in the source COBOL
        System.out.println("\n--- MENU PRINCIPAL (Simulado) ---");
        System.out.println("1 - Relatório Tela (Direto)");
        System.out.println("2 - Opção 2 (Não implementado)");
        System.out.println("3 - Opção 3 (Não implementado)");
        System.out.println("4 - Opção 4 (Não implementado)");
        System.out.println("5 - Submenu de Relatórios");
        System.out.println("X - Sair");
        System.out.print("Opção: ");
        wrkOpcao = TerminalUI.readInput(1);
    }

    /**
     * Corresponds to 2000-PROCESSAR.
     */
    private void processar() {
        // Corresponds to EVALUATE WRK-OPCAO
        switch (wrkOpcao.toUpperCase()) {
            case "1" ->
                // PERFORM 5000-RELATORIO-TELA
                relatorioTela();
            case "2", "3", "4" -> {
                // CONTINUE
                System.out.println("Opção " + wrkOpcao + " não implementada.");
            }
            case "5" -> {
                // ACCEPT MENU-RELATO
                wrkOpcaoRelato = TerminalUI.acceptMenuRelato();

                // IF WRK-OPCAO-RELATO EQUAL 1
                if ("1".equals(wrkOpcaoRelato)) {
                    // PERFORM 5000-RELATORIO-TELA
                    relatorioTela();
                }
                // IF WRK-OPCAO-RELATO EQUAL 2
                if ("2".equals(wrkOpcaoRelato)) {
                    // PERFORM 5010-RELATORIO-DISCO
                    relatorioDisco();
                }
            }
            default -> {
                // WHEN OTHER
                // IF WRK-OPCAO NOT EQUAL 'X'
                if (!"X".equalsIgnoreCase(wrkOpcao)) {
                    // DISPLAY 'ENTRE COM OPCAO CORRETA'
                    System.out.println("ENTRE COM OPCAO CORRETA");
                }
            }
        }
    }

    /**
     * Corresponds to 3000-FINALIZAR.
     */
    private void finalizar() {
        // CONTINUE
        System.out.println("\nPrograma finalizado.");
    }

    /**
     * Corresponds to 5000-RELATORIO-TELA.
     */
    private void relatorioTela() {
        // CONTINUE
        System.out.println(">>> Executando 5000-RELATORIO-TELA...");
        // TODO: Implementar a lógica de geração de relatório em tela.
    }

    /**
     * Corresponds to 5010-RELATORIO-DISCO.
     */
    private void relatorioDisco() {
        // CONTINUE
        System.out.println(">>> Executando 5010-RELATORIO-DISCO...");
        // TODO: Implementar a lógica de geração de relatório em disco.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Submenu().run();
    }

    // ── Inner classes para simulação de I/O ───────────────────────────────

    /**
     * Helper class to simulate COBOL SCREEN SECTION functionalities.
     * Provides methods for clearing the screen, displaying formatted text with colors,
     * and accepting user input.
     */
    static class TerminalUI {
        private static final Scanner scanner = new Scanner(System.in);

        // ANSI escape codes for colors
        // COBOL color 3 is often Blue, 1 is often Cyan, 0 is often Black
        public static final String ANSI_RESET = "\u001B[0m";
        public static final String ANSI_BLACK_FG = "\u001B[30m";
        public static final String ANSI_BLUE_BG = "\u001B[44m";
        public static final String ANSI_CYAN_BG = "\u001B[46m";

        /**
         * Simulates BLANK SCREEN and the TELA screen definition.
         * @param wrkModulo The module name to display in the header.
         */
        public static void displayTela(String wrkModulo) {
            // Simulates BLANK SCREEN
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // LINE 01: Combines the two parts of the first line
            System.out.print(ANSI_BLUE_BG);
            System.out.print(" ".repeat(24)); // Padding for COLUMN 25
            System.out.print(ANSI_BLACK_FG);
            System.out.print("SISTEMA DE CLIENTES "); // Padded to 20
            System.out.println(ANSI_RESET); // ERASE EOL is implicit with println and reset

            // LINE 02: Displays the module name
            System.out.print(ANSI_CYAN_BG);
            System.out.printf("%-25s", wrkModulo); // Left-align and pad to 25
            System.out.println(ANSI_RESET);
        }

        /**
         * Simulates ACCEPT MENU-RELATO.
         * @return The user's single-character choice.
         */
        public static String acceptMenuRelato() {
            System.out.println();
            // LINE 12 COLUMN 40 VALUE '1 - EM TELA'
            System.out.println(" ".repeat(39) + "1 - EM TELA");
            // LINE 13 COLUMN 40 VALUE '2 - EM DISCO'
            System.out.println(" ".repeat(39) + "2 - EM DISCO");
            System.out.println();
            // LINE 15 COLUMN 40 VALUE 'OPCAO......: '
            System.out.print(" ".repeat(39) + "OPCAO......: ");

            // LINE 15 COLUMN 53 USING WRK-OPCAO-RELATO
            return readInput(1);
        }

        /**
         * Reads a line of input from the console and truncates to the specified length,
         * mimicking COBOL's ACCEPT behavior for a fixed-size field.
         * @param length The desired length of the string.
         * @return The processed input string.
         */
        public static String readInput(int length) {
            String input = scanner.nextLine();
            if (input == null) {
                input = "";
            }
            if (input.length() > length) {
                return input.substring(0, length);
            }
            return input;
        }

        /**
         * Closes the underlying scanner resource.
         */
        public static void close() {
            scanner.close();
        }
    }
}