package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB12
 * <p>
 * OBJETIVO: Parágrafos e Lógica Estruturada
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

    // ── Handlers de I/O ───────────────────────────────────────────────────
    private Scanner consoleInput;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Ponto de entrada principal, equivalente ao parágrafo 0001-PRINCIPAL.
     */
    public void run() {
        try {
            consoleInput = new Scanner(System.in);
            
            // PERFORM 0100-INICIALIZAR.
            p0100Inicializar();
            
            // IF WRK-NOTA1 > 0 AND WRK-NOTA2 > 0
            if (wrkNota1 > 0 && wrkNota2 > 0) {
                // PERFORM 0200-PROCESSAR
                p0200Processar();
            }
            
            // PERFORM 0300-FINALIZAR.
            p0300Finalizar();
            
            // STOP RUN.
        } finally {
            if (consoleInput != null) {
                consoleInput.close();
            }
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Parágrafo 0100-INICIALIZAR.
     * <p>
     * Lê as duas notas da entrada padrão.
     */
    private void p0100Inicializar() {
        // ACCEPT WRK-NOTA1.
        if (consoleInput.hasNextInt()) {
            wrkNota1 = consoleInput.nextInt();
        }

        // ACCEPT WRK-NOTA2.
        if (consoleInput.hasNextInt()) {
            wrkNota2 = consoleInput.nextInt();
        }
    }

    /**
     * Parágrafo 0200-PROCESSAR.
     * <p>
     * Calcula a média e exibe o status do aluno.
     */
    private void p0200Processar() {
        // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
        // A variável COBOL PIC 9(02)V9 tem uma casa decimal (escala 1).
        wrkMedia = new BigDecimal(wrkNota1 + wrkNota2)
                     .divide(new BigDecimal("2"), 1, RoundingMode.HALF_UP);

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
        }
    }

    /**
     * Parágrafo 0300-FINALIZAR.
     * <p>
     * Exibe a mensagem de final de processamento.
     */
    private void p0300Finalizar() {
        // DISPLAY '-----------------------'.
        System.out.println("-----------------------");
        // DISPLAY 'FINAL DE PROCESSAMENTO'.
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob12().run();
    }
}