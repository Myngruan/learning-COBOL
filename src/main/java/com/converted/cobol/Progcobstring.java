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
    // As variáveis COBOL 77 são mapeadas para variáveis locais no método run(),
    // pois seu escopo está contido na PROCEDURE DIVISION.
    // 77 FIB1 PIC 999.
    // 77 FIB2 PIC 999.
    // 77 FIB3 PIC 999.
    // 77 I PIC 99.
    // 77 FIBST PIC XXX.
    // 77 RES PIC X(64).

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Lógica principal do programa, convertida da PROCEDURE DIVISION.
     */
    public void run() {
        // Inicialização das variáveis de trabalho
        int i = 0;
        int fib1 = 0;
        int fib2 = 1;
        int fib3;
        
        // RES PIC X(64) é usado para construir uma string.
        // StringBuilder é a implementação Java mais eficiente para concatenação em loop.
        StringBuilder resBuilder = new StringBuilder(64);

        // PERFORM UNTIL I GREATER THAN 15
        while (i <= 15) {
            // ADD FIB1 TO FIB2 GIVING FIB3
            fib3 = fib1 + fib2;
            // MOVE FIB2 TO FIB1
            fib1 = fib2;
            // MOVE FIB3 TO FIB2
            fib2 = fib3;

            // MOVE FIB1 TO FIBST
            // Converte o número para uma string de 3 caracteres com preenchimento de zeros à esquerda.
            String fibst = String.format("%03d", fib1);

            // STRING RES DELIMITED BY SPACE
            //        FIBST DELIMITED BY SIZE
            //        ","   DELIMITED BY SIZE INTO RES
            // Esta operação em COBOL concatena o conteúdo atual de RES (até o primeiro espaço),
            // o conteúdo completo de FIBST e a vírgula, colocando o resultado de volta em RES.
            // Em Java, isso é uma simples operação de append.
            resBuilder.append(fibst);
            resBuilder.append(",");

            // ADD 1 TO I
            i++;
        }

        // DISPLAY RES "..."
        System.out.println(resBuilder.toString() + "...");

        // STOP RUN é o fim do método na conversão para Java.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception se ocorrer um erro inesperado.
     */
    public static void main(String[] args) throws Exception {
        new Progcobstring().run();
    }
}