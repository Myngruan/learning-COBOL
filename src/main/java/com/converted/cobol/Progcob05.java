package com.converted.cobol;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB05
 * OBJETIVO: TESTAR OS OPERADORES ARITMETICOS
 * @author auto-converted
 */
public class Progcob05 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NUM1  PIC 9(02)  VALUE ZEROS.
    private int wrkNum1 = 0;

    // 77 WRK-NUM2  PIC 9(02)  VALUE ZEROS.
    private int wrkNum2 = 0;

    // 77 WRK-RESUL PIC 9(04)  VALUE ZEROS.
    private int wrkResul = 0;

    // 77 WRK-RESTO PIC 9(02)  VALUE ZEROS.
    private int wrkResto = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        try (Scanner consoleInput = new Scanner(System.in)) {
            // ACCEPT WRK-NUM1 FROM CONSOLE.
            System.out.print("Digite o primeiro numero (WRK-NUM1): ");
            wrkNum1 = consoleInput.nextInt();

            // ACCEPT WRK-NUM2 FROM CONSOLE.
            System.out.print("Digite o segundo numero (WRK-NUM2): ");
            wrkNum2 = consoleInput.nextInt();

            System.out.println("==============================");
            System.out.println("NUMERO 1: " + wrkNum1);
            System.out.println("==============================");
            System.out.println("NUMERO 2: " + wrkNum2);
            System.out.println("==============================");

            // *************** SOMA
            // ADD WRK-NUM1 WRK-NUM2 TO WRK-RESUL.
            // In this context, 'TO' is used like 'GIVING' as WRK-RESUL is a result holder.
            wrkResul = wrkNum1 + wrkNum2;
            System.out.println("SOMA: " + wrkResul);
            System.out.println("==============================");

            // *************** SUBTRACAO
            // SUBTRACT WRK-NUM1 FROM WRK-NUM2 GIVING WRK-RESUL.
            wrkResul = wrkNum2 - wrkNum1;
            System.out.println("SUBTRACAO: " + wrkResul);
            System.out.println("==============================");

            // *************** DIVISAO e RESTO
            // DIVIDE WRK-NUM1 BY WRK-NUM2 GIVING WRK-RESUL REMAINDER WRK-RESTO.
            if (wrkNum2 != 0) {
                wrkResul = wrkNum1 / wrkNum2;
                wrkResto = wrkNum1 % wrkNum2;
            } else {
                // Avoid ArithmeticException: / by zero
                System.out.println("DIVISAO: Erro - Divisao por zero.");
                wrkResul = 0;
                wrkResto = wrkNum1; // In many systems, remainder of N/0 is N
            }
            System.out.println("DIVISAO: " + wrkResul);
            System.out.println("RESTO: " + wrkResto);
            System.out.println("==============================");

            // *************** MULTIPLICACAO
            // MULTIPLY WRK-NUM1 BY WRK-NUM2 GIVING WRK-RESUL.
            wrkResul = wrkNum1 * wrkNum2;
            System.out.println("MULTIPLICACAO: " + wrkResul);
            System.out.println("==============================");

            // *************** MEDIA
            // COMPUTE WRK-RESUL = (WRK-NUM1 + WRK-NUM2) / 2.
            wrkResul = (wrkNum1 + wrkNum2) / 2;
            System.out.println("MEDIA: " + wrkResul);
            System.out.println("==============================");

        } catch (InputMismatchException e) {
            System.err.println("Erro de entrada: Por favor, digite apenas numeros inteiros.");
        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
        // STOP RUN is implicit when the run() method finishes.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob05().run();
    }
}