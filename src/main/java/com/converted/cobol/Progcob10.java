package com.converted.cobol;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Convertido do programa COBOL: PROGCOB10
 * <p>
 * OBJETIVO: RECEBER USUARIO E NIVEL
 * UTILIZAR: VARIAVEL NIVEL 88 - LOGICA
 *
 * @author auto-converted
 */
public class Progcob10 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // COBOL: 77 WRK-USUARIO      PIC X(20)   VALUE SPACES.
    private String wrkUsuario = "";

    // COBOL: 77 WRK-NIVEL        PIC 9(02)   VALUE ZEROS.
    private int wrkNivel = 0;

    // Mapeamento dos níveis 88 para constantes, para maior clareza
    // COBOL: 88 ADM      VALUE 01.
    private static final int LEVEL_ADM = 1;
    // COBOL: 88 USER     VALUE 02.
    private static final int LEVEL_USER = 2;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // O Scanner é usado para ler a entrada do console, similar ao ACCEPT.
        // O try-with-resources garante que o Scanner seja fechado ao final.
        try (Scanner consoleInput = new Scanner(System.in)) {
            
            // COBOL: DISPLAY 'USUARIO: '
            System.out.print("USUARIO: ");
            // COBOL: ACCEPT WRK-USUARIO.
            wrkUsuario = consoleInput.nextLine();

            // COBOL: DISPLAY 'NIVEL: '
            System.out.print("NIVEL: ");
            
            // COBOL: ACCEPT WRK-NIVEL.
            // Adiciona tratamento de erro para entrada não numérica, um cenário
            // comum em Java que não é explícito no COBOL original.
            try {
                wrkNivel = consoleInput.nextInt();
            } catch (InputMismatchException e) {
                // Em COBOL, o comportamento para entrada inválida pode variar.
                // Aqui, definimos como 0 (não autorizado) por padrão.
                wrkNivel = 0; 
            }

            // A lógica IF/ELSE é mapeada diretamente.
            // A condição 'ADM' (WRK-NIVEL = 1) é verificada.
            if (wrkNivel == LEVEL_ADM) {
                // COBOL: DISPLAY 'NIVEL - ADMINISTRADOR'
                System.out.println("NIVEL - ADMINISTRADOR");
            } else {
                // A condição 'USER' (WRK-NIVEL = 2) é verificada.
                if (wrkNivel == LEVEL_USER) {
                    // COBOL: DISPLAY 'NIVEL - USUARIO'
                    System.out.println("NIVEL - USUARIO");
                } else {
                    // COBOL: DISPLAY 'USUARIO NAO AUTORIZADO'
                    System.out.println("USUARIO NAO AUTORIZADO");
                }
            }
        }
        // COBOL: STOP RUN.
        // O método 'run' termina, e o programa encerra, equivalente ao STOP RUN.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada padrão para a aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob10().run();
    }
}