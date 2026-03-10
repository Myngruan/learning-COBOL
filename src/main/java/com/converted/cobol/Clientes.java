package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: CLIENTES
 * OBJETIVO: SISTEMA DE GESTAO DE CLIENTES
 * @author auto-converted from LUCAS
 */
public class Clientes {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-OPCAO PIC X(1).
    private String wrkOpcao = "";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal para a lógica do programa.
     * Corresponde à PROCEDURE DIVISION do COBOL.
     */
    public void run() {
        // DISPLAY TELA.
        displayTela();
        
        // ACCEPT WRK-OPCAO.
        // Lê a entrada do usuário a partir do console.
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String input = scanner.nextLine();
                // Garante que pegamos apenas o primeiro caractere, como em PIC X(1)
                if (!input.isEmpty()) {
                    wrkOpcao = input.substring(0, 1);
                }
            }
        }
        
        // STOP RUN.
        // A execução do programa termina ao final deste método.
        // Para garantir que a cor de fundo não persista no terminal, resetamos as cores.
        resetConsoleColors();
    }

    // ── Seções convertidas ───────────────────────────────────────────────

    /**
     * Emula a SCREEN SECTION 'TELA'.
     * Limpa a tela, posiciona o cursor e define a cor de fundo para azul.
     * Este método requer um terminal compatível com sequências de escape ANSI.
     */
    private void displayTela() {
        // COBOL:
        // 01 TELA.
        //    05 LIMPA-TELA.
        //       10 BLANK SCREEN.
        //       10 LINE 01 COLUMN 01 ERASE EOL
        //          BACKGROUND-COLOR 1. (Azul)

        // \033[H  - Move o cursor para a posição inicial (home - linha 1, coluna 1)
        // \033[2J - Limpa a tela inteira (J com parâmetro 2). Cobre BLANK SCREEN e ERASE EOL.
        // \033[44m - Define a cor de fundo para azul (código ANSI para background blue).
        System.out.print("\033[H\033[2J\033[44m");
        System.out.flush();
    }

    /**
     * Reseta as cores do console para o padrão.
     */
    private void resetConsoleColors() {
        // \033[0m - Código ANSI para resetar todos os atributos de formatação.
        System.out.print("\033[0m");
        System.out.flush();
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método main para executar a aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception se ocorrer um erro inesperado.
     */
    public static void main(String[] args) throws Exception {
        new Clientes().run();
    }
}