package com.converted.cobol;

/**
 * Convertido do programa COBOL: PROGCOB01
 * 
 * <p><strong>Comentários Originais:</strong></p>
 * <pre>
 * AUTHOR = LUCAS  LRM
 * DATA   = XX/XX/XXXX
 * OBJETIVO: MOSTRAR A STRING HELLO ALURA
 * </pre>
 * 
 * @author auto-converted
 */
public class Progcob01 {

    // ── Ponto de entrada da lógica de negócio ──────────────────────────────
    /**
     * Executa a lógica principal convertida da PROCEDURE DIVISION do COBOL.
     */
    public void run() {
        // COBOL: DISPLAY 'HELLO ALURA'.
        System.out.println("HELLO ALURA");
        
        // COBOL: STOP RUN.
        // A execução termina ao final deste método.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada para a aplicação Java.
     * Cria uma instância da classe e chama o método run().
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob01().run();
    }
}