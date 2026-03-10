package com.converted.cobol;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB10
 * @author auto-converted
 * 
 * <p><strong>Objetivo do programa original:</strong></p>
 * <p>Receber um nome de usuário e um nível de acesso (1 para Administrador, 2 para Usuário) e exibir uma mensagem correspondente.</p>
 * 
 * <p><strong>Observações da conversão:</strong></p>
 * <ul>
 *   <li>A cláusula <code>DECIMAL-POINT IS COMMA</code> não é diretamente aplicável, pois a entrada numérica é tratada como um inteiro.</li>
 *   <li>As variáveis de nível 88 (ADM, USER) foram convertidas em comparações diretas de valores inteiros.</li>
 *   <li>A entrada do console é lida usando a classe <code>java.util.Scanner</code>.</li>
 *   <li>Foi adicionado tratamento de exceção para o caso de o usuário digitar um valor não numérico para o nível.</li>
 * </ul>
 */
public class Progcob10 {

    // ── Campos de trabalho (WORKING-STORAGE SECTION) ──────────────────────
    
    // 77 WRK-USUARIO      PIC X(20)   VALUE SPACES.
    private String wrkUsuario = "";

    // 77 WRK-NIVEL        PIC 9(02)   VALUE ZEROS.
    //    88 ADM      VALUE 01.
    //    88 USER     VALUE 02.
    private int wrkNivel = 0;

    // Constantes para os níveis de acesso, representando as variáveis de nível 88
    private static final int NIVEL_ADM = 1;
    private static final int NIVEL_USER = 2;

    /**
     * Ponto de entrada principal para a execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob10().run();
    }

    /**
     * Executa a lógica principal do programa, correspondente à PROCEDURE DIVISION.
     */
    public void run() {
        // Usamos try-with-resources para garantir que o Scanner seja fechado.
        try (Scanner scanner = new Scanner(System.in)) {
            
            // DISPLAY 'USUARIO: '
            System.out.print("USUARIO: ");
            // ACCEPT WRK-USUARIO.
            wrkUsuario = scanner.nextLine();

            // DISPLAY 'NIVEL: '
            System.out.print("NIVEL: ");
            // ACCEPT WRK-NIVEL.
            try {
                wrkNivel = scanner.nextInt();
            } catch (InputMismatchException e) {
                // Se a entrada não for um número válido, o COBOL pode zerar o campo.
                // Adotamos o mesmo comportamento, o que levará à mensagem de não autorizado.
                wrkNivel = 0; 
            }
            
            // IF ADM
            if (wrkNivel == NIVEL_ADM) {
                // DISPLAY 'NIVEL - ADMINISTRADOR'
                System.out.println("NIVEL - ADMINISTRADOR");
            } else {
                // IF USER
                if (wrkNivel == NIVEL_USER) {
                    // DISPLAY 'NIVEL - USUARIO'
                    System.out.println("NIVEL - USUARIO");
                } else {
                    // DISPLAY 'USUARIO NAO AUTORIZADO'
                    System.out.println("USUARIO NAO AUTORIZADO");
                }
                // END-IF
            }
            // END-IF.
        }
        
        // STOP RUN.
        // O método run() termina, finalizando a execução da lógica.
    }
}