package com.converted.cobol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Convertido do programa COBOL: PROGCOB10
 * <p>
 * OBJETIVO: RECEBER USUARIO E NIVEL
 * UTILIZAR: VARIAVEL NIVEL 88 - LOGICA
 *
 * @author auto-converted
 */
public class Progcob10 {

    // ── Campos de trabalho (WORKING-STORAGE SECTION) ──────────────────────
    
    // 77 WRK-USUARIO      PIC X(20)   VALUE SPACES.
    private String wrkUsuario = "";

    // 77 WRK-NIVEL        PIC 9(02)   VALUE ZEROS.
    private int wrkNivel = 0;

    //    88 ADM      VALUE 01.
    //    Representado pela constante ADM_LEVEL e uma verificação explícita.
    private static final int ADM_LEVEL = 1;

    //    88 USER     VALUE 02.
    //    Representado pela constante USER_LEVEL e uma verificação explícita.
    private static final int USER_LEVEL = 2;


    // ── Ponto de entrada (PROCEDURE DIVISION) ─────────────────────────────
    /**
     * Executa a lógica principal do programa.
     */
    public void run() {
        // O verbo ACCEPT do COBOL lê da entrada padrão.
        // Usamos um BufferedReader no System.in para replicar esse comportamento.
        try (BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in))) {
            
            // DISPLAY 'USUARIO: '
            System.out.print("USUARIO: ");
            // ACCEPT WRK-USUARIO.
            wrkUsuario = consoleReader.readLine();

            // DISPLAY 'NIVEL: '
            System.out.print("NIVEL: ");
            // ACCEPT WRK-NIVEL.
            String nivelInput = consoleReader.readLine();
            try {
                // Tenta converter a string de entrada para um inteiro.
                // O COBOL geraria um erro em tempo de execução com dados inválidos.
                // Aqui, tratamos a exceção de forma controlada.
                if (nivelInput != null && !nivelInput.trim().isEmpty()) {
                    wrkNivel = Integer.parseInt(nivelInput.trim());
                }
            } catch (NumberFormatException e) {
                // Se a entrada não for um número válido, wrkNivel mantém seu valor inicial (0),
                // o que resultará em "USUARIO NAO AUTORIZADO".
                // Este é um comportamento padrão seguro.
            }

            // IF ADM
            if (wrkNivel == ADM_LEVEL) {
                // DISPLAY 'NIVEL - ADMINISTRADOR'
                System.out.println("NIVEL - ADMINISTRADOR");
            // ELSE IF USER
            } else if (wrkNivel == USER_LEVEL) {
                // DISPLAY 'NIVEL - USUARIO'
                System.out.println("NIVEL - USUARIO");
            // ELSE
            } else {
                // DISPLAY 'USUARIO NAO AUTORIZADO'
                System.out.println("USUARIO NAO AUTORIZADO");
            }

        } catch (IOException e) {
            System.err.println("Erro de I/O ao ler do console: " + e.getMessage());
            // Em caso de erro de I/O, encerra com status de erro.
            System.exit(1);
        }
        // STOP RUN.
        // O método run() termina, finalizando a lógica do programa.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception Lançada em caso de erros inesperados.
     */
    public static void main(String[] args) throws Exception {
        new Progcob10().run();
    }
}