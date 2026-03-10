package com.converted.cobol;

import java.io.IOException;

/**
 * Convertido do programa COBOL: YOUR-PROGRAM-NAME
 * @author auto-converted
 */
public class YourProgramName {

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal do programa.
     */
    public void run() {
        mainProcedure();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    /**
     * Corresponde ao parágrafo MAIN-PROCEDURE do COBOL.
     */
    private void mainProcedure() {
        // COBOL: DISPLAY "Hello Cobol"
        System.out.println("Hello Cobol");

        // COBOL: STOP RUN
        // A execução do programa termina naturalmente ao final deste método.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada padrão para a aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new YourProgramName().run();
    }
}