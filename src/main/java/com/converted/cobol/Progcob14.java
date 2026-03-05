package com.converted.cobol;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB14
 * OBJETIVO: RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10
 * @author auto-converted
 */
public class Progcob14 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NUMERO	PIC 9(02)	VALUE ZEROS.
    private int wrkNumero = 0;
    
    // 77 WRK-CONTADOR	PIC 9(02)	VALUE 1.
    private int wrkContador = 1;
    
    // 77 WRK-RESUL	PIC 9(02)	VALUE ZEROS.
    private int wrkResul = 0;

    // Helper para entrada de dados do console
    private Scanner scanner;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal do programa, correspondendo à PROCEDURE DIVISION.
     */
    public void run() {
        scanner = new Scanner(System.in);
        try {
            // Corresponde a 0001-PRINCIPAL
            principal();
        } finally {
            // Garante que o recurso do scanner seja fechado
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    /**
     * Lógica principal que orquestra a execução dos parágrafos.
     */
    private void principal() {
        inicializar();
        
        if (wrkNumero > 0) {
            processar();
        }
        
        finalizar();
        
        // STOP RUN é implícito ao final deste método.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo 0100-INICIALIZAR.
     * Solicita e aceita um número do usuário.
     */
    private void inicializar() {
        // DISPLAY 'DIGITE UM NUMERO PARA REALIZAR A TABUADA: '.
        System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
        
        // ACCEPT WRK-NUMERO.
        try {
            wrkNumero = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("\nErro: Entrada inválida. Apenas números inteiros são permitidos.");
            // Define o número como 0 para que o processamento seja ignorado,
            // simulando uma falha de entrada.
            wrkNumero = 0;
            scanner.nextLine(); // Limpa o buffer de entrada inválida.
        }
    }

    /**
     * Corresponde ao parágrafo 0200-PROCESSAR.
     * Calcula e exibe a tabuada do número fornecido.
     */
    private void processar() {
        // PERFORM VARYING WRK-CONTADOR FROM 1 BY 1 UNTIL WRK-CONTADOR > 10
        for (wrkContador = 1; wrkContador <= 10; wrkContador++) {
            // COMPUTE WRK-RESUL = WRK-NUMERO * WRK-CONTADOR
            wrkResul = wrkNumero * wrkContador;
            
            // O DISPLAY original em COBOL ("DISPLAY WRK-NUMERO ' x ' WRK-CONTADOR")
            // omitia o resultado. A conversão a seguir cumpre o objetivo do programa
            // ("GERAR A TABUADA") exibindo o resultado calculado.
            System.out.println(wrkNumero + " x " + wrkContador + " = " + wrkResul);
        }
    }

    /**
     * Corresponde ao parágrafo 0300-FINALIZAR.
     * Exibe a mensagem de término do processamento.
     */
    private void finalizar() {
        // DISPLAY '=========================================='
        System.out.println("==========================================");
        // DISPLAY 'FINAL DE PROCESSAMENTO'
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método de inicialização padrão para execução da classe.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob14().run();
    }
}