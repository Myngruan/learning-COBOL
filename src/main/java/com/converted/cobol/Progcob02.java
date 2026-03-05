package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB02
 * <p>
 * OBJETIVO: RECEBER E IMPRIMIR UMA STRING
 * @author auto-converted
 */
public class Progcob02 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NOME PIC X(20)  VALUE SPACES.
    private String wrkNome = "";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        // A PROCEDURE DIVISION é mapeada para este método.
        procedureDivision();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    /**
     * Contém a lógica principal da PROCEDURE DIVISION.
     */
    private void procedureDivision() {
        try (Scanner console = new Scanner(System.in)) {
            // COBOL: ACCEPT WRK-NOME FROM CONSOLE.
            // Lê uma linha da entrada padrão e a formata para o campo PIC X(20).
            wrkNome = formatPicX(console.nextLine(), 20);

            // COBOL: DISPLAY 'NOME: ' WRK-NOME(1:3).
            // A substring em COBOL (1:3) é 1-based e significa "começando no caractere 1, pegar 3 caracteres".
            // Isto corresponde a substring(0, 3) em Java (0-based, fim exclusivo).
            // A formatação garante que a string tem pelo menos 3 caracteres (preenchidos com espaços).
            System.out.println("NOME: " + wrkNome.substring(0, 3));
        }
        // COBOL: STOP RUN.
        // A execução do programa termina quando este método retorna.
    }

    // ── Métodos auxiliares ───────────────────────────────────────────────
    /**
     * Formata uma string para emular o comportamento de um campo COBOL PIC X(n).
     * A string é truncada se for muito longa ou preenchida com espaços à direita
     * se for muito curta.
     *
     * @param value A string de entrada.
     * @param length O comprimento fixo desejado.
     * @return A string formatada.
     */
    private static String formatPicX(String value, int length) {
        if (value == null) {
            value = "";
        }
        if (value.length() > length) {
            return value.substring(0, length);
        }
        return String.format("%-" + length + "s", value);
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob02().run();
    }
}