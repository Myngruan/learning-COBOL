package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: MENU01
 * <p>
 * Este programa Java simula a funcionalidade de um programa COBOL que utiliza
 * a SCREEN SECTION para limpar a tela, posicionar o cursor e definir uma cor
 * de fundo azul. Ele então aguarda a entrada de um único caractere do usuário.
 * A interação com o terminal é realizada através de sequências de escape ANSI.
 *
 * @author auto-converted
 */
public class Menu01 {

    // ── Constantes para controle do terminal (simulando SCREEN SECTION) ──
    /**
     * Reseta todas as formatações de texto e cor do terminal.
     */
    private static final String ANSI_RESET = "\u001B[0m";

    /**
     * Limpa a tela e posiciona o cursor no canto superior esquerdo (linha 1, coluna 1).
     * Corresponde a 'BLANK SCREEN' e 'LINE 01 COLUMN 01'.
     */
    private static final String ANSI_CLEAR_SCREEN = "\u001B[H\u001B[2J";

    /**
     * Define a cor de fundo como azul.
     * Corresponde a 'BACKGROUND-COLOR 1' (AZUL).
     */
    private static final String ANSI_BLUE_BACKGROUND = "\u001B[44m";


    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    /**
     * Mapeamento de: 77 WRK-OPCAO PIC X(1).
     */
    private String wrkOpcao = "";


    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        try {
            // COBOL: DISPLAY TELA.
            displayTela();

            // COBOL: ACCEPT WRK-OPCAO.
            // Lê uma linha da entrada padrão e pega o primeiro caractere.
            // Esta é uma adaptação comum, já que a leitura de um único caractere
            // sem pressionar Enter não é padrão no console Java.
            try (Scanner scanner = new Scanner(System.in)) {
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    if (!input.isEmpty()) {
                        this.wrkOpcao = input.substring(0, 1);
                    } else {
                        this.wrkOpcao = " "; // Comportamento padrão para entrada vazia
                    }
                }
            }
            // O programa original não utiliza o valor de WRK-OPCAO.
            // A variável é preenchida para manter a fidelidade ao fluxo original.

        } finally {
            // Garante que o terminal volte ao normal, mesmo que ocorra um erro.
            System.out.print(ANSI_RESET);
            System.out.flush();
        }
        // COBOL: STOP RUN.
        // O programa termina quando o método run() é concluído.
    }

    // ── Parágrafos convertidos (ou métodos auxiliares) ───────────────────
    /**
     * Simula a execução da SCREEN SECTION 'TELA'.
     * Aplica a cor de fundo e limpa a tela do console.
     */
    private void displayTela() {
        // A SCREEN SECTION define uma série de operações de tela:
        // 1. BLANK SCREEN
        // 2. LINE 01 COLUMN 01 ERASE EOL
        // 3. BACKGROUND-COLOR 1 (AZUL)
        // A combinação de ANSI_BLUE_BACKGROUND e ANSI_CLEAR_SCREEN realiza todas essas ações.
        System.out.print(ANSI_BLUE_BACKGROUND + ANSI_CLEAR_SCREEN);
        System.out.flush();
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     *
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Menu01().run();
    }
}