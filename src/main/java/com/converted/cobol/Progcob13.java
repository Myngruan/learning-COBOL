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
     * Lógica principal, equivalente ao parágrafo 0001-PRINCIPAL.
     */
    public void run() {
        principal();
    }

    /**
     * Parágrafo 0001-PRINCIPAL
     */
    private void principal() {
        inicializar();
        if (wrkNumero > 0) {
            processar();
        }
        finalizar();
        // STOP RUN é implícito ao final do método.
    }

    /**
     * Parágrafo 0100-INICIALIZAR
     * Solicita a entrada do usuário.
     */
    private void inicializar() {
        // Usamos try-with-resources para garantir que o Scanner seja fechado.
        try (Scanner consoleInput = new Scanner(System.in)) {
            // DISPLAY 'DIGITE UM NUMERO PARA REALIZAR A TABUADA: '.
            System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
            
            // ACCEPT WRK-NUMERO.
            wrkNumero = consoleInput.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("\nErro: Entrada inválida. Por favor, digite um número inteiro.");
            // Emula o comportamento de falha do COBOL em caso de entrada não numérica.
            // Aqui, definimos o número como 0 para que o processamento seja pulado.
            wrkNumero = 0;
        }
    }

    /**
     * Parágrafo 0200-PROCESSAR
     * Calcula e exibe a tabuada.
     */
    private void processar() {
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
     * Parágrafo 0300-FINALIZAR
     * Exibe a mensagem de finalização.
     */
    private void finalizar() {
        // DISPLAY '=========================================='
        System.out.println("==========================================");
        // DISPLAY 'FINAL DE PROCESSAMENTO'
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob13().run();
    }
}