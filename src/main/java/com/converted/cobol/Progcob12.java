package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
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
     * Ponto de entrada principal que executa a lógica do programa COBOL.
     * Corresponde ao parágrafo 0001-PRINCIPAL.
     */
    public void run() {
        // O Scanner é usado para emular o verbo ACCEPT do COBOL para entrada do console.
        try (Scanner consoleInput = new Scanner(System.in)) {
            perform0100Inicializar(consoleInput);
            if (wrkNota1 > 0 && wrkNota2 > 0) {
                perform0200Processar();
            }
            perform0300Finalizar();
        }
        // STOP RUN é implícito ao final deste método.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo 0100-INICIALIZAR.
     * Lê duas notas da entrada padrão.
     * @param consoleInput O scanner para ler a entrada do usuário.
     */
    private void perform0100Inicializar(Scanner consoleInput) {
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
     * Corresponde ao parágrafo 0200-PROCESSAR.
     * Calcula a média e exibe o status do aluno (Aprovado, Recuperação, Reprovado).
     */
    private void perform0200Processar() {
        // COMPUTE WRK-MEDIA = (WRK-NOTA1 + WRK-NOTA2) / 2.
        // A variável de destino tem uma casa decimal (V9), então usamos BigDecimal.
        BigDecimal sum = new BigDecimal(wrkNota1 + wrkNota2);
        wrkMedia = sum.divide(new BigDecimal("2"), 1, RoundingMode.HALF_UP);

        // DISPLAY 'MEDIA ' WRK-MEDIA.
        System.out.println("MEDIA " + wrkMedia.toPlainString());

        // IF WRK-MEDIA >= 6
        if (wrkMedia.compareTo(new BigDecimal("6.0")) >= 0) {
            System.out.println("APROVADO");
        } else {
            // IF WRK-MEDIA >= 2
            if (wrkMedia.compareTo(new BigDecimal("2.0")) >= 0) {
                System.out.println("RECUPERACAO");
            } else {
                System.out.println("REPROVADO");
            }
        }
    }

    /**
     * Corresponde ao parágrafo 0300-FINALIZAR.
     * Exibe a mensagem de final de processamento.
     */
    private void perform0300Finalizar() {
        System.out.println("-----------------------");
        System.out.println("FINAL DE PROCESSAMENTO");
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método main para permitir a execução da classe como um programa autônomo.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob12().run();
    }
}