package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB12
 * @author auto-converted
 */
public class Progcob12 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-NOTA1     PIC 9(02)      VALUE ZEROS.
    private int wrkNota1 = 0;
    // 77 WRK-NOTA2     PIC 9(02)      VALUE ZEROS.
    private int wrkNota2 = 0;
    // 77 WRK-MEDIA     PIC 9(02)V9    VALUE ZEROS.
    private BigDecimal wrkMedia = BigDecimal.ZERO;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Lógica principal, equivalente ao parágrafo 0001-PRINCIPAL.
     */
    public void run() {
        // O Scanner é o equivalente moderno do ACCEPT do console.
        // Usamos try-with-resources para garantir que ele seja fechado.
        try (Scanner consoleInput = new Scanner(System.in)) {
            // PERFORM 0100-INICIALIZAR.
            inicializar(consoleInput);

            // IF WRK-NOTA1 > 0 AND WRK-NOTA2 > 0
            if (wrkNota1 > 0 && wrkNota2 > 0) {
                // PERFORM 0200-PROCESSAR
                processar();
            }
            // END-IF.

            // PERFORM 0300-FINALIZAR.
            finalizar();
        } catch (InputMismatchException e) {
            System.err.println("ERRO: Entrada inválida. Esperado um valor numérico.");
            // Emula um ABEND do COBOL em caso de dados de entrada incorretos.
        }
        // STOP RUN.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Equivalente ao parágrafo 0100-INICIALIZAR.
     * Lê as duas notas da entrada padrão.
     * @param consoleInput O scanner para ler a entrada do usuário.
     */
    private void inicializar(Scanner consoleInput) {
        // ACCEPT WRK-NOTA1.
        // Em um ambiente de lote, isso leria do SYSIN. Interativamente, lê do console.
        // O COBOL não exibe um prompt, então o programa Java também não o fará.
        wrkNota1 = consoleInput.nextInt();

        // ACCEPT WRK-NOTA2.
        wrkNota2 = consoleInput.nextInt();
    }

    /**
     * Equivalente ao parágrafo 0200-PROCESSAR.
     * Calcula a média e exibe o status do aluno.
     */
    private void processar() {
        // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
        // A PIC 9(02)V9 indica uma casa decimal, então a escala do BigDecimal é 1.
        BigDecimal soma = new BigDecimal(wrkNota1 + wrkNota2);
        wrkMedia = soma.divide(new BigDecimal("2"), 1, RoundingMode.HALF_UP);

        // DISPLAY 'MEDIA ' WRK-MEDIA.
        System.out.println("MEDIA " + wrkMedia.toPlainString());

        // IF WRK-MEDIA >= 6
        if (wrkMedia.compareTo(new BigDecimal("6")) >= 0) {
            // DISPLAY 'APROVADO'
            System.out.println("APROVADO");
        } else {
            // IF WRK-MEDIA >= 2
            if (wrkMedia.compareTo(new BigDecimal("2")) >= 0) {
                // DISPLAY 'RECUPERACAO'
                System.out.println("RECUPERACAO");
            } else {
                // DISPLAY 'REPROVADO'
                System.out.println("REPROVADO");
            }
            // END-IF
        }
        // END-IF.
    }

    /**
     * Equivalente ao parágrafo 0300-FINALIZAR.
     * Exibe a mensagem de fim de processamento.
     */
    private void finalizar() {
        // DISPLAY '-----------------------'.
        System.out.println("-----------------------");
        // DISPLAY 'FINAL DE PROCESSAMENTO'.
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob12().run();
    }
}