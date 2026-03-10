package com.converted.cobol;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB13
 * 
 * <p><strong>Objetivo do programa original:</strong> RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10 UTILIZAR O PERFORM.</p>
 * 
 * @author auto-converted
 */
public class Progcob13 {

    // ── Campos de trabalho (WORKING-STORAGE SECTION) ──────────────────────
    
    /**
     * COBOL: 77 WRK-NUMERO PIC 9(02) VALUE ZEROS.
     */
    private int wrkNumero = 0;

    /**
     * COBOL: 77 WRK-CONTADOR PIC 9(02) VALUE 1.
     */
    private int wrkContador = 1;

    /**
     * COBOL: 77 WRK-RESUL PIC 9(02) VALUE ZEROS.
     */
    private int wrkResul = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     * COBOL: 0001-PRINCIPAL.
     */
    public void run() {
        inicializar();
        if (wrkNumero > 0) {
            processar();
        }
        finalizar();
        // COBOL: STOP RUN.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Parágrafo 0100-INICIALIZAR.
     * Solicita e aceita a entrada do usuário.
     */
    private void inicializar() {
        // COBOL: DISPLAY 'DIGITE UM NUMERO PARA REALIZAR A TABUADA: '.
        System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
        
        // COBOL: ACCEPT WRK-NUMERO.
        try (Scanner scanner = new Scanner(System.in)) {
            wrkNumero = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.err.println("\nErro: Entrada inválida. Um número inteiro era esperado.");
            // Define o número como 0 para pular o processamento, conforme a lógica do IF.
            wrkNumero = 0;
        }
    }

    /**
     * Parágrafo 0200-PROCESSAR.
     * Calcula e exibe a tabuada de 1 a 10 para o número fornecido.
     */
    private void processar() {
        // COBOL: PERFORM 10 TIMES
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
     * Parágrafo 0300-FINALIZAR.
     * Exibe a mensagem de fim de processamento.
     */
    private void finalizar() {
        // COBOL: DISPLAY '=========================================='
        System.out.println("==========================================");
        // COBOL: DISPLAY 'FINAL DE PROCESSAMENTO'.
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método main para iniciar a execução da classe.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob13().run();
    }
}