package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: PROGCOBSTRING
 * @author auto-converted
 */
public class Progcobstring {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 FIB1 PIC 999.
    private int fib1;
    // 77 FIB2 PIC 999.
    private int fib2;
    // 77 FIB3 PIC 999.
    private int fib3;
    // 77 I PIC 99.
    private int i;
    // 77 FIBST PIC XXX.
    private String fibst;
    // 77 RES PIC X(64).
    private String res;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        // PROCEDURE DIVISION.
        
        // MOVE 0 TO I
        i = 0;
        // MOVE 0 TO FIB1
        fib1 = 0;
        // MOVE 1 TO FIB2
        fib2 = 1;
        // MOVE SPACES TO RES
        // Using StringBuilder for efficient concatenation in a loop, which mirrors
        // the behavior of the COBOL STRING verb.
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
            // COBOL's numeric to alphanumeric MOVE is right-justified and zero-padded.
            // PIC 999 -> PIC XXX becomes a 3-digit string with leading zeros.
            fibst = String.format("%03d", fib1);

            // STRING RES DELIMITED BY SPACE
            //        FIBST DELIMITED BY SIZE
            //        ","   DELIMITED BY SIZE INTO RES
            // This operation concatenates the old content of RES (since it has no spaces),
            // the content of FIBST, and a comma, storing it back into RES.
            resBuilder.append(fibst);
            resBuilder.append(",");

            // ADD 1 TO I
            i++;
        }
        // END-PERFORM.

        // Assign the final built string to the 'res' variable.
        res = resBuilder.toString();

        // DISPLAY RES "..."
        System.out.println(res + "...");

        // STOP RUN.
        // The method ends, which is equivalent to STOP RUN.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcobstring().run();
    }
}