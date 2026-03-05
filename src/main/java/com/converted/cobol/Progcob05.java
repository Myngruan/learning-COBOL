package com.converted.cobol;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Convertido do programa COBOL: PROGCOB05
 * @author auto-converted
 */
public class Progcob05 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NUM1  PIC 9(02)  VALUE ZEROS.
    private int wrkNum1 = 0;
    // 77 WRK-NUM2  PIC 9(02)  VALUE ZEROS.
    private int wrkNum2 = 0;
    // 77 WRK-RESUL PIC 9(04)  VALUE ZEROS.
    private int wrkResul = 0;
    // 77 WRK-RESTO PIC 9(02)  VALUE ZEROS.
    private int wrkResto = 0;

    /**
     * Ponto de entrada principal que executa a lógica do programa COBOL.
     */
    public void run() {
        // O try-with-resources garante que o Scanner seja fechado automaticamente.
        try (Scanner console = new Scanner(System.in)) {
            // ACCEPT WRK-NUM1 FROM CONSOLE.
            // Em um contexto moderno, solicitamos a entrada do usuário com uma mensagem.
            System.out.print("Digite o primeiro numero (2 digitos): ");
            wrkNum1 = console.nextInt();

            // ACCEPT WRK-NUM2 FROM CONSOLE.
            System.out.print("Digite o segundo numero (2 digitos): ");
            wrkNum2 = console.nextInt();

            System.out.println("==============================");
            // DISPLAY 'NUMERO 1: ' WRK-NUM1.
            // String.format é usado para simular a exibição com preenchimento de zeros do COBOL.
            System.out.println("NUMERO 1: " + String.format("%02d", wrkNum1));
            System.out.println("==============================");
            // DISPLAY 'NUMERO 2: ' WRK-NUM2.
            System.out.println("NUMERO 2: " + String.format("%02d", wrkNum2));
            System.out.println("==============================");

            // *************** SOMA
            // ADD WRK-NUM1 WRK-NUM2 TO WRK-RESUL.
            // A sintaxe COBOL "ADD A B TO C" é incomum. O padrão seria "ADD A, B GIVING C".
            // Interpretamos como uma simples adição.
            wrkResul = wrkNum1 + wrkNum2;
            System.out.println("SOMA: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // *************** SUBTRACAO
            // SUBTRACT WRK-NUM1 FROM WRK-NUM2 GIVING WRK-RESUL.
            wrkResul = wrkNum2 - wrkNum1;
            // NOTA: WRK-RESUL é PIC 9(04) (sem sinal). Um resultado negativo em Java
            // causaria um erro em COBOL. Esta conversão usa um 'int' com sinal.
            // O resultado é exibido como está para mostrar o sinal negativo, se houver.
            System.out.println("SUBTRACAO: " + wrkResul);
            System.out.println("==============================");

            // *************** DIVISAO E RESTO
            // DIVIDE WRK-NUM1 BY WRK-NUM2 GIVING WRK-RESUL REMAINDER WRK-RESTO.
            if (wrkNum2 != 0) {
                wrkResul = wrkNum1 / wrkNum2;
                wrkResto = wrkNum1 % wrkNum2;
            } else {
                // COBOL geraria um erro em caso de divisão por zero. Exibimos uma mensagem.
                System.out.println("DIVISAO: ERRO - Divisao por zero.");
                wrkResul = 0;
                wrkResto = 0;
            }
            System.out.println("DIVISAO: " + String.format("%04d", wrkResul));
            System.out.println("RESTO: " + String.format("%02d", wrkResto));
            System.out.println("==============================");

            // *************** MULTIPLICACAO
            // MULTIPLY WRK-NUM1 BY WRK-NUM2 GIVING WRK-RESUL.
            wrkResul = wrkNum1 * wrkNum2;
            System.out.println("MULTIPLICACAO: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // *************** MEDIA
            // COMPUTE WRK-RESUL = (WRK-NUM1 + WRK-NUM2) / 2.
            wrkResul = (wrkNum1 + wrkNum2) / 2;
            System.out.println("MEDIA: " + String.format("%04d", wrkResul));
            System.out.println("==============================");

            // STOP RUN é implícito ao final do método.
        } catch (InputMismatchException e) {
            System.err.println("Erro: Entrada invalida. Por favor, digite apenas numeros inteiros.");
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método principal para instanciar e executar a classe.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception para conformidade com o padrão de conversão.
     */
    public static void main(String[] args) throws Exception {
        new Progcob05().run();
    }
}