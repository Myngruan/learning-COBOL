package com.converted.cobol;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB02
 * @author auto-converted
 */
public class Progcob02 {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    // Nenhuma estrutura de dados complexa (nível 01) neste programa.

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NOME PIC X(20)  VALUE SPACES.
    private String wrkNome = "";

    // ── Handlers de arquivo (FILE SECTION) ────────────────────────────────
    // Nenhum arquivo é usado neste programa.

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        procedureDivision();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    /**
     * Contém a lógica principal da PROCEDURE DIVISION.
     */
    private void procedureDivision() {
        // O try-with-resources garante que o Scanner seja fechado corretamente.
        try (Scanner consoleScanner = new Scanner(System.in)) {
            // COBOL: ACCEPT WRK-NOME FROM CONSOLE.
            // Simula o comportamento do ACCEPT, que lê da entrada, truncando ou
            // preenchendo com espaços à direita para corresponder ao tamanho do campo.
            String input = "";
            if (consoleScanner.hasNextLine()) {
                input = consoleScanner.nextLine();
            }

            if (input.length() >= 20) {
                wrkNome = input.substring(0, 20);
            } else {
                // Preenche com espaços à direita para completar 20 caracteres.
                wrkNome = String.format("%-20s", input);
            }

            // COBOL: DISPLAY 'NOME: ' WRK-NOME(1:3).
            // A substring em COBOL (1:3) é 1-based e inclusiva, pegando 3 caracteres.
            // Em Java, isso corresponde a substring(0, 3), que é 0-based e exclusiva no final.
            System.out.println("NOME: " + wrkNome.substring(0, 3));
        }

        // COBOL: STOP RUN.
        // A execução do método termina, e como é o fluxo principal, o programa encerra.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) throws Exception {
        new Progcob02().run();
    }
}