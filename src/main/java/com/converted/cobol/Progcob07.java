package com.converted.cobol;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Convertido do programa COBOL: PROGCOB07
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
    public void run() {
        // O verbo ACCEPT em COBOL lê da entrada padrão (console).
        // Usaremos um Scanner para emular este comportamento.
        try (Scanner scanner = new Scanner(System.in)) {
            // ACCEPT WRK-NOTA1.
            // Adicionamos um prompt para melhor usabilidade na versão Java.
            System.out.print("Digite a primeira nota: ");
            wrkNota1 = scanner.nextInt();

            // ACCEPT WRK-NOTA2.
            System.out.print("Digite a segunda nota: ");
            wrkNota2 = scanner.nextInt();

            // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
            // A divisão de inteiros em Java truncará o resultado,
            // o que é consistente com o armazenamento em um PIC 9(02).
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

            // DISPLAY 'MEDIA: ' WRK-MEDIA.
            System.out.println("MEDIA: " + wrkMedia);

            // STOP RUN.
            // O método termina, finalizando a execução do programa.

        } catch (InputMismatchException e) {
            System.err.println("Erro: Por favor, insira um número inteiro válido.");
        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob07().run();
    }
}