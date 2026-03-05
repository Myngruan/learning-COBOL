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
     * COBOL: 77 WRK-OPCAO PIC X(1).
     */
    private String wrkOpcao = "";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        try {
            // COBOL: DISPLAY TELA.
            displayTela();

            // COBOL: ACCEPT WRK-OPCAO.
            try (Scanner scanner = new Scanner(System.in)) {
                if (scanner.hasNextLine()) {
                    String input = scanner.nextLine();
                    if (!input.isEmpty()) {
                        wrkOpcao = input.substring(0, 1);
                    }
                }
            }
            
            // COBOL: STOP RUN.
            // A execução termina ao final deste método.

        } finally {
            // Garante que o terminal seja restaurado ao seu estado normal,
            // independentemente de como o programa termina.
            resetTerminal();
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Emula a SCREEN SECTION 'TELA'.
     * Limpa a tela e define a cor de fundo usando códigos de escape ANSI.
     * Esta é uma abordagem comum para replicar a funcionalidade de tela do COBOL
     * em um ambiente de console Java moderno.
     */
    private void displayTela() {
        // COBOL: 01 TELA.
        //           05 LIMPA-TELA.
        //               10 BLANK SCREEN.
        //               10 LINE 01 COLUMN 01 ERASE EOL
        //               BACKGROUND-COLOR 1. (1 = AZUL)

        // \033[H: Move o cursor para a posição inicial (linha 1, coluna 1)
        // \033[2J: Limpa toda a tela
        final String CLEAR_SCREEN = "\033[H\033[2J";

        // \033[44m: Define a cor de fundo como azul
        final String BACKGROUND_BLUE = "\033[44m";

        System.out.print(CLEAR_SCREEN + BACKGROUND_BLUE);
        System.out.flush(); // Garante que os códigos sejam enviados imediatamente para o terminal
    }

    /**
     * Restaura as cores e o estado padrão do terminal.
     */
    private void resetTerminal() {
        // \033[0m: Código ANSI para resetar todos os atributos de formatação (cor, negrito, etc.)
        System.out.print("\033[0m");
        System.out.flush();
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método principal para executar o programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Clientes().run();
    }
}