package com.converted.cobol;

import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB07
 * <p>
 * OBJETIVO: RECEBER 02 NOTAS, MEDIA E IMPRIMIR
 * UTILIZAR OS COMANDOS IF/ELSE/ENDIF
 *
 * @author auto-converted from LUCAS LRM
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
     * Lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // O comando ACCEPT em COBOL lê da entrada padrão (SYSIN).
        // Usaremos um Scanner para simular este comportamento de forma interativa.
        try (Scanner scanner = new Scanner(System.in)) {
            // ACCEPT WRK-NOTA1.
            if (scanner.hasNextLine()) {
                wrkNota1 = Integer.parseInt(scanner.nextLine().trim());
            } else {
                System.err.println("Fim inesperado da entrada ao ler a primeira nota.");
                return;
            }

            // ACCEPT WRK-NOTA2.
            if (scanner.hasNextLine()) {
                wrkNota2 = Integer.parseInt(scanner.nextLine().trim());
            } else {
                System.err.println("Fim inesperado da entrada ao ler a segunda nota.");
                return;
            }

            // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
            // A divisão de inteiros em Java trunca o resultado, o que é
            // consistente com o armazenamento em um PIC 9(02).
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
                // ELSE IF WRK-MEDIA >= 2
                if (wrkMedia >= 2) {
                    // DISPLAY 'SITUACAO: RECUPERACAO'
                    System.out.println("SITUACAO: RECUPERACAO");
                } else {
                    // ELSE DISPLAY 'SITUACAO: REPROVADO'
                    System.out.println("SITUACAO: REPROVADO");
                }
            }
            // END-IF.

            // DISPLAY 'MEDIA: ' WRK-MEDIA.
            System.out.println("MEDIA: " + wrkMedia);

        } catch (NumberFormatException e) {
            System.err.println("Erro de conversão de dados: a entrada não é um número válido.");
            // Emula um ABEND (abnormal end) por erro de dados.
            System.exit(1);
        }
        // STOP RUN.
        // O método run() termina, finalizando a execução lógica do programa.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob07().run();
    }
}