package com.converted.cobol;

/**
 * Convertido do programa COBOL: PROGCOB01
 * <p>
 * AREA DE COMENTARIOS - REMARKS
 * AUTHOR = LUCAS  LRM
 * DATA   = XX/XX/XXXX
 * OBJETIVO: MOSTRAR A STRING HELLO ALURA
 *
 * @author auto-converted
 */
public class Progcob01 {

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // COBOL: DISPLAY 'HELLO ALURA'.
        System.out.println("HELLO ALURA");

        // COBOL: STOP RUN.
        // A execução do programa termina naturalmente ao final deste método.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob01().run();
    }
}