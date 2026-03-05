package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: VALIDANDOESCOLHAMENU
 * OBJETIVO: VALIDANDO ESCOLHA MENU
 * AUTOR: LUCAS
 * @author auto-converted
 */
public class Validandoescolhamenu {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-OPCAO    PIC X(1).
    private String wrkOpcao = "";

    // 77 WRK-MODULO   PIC X(25).
    private String wrkModulo = "";

    // 77 WRK-TECLA    PIC X(1).
    private String wrkTecla = "";

    // ── Utilitários de console para entrada do usuário ───────────────────
    private final Scanner scanner = new Scanner(System.in);

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try {
            principal();
        } finally {
            scanner.close();
        }
    }

    /**
     * Parágrafo principal que orquestra a execução.
     * COBOL: 0001-PRINCIPAL SECTION.
     */
    private void principal() {
        iniciar();
        processar();
        finalizar();
        // COBOL: STOP RUN.
    }

    /**
     * Inicialização do programa.
     * COBOL: 1000-INICIAR.
     */
    private void iniciar() {
        // COBOL: DISPLAY TELA.
        displayTela();
        // COBOL: ACCEPT MENU.
        acceptMenu();
    }

    /**
     * Processamento principal baseado na opção do usuário.
     * COBOL: 2000-PROCESSAR.
     */
    private void processar() {
        // COBOL: EVALUATE WRK-OPCAO
        switch (wrkOpcao.toUpperCase()) {
            case "1" -> incluir();
            case "2", "3", "4", "5" -> {
                // COBOL: CONTINUE
                // Nenhuma ação definida para estas opções no programa original.
            }
            case "X" -> {
                // Saída explícita, o programa terminará naturalmente.
            }
            default -> {
                // COBOL: WHEN OTHER
                // IF WRK-OPCAO NOT EQUAL 'X'
                //     DISPLAY 'ENTRE COM A OPCAO CORRETA'
                // END-IF
                System.out.println("\n              ENTRE COM A OPCAO CORRETA");
                pressAnyKeyToContinue();
            }
        }
    }

    /**
     * Finalização do programa.
     * COBOL: 3000-FINALIZAR.
     */
    private void finalizar() {
        // COBOL: CONTINUE.
        // Nenhuma ação de finalização necessária.
    }

    /**
     * Lógica para a opção de inclusão.
     * COBOL: 5000-INCLUIR.
     */
    private void incluir() {
        // COBOL: MOVE 'MODULO - INCLUSAO ' TO WRK-MODULO.
        wrkModulo = padRight("MODULO - INCLUSAO", 25);

        // COBOL: DISPLAY TELA.
        displayTela();

        // COBOL: ACCEPT WRK-TECLA AT 1620.
        // Simula a espera por uma tecla em uma posição específica da tela.
        System.out.println("\n\n\n"); // Simula posicionamento na linha 16
        System.out.print("                   "); // Simula posicionamento na coluna 20
        pressAnyKeyToContinue();
    }

    // ── Simulação da SCREEN SECTION ───────────────────────────────────────

    /**
     * Simula a renderização da tela 'TELA'.
     * COBOL: 01 TELA.
     */
    private void displayTela() {
        // ANSI escape codes para cores e controle do terminal
        final String BG_CYAN = "\u001B[46m";
        final String BG_BLUE = "\u001B[44m";
        final String FG_BLACK = "\u001B[30m";
        final String RESET = "\u001B[0m";
        final String CLEAR_SCREEN = "\033[H\033[2J";

        // COBOL: 10 BLANK SCREEN.
        System.out.print(CLEAR_SCREEN);
        System.out.flush();

        // COBOL: 10 LINE 01 ... BACKGROUND-COLOR 3 ... FROM 'SISTEMA DE CLIENTES'.
        System.out.print(BG_CYAN + FG_BLACK);
        System.out.print(padRight("", 24)); // Col 1 a 24
        System.out.print(padRight("SISTEMA DE CLIENTES", 20)); // Col 25
        System.out.println(RESET); // ERASE EOL é implícito com println e reset

        // COBOL: 10 LINE 02 ... BACKGROUND-COLOR 1 FROM WRK-MODULO.
        System.out.print(BG_BLUE);
        System.out.print(padRight(wrkModulo, 25));
        System.out.println(RESET);

        // Adiciona linhas em branco para espaçamento até o menu
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
    }

    /**
     * Simula a renderização da tela 'MENU' e captura a entrada do usuário.
     * COBOL: 01 MENU.
     */
    private void acceptMenu() {
        // COBOL: 05 LINE 07 ...
        System.out.println("              1 - INCLUIR");
        System.out.println("              2 - CONSULTAR");
        System.out.println("              3 - ALTERAR");
        System.out.println("              4 - EXCLUIR");
        System.out.println("              5 - RELATORIO");
        System.out.println("              X - SAIDA");
        System.out.println();
        System.out.print("              OPCAO: ");

        // COBOL: 05 ... USING WRK-OPCAO.
        if (scanner.hasNextLine()) {
            String input = scanner.nextLine();
            if (input != null && !input.isEmpty()) {
                wrkOpcao = input.substring(0, 1);
            } else {
                wrkOpcao = " "; // Comportamento COBOL: entrada vazia é espaço
            }
        }
    }

    /**
     * Helper para simular "pressione qualquer tecla para continuar".
     */
    private void pressAnyKeyToContinue() {
        System.out.println("Pressione Enter para continuar...");
        if (scanner.hasNextLine()) {
            wrkTecla = scanner.nextLine();
        }
    }

    /**
     * Helper para preencher uma string à direita com espaços, similar ao COBOL.
     * @param s A string original.
     * @param n O tamanho total desejado.
     * @return A string preenchida.
     */
    private String padRight(String s, int n) {
        if (s == null) {
            s = "";
        }
        return String.format("%-" + n + "s", s);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Validandoescolhamenu().run();
    }
}