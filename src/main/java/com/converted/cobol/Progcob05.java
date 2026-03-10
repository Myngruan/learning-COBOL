package com.converted.cobol;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Convertido do programa COBOL: PROGCOB05
 * 
 * <pre>
 * *********************************************
 * * AREA DE COMENTARIOS - REMARKS
 * * AUTHOR: LUCAS LRM
 * * DATA: 16/11/2020
 * * OBJETIVO: TESTAR OS OPERADORES ARITMETICOS
 * *********************************************
 * </pre>
 * 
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
    /**
     * Executa a lógica principal do programa, convertida da PROCEDURE DIVISION.
     */
    public void run() {
        try (Scanner consoleReader = new Scanner(System.in)) {
            // COBOL: ACCEPT WRK-NUM1 FROM CONSOLE.
            // O comando ACCEPT não exibe um prompt, apenas aguarda a entrada.
            if (consoleReader.hasNextLine()) {
                try {
                    wrkNum1 = Integer.parseInt(consoleReader.nextLine());
                } catch (NumberFormatException e) {
                    System.err.println("Entrada invalida para o primeiro numero.");
                    return;
                }
            }

            // COBOL: ACCEPT WRK-NUM2 FROM CONSOLE.
            if (consoleReader.hasNextLine()) {
                try {
                    wrkNum2 = Integer.parseInt(consoleReader.nextLine());
                } catch (NumberFormatException e) {
                    System.err.println("Entrada invalida para o segundo numero.");
                    return;
                }
            }

            System.out.println("==============================");
            // COBOL: DISPLAY 'NUMERO 1: ' WRK-NUM1.
            // A cláusula PIC 9(02) implica preenchimento com zeros à esquerda.
            System.out.println("NUMERO 1: " + String.format("%02d", wrkNum1));
            System.out.println("==============================");
            // COBOL: DISPLAY 'NUMERO 2: ' WRK-NUM2.
            System.out.println("NUMERO 2: " + String.format("%02d", wrkNum2));
            System.out.println("==============================");

            // *************** SOMA
            // COBOL: ADD WRK-NUM1 WRK-NUM2 TO WRK-RESUL.
            // Em muitos dialetos, 'ADD A B TO C' é sinônimo de 'ADD A B GIVING C'.
            wrkResul = wrkNum1 + wrkNum2;
            System.out.println("SOMA: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // *************** SUBTRACAO
            // COBOL: SUBTRACT WRK-NUM1 FROM WRK-NUM2 GIVING WRK-RESUL.
            wrkResul = wrkNum2 - wrkNum1;
            // Nota: A PIC 9(04) original não suporta números negativos.
            // O tipo 'int' do Java suporta, e o sinal será exibido se o resultado for negativo.
            System.out.println("SUBTRACAO: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // *************** DIVISAO
            // COBOL: DIVIDE WRK-NUM1 BY WRK-NUM2 GIVING WRK-RESUL REMAINDER WRK-RESTO.
            if (wrkNum2 != 0) {
                wrkResul = wrkNum1 / wrkNum2;
                wrkResto = wrkNum1 % wrkNum2;
            } else {
                // O COBOL geraria um erro de execução (divide-by-zero).
                // Aqui, exibimos uma mensagem e definimos os resultados como zero.
                System.out.println("DIVISAO: ERRO - DIVISAO POR ZERO");
                wrkResul = 0;
                wrkResto = 0;
            }
            System.out.println("DIVISAO: " + String.format("%04d", wrkResul));
            System.out.println("RESTO: " + String.format("%02d", wrkResto));
            System.out.println("==============================");

            // *************** MULTIPLICACAO
            // COBOL: MULTIPLY WRK-NUM1 BY WRK-NUM2 GIVING WRK-RESUL.
            wrkResul = wrkNum1 * wrkNum2;
            System.out.println("MULTIPLICACAO: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // *************** MEDIA
            // COBOL: COMPUTE WRK-RESUL = (WRK-NUM1 + WRK-NUM2) / 2.
            // A divisão em COBOL com operandos inteiros resulta em um inteiro (truncado).
            wrkResul = (wrkNum1 + wrkNum2) / 2;
            System.out.println("MEDIA: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // COBOL: STOP RUN.
            // O método termina, finalizando a execução do programa.
        } catch (InputMismatchException e) {
            System.err.println("Erro de entrada: Por favor, insira apenas numeros inteiros.");
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception para conformidade com as regras de conversão.
     */
    public static void main(String[] args) throws Exception {
        new Progcob05().run();
    }
}