package com.converted.cobol;

import java.io.IOException;

/**
 * Convertido do programa COBOL: PROGCOB01
 * Autor original: LUCAS LRM
 * Objetivo: MOSTRAR A STRING HELLO ALURA
 * @author auto-converted
 */
public class Progcob01 {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    // Nenhuma estrutura de dados definida na DATA DIVISION.

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // Nenhuma variável de trabalho definida na DATA DIVISION.

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal convertida da PROCEDURE DIVISION.
     */
    public void run() {
        procedureDivision();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    /**
     * Contém a lógica da PROCEDURE DIVISION.
     */
    private void procedureDivision() {
        // COBOL: DISPLAY 'HELLO ALURA'.
        System.out.println("HELLO ALURA");

        // COBOL: STOP RUN.
        // A execução do método termina aqui, equivalente ao STOP RUN.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception se ocorrer um erro inesperado.
     */
    public static void main(String[] args) throws Exception {
        new Progcob01().run();
    }
}