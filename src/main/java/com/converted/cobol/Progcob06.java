package com.converted.cobol;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB06
 * <p>
 * AUTHOR: LUCAS LRM
 * DATA: 18/11/2020
 * OBJETIVO: USO DO SINAL - e +
 *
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
    private String wrkResulEd = "   0";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        // A lógica da PROCEDURE DIVISION é executada aqui.
        try (Scanner consoleScanner = new Scanner(System.in)) {
            // O programa aguardará a entrada de dois números inteiros no console.
            // Digite o primeiro número e pressione Enter.
            // Digite o segundo número e pressione Enter.

            // ACCEPT WRK-NUM1 FROM CONSOLE.
            if (consoleScanner.hasNextInt()) {
                wrkNum1 = consoleScanner.nextInt();
            }

            // ACCEPT WRK-NUM2 FROM CONSOLE.
            if (consoleScanner.hasNextInt()) {
                wrkNum2 = consoleScanner.nextInt();
            }

            // DISPLAY '=============================='
            System.out.println("==============================");

            // DISPLAY 'NUMERO 1: ' WRK-NUM1.
            // PIC 9(02) é exibido com zero à esquerda.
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
            // PIC -ZZ9 é um campo de 4 caracteres com sinal flutuante.
            // String.format("%4d", numero) fornece um equivalente muito próximo.
            wrkResulEd = String.format("%4d", wrkResul);

            // DISPLAY 'SUBTRACAO: ' WRK-RESUL.
            // PIC S9(03) é um campo numérico com sinal. Uma exibição padrão
            // mostraria o sinal e os zeros à esquerda. Ex: +005 ou -005.
            System.out.println("SUBTRACAO: " + String.format("%+04d", wrkResul));

            // DISPLAY 'SUBTRACAO: ' WRK-RESUL-ED.
            System.out.println("SUBTRACAO: " + wrkResulEd);

            // DISPLAY '=============================='
            System.out.println("==============================");
        }
        // STOP RUN.
        // O método run() termina, o que é equivalente a STOP RUN.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception se ocorrer um erro durante a execução.
     */
    public static void main(String[] args) throws Exception {
        new Progcob06().run();
    }
}