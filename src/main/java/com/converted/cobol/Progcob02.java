package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB02
 * AUTHOR = LUCAS LRM
 * OBJETIVO: RECEBER E IMPRIMIR UMA STRING
 * @author auto-converted
 */
public class Progcob02 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-NOME PIC X(20)  VALUE SPACES.
    private String wrkNome = "";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // O try-with-resources garante que o Scanner seja fechado ao final.
        try (Scanner scanner = new Scanner(System.in)) {
            // COBOL: ACCEPT WRK-NOME FROM CONSOLE.
            // Lê a próxima linha de entrada do console.
            if (scanner.hasNextLine()) {
                wrkNome = scanner.nextLine();
            }

            // COBOL: DISPLAY 'NOME: ' WRK-NOME(1:3).
            // A substring em COBOL (1:3) pega os 3 primeiros caracteres (1-based, inclusivo).
            // Em Java, substring(0, 3) faz o equivalente (0-based, exclusivo no final).
            // Usamos Math.min para evitar IndexOutOfBoundsException se a entrada for menor que 3 caracteres.
            String substringParaExibir = "";
            if (wrkNome != null && !wrkNome.isEmpty()) {
                int endIndex = Math.min(wrkNome.length(), 3);
                substringParaExibir = wrkNome.substring(0, endIndex);
            }
            System.out.println("NOME: " + substringParaExibir);
        }
        
        // COBOL: STOP RUN.
        // O método run() termina, o que encerra a execução do programa.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob02().run();
    }
}