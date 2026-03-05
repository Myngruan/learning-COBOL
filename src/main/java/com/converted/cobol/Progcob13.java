package com.converted.cobol;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB13
 * OBJETIVO: RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10
 * @author auto-converted
 */
public class Progcob13 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-NUMERO	PIC 9(02)	VALUE ZEROS.
    private int wrkNumero = 0;
    
    // 77 WRK-CONTADOR	PIC 9(02)	VALUE 1.
    private int wrkContador = 1;
    
    // 77 WRK-RESUL	PIC 9(02)	VALUE ZEROS.
    private int wrkResul = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Corresponde ao parágrafo 0001-PRINCIPAL do COBOL.
     */
    public void run() {
        // O Scanner é usado para emular o verbo ACCEPT do COBOL.
        // O try-with-resources garante que o scanner seja fechado corretamente.
        try (Scanner scanner = new Scanner(System.in)) {
            perform0100Inicializar(scanner);
            
            // IF WRK-NUMERO > 0
            if (wrkNumero > 0) {
                perform0200Processar();
            }
            
            perform0300Finalizar();
        }
        // STOP RUN é implícito ao final deste método.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo 0100-INICIALIZAR.
     * @param scanner Instância do Scanner para ler a entrada do console.
     */
    private void perform0100Inicializar(Scanner scanner) {
        // DISPLAY 'DIGITE UM NUMERO PARA REALIZAR A TABUADA: '.
        System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
        
        try {
            // ACCEPT WRK-NUMERO.
            wrkNumero = scanner.nextInt();
        } catch (InputMismatchException e) {
            // O COBOL original não trata erros de entrada, mas em Java é uma boa prática.
            // Se a entrada for inválida, wrkNumero permanecerá 0, e o processamento será pulado.
            System.err.println("\nERRO: Entrada inválida. Um número inteiro era esperado.");
        }
    }

    /**
     * Corresponde ao parágrafo 0200-PROCESSAR.
     */
    private void perform0200Processar() {
        // PERFORM 10 TIMES
        for (int i = 0; i < 10; i++) {
            // COMPUTE WRK-RESUL = WRK-NUMERO * WRK-CONTADOR
            wrkResul = wrkNumero * wrkContador;
            
            // DISPLAY WRK-NUMERO ' x ' WRK-CONTADOR ' = ' WRK-RESUL
            System.out.println(wrkNumero + " x " + wrkContador + " = " + wrkResul);
            
            // ADD 1 TO WRK-CONTADOR
            wrkContador++;
        }
    }

    /**
     * Corresponde ao parágrafo 0300-FINALIZAR.
     */
    private void perform0300Finalizar() {
        // DISPLAY '=========================================='
        System.out.println("==========================================");
        
        // DISPLAY 'FINAL DE PROCESSAMENTO'
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    public static void main(String[] args) {
        new Progcob13().run();
    }
}