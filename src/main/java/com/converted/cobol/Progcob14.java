package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB14
 * @author auto-converted
 * 
 * OBJETIVO: RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10
 * UTILIZAR O PERFORM - VARYING
 */
public class Progcob14 {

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
        // O Scanner é usado para emular o comando ACCEPT do COBOL.
        // Usamos try-with-resources para garantir que o Scanner seja fechado.
        try (Scanner scanner = new Scanner(System.in)) {
            inicializar(scanner);
            if (wrkNumero > 0) {
                processar();
            }
            finalizar();
        }
        // STOP RUN é implícito ao final deste método.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo 0100-INICIALIZAR.
     * @param scanner Objeto para ler a entrada do usuário.
     */
    private void inicializar(Scanner scanner) {
        // DISPLAY 'DIGITE UM NUMERO PARA REALIZAR A TABUADA: '.
        System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
        
        // ACCEPT WRK-NUMERO.
        // Adicionamos uma verificação para garantir que a entrada é um número.
        if (scanner.hasNextInt()) {
            wrkNumero = scanner.nextInt();
        } else {
            // Em COBOL, uma entrada não numérica causaria um erro de execução.
            // Em Java, tratamos isso de forma mais robusta.
            System.err.println("\nEntrada inválida. O programa será encerrado.");
            wrkNumero = 0; // Garante que o processamento não ocorra.
        }
    }

    /**
     * Corresponde ao parágrafo 0200-PROCESSAR.
     */
    private void processar() {
        // PERFORM VARYING WRK-CONTADOR FROM 1 BY 1 UNTIL WRK-CONTADOR > 10
        // A condição UNTIL WRK-CONTADOR > 10 é equivalente a um loop que
        // continua enquanto WRK-CONTADOR <= 10.
        for (wrkContador = 1; wrkContador <= 10; wrkContador++) {
            // COMPUTE WRK-RESUL = WRK-NUMERO * WRK-CONTADOR
            wrkResul = wrkNumero * wrkContador;
            
            // DISPLAY WRK-NUMERO ' x ' WRK-CONTADOR
            // Nota: O código COBOL original não exibia o resultado (WRK-RESUL).
            // Para cumprir o objetivo do programa ("GERAR A TABUADA"),
            // a conversão inclui o resultado na saída.
            System.out.println(wrkNumero + " x " + wrkContador + " = " + wrkResul);
        }
    }

    /**
     * Corresponde ao parágrafo 0300-FINALIZAR.
     */
    private void finalizar() {
        // DISPLAY '=========================================='
        System.out.println("==========================================");
        
        // DISPLAY 'FINAL DE PROCESSAMENTO'.
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob14().run();
    }
}