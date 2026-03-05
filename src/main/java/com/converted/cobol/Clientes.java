package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: CLIENTES
 * OBJETIVO: SISTEMA DE GESTAO DE CLIENTES
 * @author LUCAS (auto-converted)
 */
public class Clientes {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * Mapeado de: 77 WRK-OPCAO PIC X(1).
     */
    private String wrkOpcao = "";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        try (Scanner consoleScanner = new Scanner(System.in)) {
            // COBOL: DISPLAY TELA.
            displayTela();

            // COBOL: ACCEPT WRK-OPCAO.
            // Lê a próxima linha de entrada do console.
            String input = consoleScanner.nextLine();
            if (input != null && !input.isEmpty()) {
                // Pega apenas o primeiro caractere, simulando PIC X(1).
                wrkOpcao = input.substring(0, 1);
            }
        } finally {
            // Garante que o terminal volte ao normal após a execução.
            resetConsole();
        }
        // COBOL: STOP RUN.
        // A execução do método run() termina, finalizando o programa.
    }

    // ── Parágrafos/Seções convertidos ─────────────────────────────────────

    /**
     * Simula a SCREEN SECTION 'TELA' do COBOL.
     * Limpa a tela, posiciona o cursor e define a cor de fundo para azul.
     * Utiliza sequências de escape ANSI para controle do terminal.
     *
     * <p><b>COBOL Original:</b></p>
     * <pre>
     * SCREEN SECTION.
     * 01 TELA.
     *     05 LIMPA-TELA.
     *         10 BLANK SCREEN.
     *         10 LINE 01 COLUMN 01 ERASE EOL
     *             BACKGROUND-COLOR 1.
     * </pre>
     */
    private void displayTela() {
        // \u001B[44m: Define a cor de fundo para azul (BACKGROUND-COLOR 1).
        // \u001B[2J: Limpa a tela inteira (BLANK SCREEN).
        // \u001B[H: Move o cursor para a posição inicial (LINE 01 COLUMN 01).
        System.out.print("\u001B[44m\u001B[2J\u001B[H");
        System.out.flush(); // Garante que os comandos sejam enviados imediatamente.
    }

    /**
     * Reseta a formatação do console para o padrão.
     * É uma boa prática para não deixar o terminal do usuário modificado.
     */
    private void resetConsole() {
        // \u001B[0m: Reseta todos os atributos de formatação (cores, etc.).
        System.out.print("\u001B[0m");
        System.out.flush();
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método main para iniciar a execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Clientes().run();
    }
}