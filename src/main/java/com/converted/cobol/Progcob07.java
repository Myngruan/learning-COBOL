package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB07
 * <p>
 * <b>AUTHOR:</b> LUCAS LRM<br>
 * <b>DATA:</b> 18/11/2020<br>
 * <b>OBJETIVO:</b> RECEBER 02 NOTAS, MEDIA E IMPRIMIR<br>
 * UTILIZAR OS COMANDOS IF/ELSE/ENDIF
 *
 * @author auto-converted
 */
public class Progcob07 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NOTA1 PIC 9(02) VALUE ZEROS.
    private int wrkNota1 = 0;

    // 77 WRK-NOTA2 PIC 9(02) VALUE ZEROS.
    private int wrkNota2 = 0;

    // 77 WRK-MEDIA PIC 9(02) VALUE ZEROS.
    private int wrkMedia = 0;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Ponto de entrada principal da lógica de negócio.
     */
    public void run() {
        // O programa COBOL original não possui parágrafos distintos,
        // então toda a lógica da PROCEDURE DIVISION é executada sequencialmente.
        // O verbo ACCEPT implica entrada interativa, que é mapeada para um Scanner lendo de System.in.
        try (Scanner consoleInput = new Scanner(System.in)) {
            procedureDivision(consoleInput);
        }
    }

    // ── Lógica Principal (PROCEDURE DIVISION) ─────────────────────────────
    /**
     * Contém a lógica de negócio principal convertida da PROCEDURE DIVISION.
     * @param consoleInput Scanner para ler a entrada do usuário.
     */
    private void procedureDivision(Scanner consoleInput) {
        // ACCEPT WRK-NOTA1.
        // Em Java, é uma boa prática adicionar um prompt para a entrada do usuário.
        System.out.print("Digite a primeira nota: ");
        if (consoleInput.hasNextInt()) {
            wrkNota1 = consoleInput.nextInt();
        }

        // ACCEPT WRK-NOTA2.
        System.out.print("Digite a segunda nota: ");
        if (consoleInput.hasNextInt()) {
            wrkNota2 = consoleInput.nextInt();
        }

        // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
        // A divisão de inteiros em Java trunca o resultado, o que é
        // consistente com o comportamento do COBOL para um campo PIC 9(02).
        wrkMedia = (wrkNota1 + wrkNota2) / 2;

        // DISPLAY 'NOTA 1: ' WRK-NOTA1
        System.out.println("NOTA 1: " + wrkNota1);

        // DISPLAY 'NOTA 2: ' WRK-NOTA2
        System.out.println("NOTA 2: " + wrkNota2);

        // DISPLAY 'MEDIA: ' WRK-MEDIA.
        System.out.println("MEDIA: " + wrkMedia);

        // IF WRK-MEDIA >= 7
        if (wrkMedia >= 7) {
            // DISPLAY 'SITUACAO: APROVADO'
            System.out.println("SITUACAO: APROVADO");
        } else {
            // IF WRK-MEDIA >= 2
            if (wrkMedia >= 2) {
                // DISPLAY 'SITUACAO: RECUPERACAO'
                System.out.println("SITUACAO: RECUPERACAO");
            } else {
                // DISPLAY 'SITUACAO: REPROVADO'
                System.out.println("SITUACAO: REPROVADO");
            }
        }
        // END-IF.

        // DISPLAY 'MEDIA: ' WRK-MEDIA.
        System.out.println("MEDIA: " + wrkMedia);

        // STOP RUN.
        // O método termina aqui, finalizando a execução da lógica principal.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método main para execução da classe.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception Em caso de erros inesperados.
     */
    public static void main(String[] args) throws Exception {
        new Progcob07().run();
    }
}