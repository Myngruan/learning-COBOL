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
    private String wrkOpcao = "";
    private String wrkModulo = "";
    private String wrkTecla = "";

    // ── Console I/O Helper ────────────────────────────────────────────────
    private final Scanner scanner = new Scanner(System.in);

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        principal();
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Validandoescolhamenu().run();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Seção principal que orquestra a execução do programa.
     * COBOL: 0001-PRINCIPAL SECTION.
     */
    private void principal() {
        iniciar();
        processar();
        finalizar();
        // COBOL: STOP RUN.
    }

    /**
     * Inicializa o programa, exibindo a tela inicial e o menu.
     * COBOL: 1000-INICIAR.
     */
    private void iniciar() {
        displayTela();
        acceptMenu();
    }

    /**
     * Processa a opção escolhida pelo usuário no menu.
     * COBOL: 2000-PROCESSAR.
     */
    private void processar() {
        // COBOL: EVALUATE WRK-OPCAO
        if ("1".equals(wrkOpcao)) {
            // WHEN 1
            incluir();
        } else if ("2".equals(wrkOpcao)) {
            // WHEN 2
            // COBOL: CONTINUE
        } else if ("3".equals(wrkOpcao)) {
            // WHEN 3
            // COBOL: CONTINUE
        } else if ("4".equals(wrkOpcao)) {
            // WHEN 4
            // COBOL: CONTINUE
        } else if ("5".equals(wrkOpcao)) {
            // WHEN 5
            // COBOL: CONTINUE
        } else {
            // WHEN OTHER
            if (!"X".equalsIgnoreCase(wrkOpcao)) {
                System.out.println("ENTRE COM A OPCAO CORRETA");
            }
        }
    }

    /**
     * Finaliza a execução do programa, liberando recursos.
     * COBOL: 3000-FINALIZAR.
     */
    private void finalizar() {
        // COBOL: CONTINUE.
        scanner.close();
    }

    /**
     * Lógica para o módulo de inclusão.
     * COBOL: 5000-INCLUIR.
     */
    private void incluir() {
        // COBOL: MOVE 'MODULO - INCLUSAO ' TO WRK-MODULO.
        wrkModulo = "MODULO - INCLUSAO ";
        displayTela();
        
        // COBOL: ACCEPT WRK-TECLA AT 1620.
        // Simula a espera por uma tecla em uma posição específica da tela.
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n"); // Simula posicionamento de linha (16)
        System.out.println("                   Pressione ENTER para continuar..."); // Simula posicionamento de coluna (20)
        
        String input = scanner.nextLine();
        if (input.isEmpty()) {
            wrkTecla = " ";
        } else {
            wrkTecla = input.substring(0, 1);
        }
    }

    // ── SCREEN SECTION Helpers ────────────────────────────────────────────

    /**
     * Simula a exibição da tela principal.
     * COBOL: 01 TELA.
     */
    private void displayTela() {
        // COBOL: BLANK SCREEN.
        // Simula a limpeza da tela imprimindo várias linhas em branco.
        for (int i = 0; i < 50; ++i) {
            System.out.println();
        }

        // COBOL: LINE 01 COLUMN 01 PIC X(20) ERASE EOL BACKGROUND-COLOR 3.
        // COBOL: LINE 01 COLUMN 25 PIC X(20) BACKGROUND-COLOR 3 FOREGROUND-COLOR 0 FROM 'SISTEMA DE CLIENTES'.
        // A simulação de cores e posicionamento exato não é padrão no console Java.
        System.out.println("================================================================================");
        System.out.println("                        SISTEMA DE CLIENTES                                     ");
        
        // COBOL: LINE 02 COLUMN 01 PIC X(25) ERASE EOL BACKGROUND-COLOR 1 FROM WRK-MODULO.
        System.out.printf("%-80s\n", wrkModulo);
        System.out.println("================================================================================");
        System.out.println(); // Linha em branco para espaçamento
    }

    /**
     * Simula a exibição do menu e a captura da opção do usuário.
     * COBOL: 01 MENU.
     */
    private void acceptMenu() {
        // COBOL: LINE 07 COLUMN 15 VALUE '1 - INCLUIR'.
        System.out.println("              1 - INCLUIR");
        // COBOL: LINE 08 COLUMN 15 VALUE '2 - CONSULTAR'.
        System.out.println("              2 - CONSULTAR");
        // COBOL: LINE 09 COLUMN 15 VALUE '3 - ALTERAR'.
        System.out.println("              3 - ALTERAR");
        // COBOL: LINE 10 COLUMN 15 VALUE '4 - EXCLUIR'.
        System.out.println("              4 - EXCLUIR");
        // COBOL: LINE 11 COLUMN 15 VALUE '5 - RELATORIO'.
        System.out.println("              5 - RELATORIO");
        // COBOL: LINE 12 COLUMN 15 VALUE 'X - SAIDA'.
        System.out.println("              X - SAIDA");
        System.out.println();

        // COBOL: LINE 14 COLUMN 15 VALUE 'OPCAO: '.
        // COBOL: LINE 14 COLUMN 23 USING WRK-OPCAO.
        System.out.print("              OPCAO: ");
        String input = scanner.nextLine().toUpperCase();
        if (input.isEmpty()) {
            wrkOpcao = " ";
        } else {
            wrkOpcao = input.substring(0, 1);
        }
    }
}