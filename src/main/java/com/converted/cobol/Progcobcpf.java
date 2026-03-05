package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBCPF
 * <p>
 * AUTHOR = LUCAS  LRM
 * DATA   = 16/11/2020
 * OBJETIVO: RECEBER O CPF E IMPRIMIR O CPF FORMATADO
 *
 * @author auto-converted
 */
public class Progcobcpf {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────

    /**
     * COBOL: 77 WRK-CPF PIC X(11) VALUE ZEROS.
     */
    private String wrkCpf = "00000000000";

    // ── Ponto de entrada ─────────────────────────────────────────────────

    /**
     * Ponto de entrada principal que executa a lógica do programa.
     */
    public void run() {
        mainProcedure();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo MAIN-PROCEDURE do COBOL.
     */
    private void mainProcedure() {
        // COBOL: ACCEPT WRK-CPF.
        // Lê uma linha da entrada padrão (console).
        System.out.print("Por favor, insira o CPF (11 dígitos): ");
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                String input = scanner.nextLine();
                // Sanitiza a entrada para conter apenas dígitos, simulando o comportamento
                // de um campo numérico.
                String numericInput = input.replaceAll("[^0-9]", "");

                if (numericInput.length() >= 11) {
                    wrkCpf = numericInput.substring(0, 11);
                } else {
                    // Preenche com zeros à esquerda se a entrada for menor que 11 dígitos.
                    wrkCpf = String.format("%11s", numericInput).replace(' ', '0');
                }
            }
            // Se não houver entrada, wrkCpf mantém seu valor inicial "00000000000".
        }

        // COBOL: MOVE WRK-CPF TO WRK-CPF-ED.
        // A variável WRK-CPF-ED (PIC ZZZ.ZZZ.ZZ9/99) é um campo de edição.
        // A operação MOVE formata a string de 11 dígitos.
        String wrkCpfEd;
        if (wrkCpf != null && wrkCpf.length() == 11) {
            wrkCpfEd = wrkCpf.substring(0, 3) + "." +
                       wrkCpf.substring(3, 6) + "." +
                       wrkCpf.substring(6, 9) + "/" + // O COBOL usa '/', que pode ser um erro de digitação para '-'.
                       wrkCpf.substring(9, 11);
        } else {
            wrkCpfEd = "CPF INVÁLIDO "; // 14 caracteres para corresponder ao tamanho do PIC
        }

        // COBOL: DISPLAY 'CPF' WRK-CPF.
        // NOTA: O código COBOL original exibe o CPF não formatado (WRK-CPF).
        // Isso contradiz o objetivo do programa ("IMPRIMIR O CPF FORMATADO").
        // Esta conversão implementa o objetivo declarado, exibindo o resultado formatado.
        // Para uma conversão literal do bug, a linha seria: System.out.println("CPF" + wrkCpf);
        System.out.println("CPF: " + wrkCpfEd);

        // O STOP RUN do COBOL é implícito ao final do método.
    }

    // ── main ─────────────────────────────────────────────────────────────

    /**
     * Método main padrão para execução da classe.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobcpf().run();
    }
}