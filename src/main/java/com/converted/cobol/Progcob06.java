package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB06
 * <p>
 * OBJETIVO: Demonstrar o uso de campos numéricos com sinal e formatação de saída.
 * @author auto-converted
 */
public class Progcob06 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-NUM1  	PIC 9(02)  VALUE ZEROS.
    private int wrkNum1 = 0;

    // 77 WRK-NUM2  	PIC 9(02)  VALUE ZEROS.
    private int wrkNum2 = 0;

    // 77 WRK-RESUL 	PIC S9(03) VALUE ZEROS.
    private int wrkResul = 0;

    // 77 WRK-RESUL-ED  PIC -ZZ9   VALUE ZEROS.
    // Este campo é para exibição formatada. Será representado como uma String.
    // O valor inicial ZEROS em um PIC -ZZ9 resulta em "   0".
    private String wrkResulEd = "   0";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        // O comando 'ACCEPT FROM CONSOLE' do COBOL lê da entrada padrão sem exibir um prompt.
        // Usaremos um Scanner para replicar esse comportamento.
        try (Scanner scanner = new Scanner(System.in)) {
            // ACCEPT WRK-NUM1 FROM CONSOLE.
            if (scanner.hasNextInt()) {
                wrkNum1 = scanner.nextInt();
            }

            // ACCEPT WRK-NUM2 FROM CONSOLE.
            if (scanner.hasNextInt()) {
                wrkNum2 = scanner.nextInt();
            }
        }

        // DISPLAY '=============================='
        System.out.println("==============================");
        // DISPLAY 'NUMERO 1: ' WRK-NUM1.
        // A exibição de um número COBOL PIC 9(02) preenche com zeros à esquerda.
        System.out.println("NUMERO 1: " + String.format("%02d", wrkNum1));
        // DISPLAY '=============================='
        System.out.println("==============================");
        // DISPLAY 'NUMERO 2: ' WRK-NUM2.
        System.out.println("NUMERO 2: " + String.format("%02d", wrkNum2));
        // DISPLAY '=============================='
        System.out.println("==============================");

        // SUBTRACT WRK-NUM2 FROM WRK-NUM1 GIVING WRK-RESUL.
        wrkResul = wrkNum1 - wrkNum2;

        // MOVE WRK-RESUL TO WRK-RESUL-ED.
        // A máscara COBOL 'PIC -ZZ9' formata um número de 3 dígitos com sinal flutuante
        // e supressão de zeros, resultando em um campo de 4 caracteres.
        // Exemplos: 5 -> "   5", -5 -> "  -5", 123 -> " 123", -123 -> "-123"
        // A função String.format("% 4d", ...) em Java replica este comportamento.
        wrkResulEd = String.format("% 4d", wrkResul);

        // DISPLAY 'SUBTRACAO: ' WRK-RESUL.
        // A exibição de um campo numérico S9(03) mostra o sinal apenas se for negativo.
        System.out.println("SUBTRACAO: " + wrkResul);
        
        // DISPLAY 'SUBTRACAO: ' WRK-RESUL-ED.
        System.out.println("SUBTRACAO: " + wrkResulEd);
        
        // DISPLAY '=============================='
        System.out.println("==============================");

        // STOP RUN.
        // O método run() termina, finalizando a execução do programa.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob06().run();
    }
}