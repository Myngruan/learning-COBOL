package com.converted.cobol;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: PROGCOBSTRING
 * @author auto-converted
 */
public class Progcobstring {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * COBOL: 77 FIB1 PIC 999.
     */
    private int fib1;

    /**
     * COBOL: 77 FIB2 PIC 999.
     */
    private int fib2;

    /**
     * COBOL: 77 FIB3 PIC 999.
     */
    private int fib3;

    /**
     * COBOL: 77 I PIC 99.
     */
    private int i;

    /**
     * COBOL: 77 FIBST PIC XXX.
     */
    private String fibst;

    /**
     * COBOL: 77 RES PIC X(64).
     */
    private String res;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal, executa a lógica da PROCEDURE DIVISION.
     */
    public void run() {
        // COBOL: MOVE 0 TO I
        i = 0;
        // COBOL: MOVE 0 TO FIB1
        fib1 = 0;
        // COBOL: MOVE 1 TO FIB2
        fib2 = 1;
        // COBOL: MOVE SPACES TO RES
        // Em Java, a construção da string é feita dinamicamente.
        // Usamos um StringBuilder para eficiência, que é o análogo moderno
        // da operação de concatenação em loop do verbo STRING.
        StringBuilder resBuilder = new StringBuilder(64);

        // COBOL: PERFORM UNTIL I GREATER THAN 15
        while (i <= 15) {
            // COBOL: ADD FIB1 TO FIB2 GIVING FIB3
            fib3 = fib1 + fib2;
            // COBOL: MOVE FIB2 TO FIB1
            fib1 = fib2;
            // COBOL: MOVE FIB3 TO FIB2
            fib2 = fib3;
            
            // COBOL: MOVE FIB1 TO FIBST
            // A conversão de PIC 999 para PIC XXX em COBOL formata o número
            // com espaços à esquerda para preencher o tamanho do campo.
            fibst = String.format("%3d", fib1);

            // COBOL: STRING RES DELIMITED BY SPACE
            //               FIBST DELIMITED BY SIZE
            //               ","   DELIMITED BY SIZE INTO RES
            // Esta construção em COBOL é um padrão para anexar dados a uma string.
            // O StringBuilder em Java realiza a mesma tarefa de forma eficiente.
            resBuilder.append(fibst);
            resBuilder.append(",");

            // COBOL: ADD 1 TO I
            i++;
        } // END-PERFORM

        // Atribui o resultado final do StringBuilder ao campo 'res'.
        res = resBuilder.toString();

        // COBOL: DISPLAY RES "..."
        System.out.println(res + "...");

        // COBOL: STOP RUN.
        // O método run() termina, finalizando a execução.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método main para execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception Em caso de erros inesperados.
     */
    public static void main(String[] args) throws Exception {
        new Progcobstring().run();
    }
}