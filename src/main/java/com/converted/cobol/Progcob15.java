package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB15
 * 
 * <p><b>Objetivo Original (conforme comentário COBOL):</b> RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10</p>
 * <p><b>Funcionalidade Real:</b> O programa lê uma série de valores de vendas do console, um por vez.
 * Ele acumula o total desses valores e conta quantos foram inseridos. O processo para
 * quando o usuário insere o valor 0. No final, exibe o total acumulado e a quantidade de registros.</p>
 * 
 * @author auto-converted
 */
public class Progcob15 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-VENDAS	PIC 9(06)V99	VALUE ZEROS.
    private BigDecimal wrkVendas = BigDecimal.ZERO;

    // 77 WRK-QT	PIC 9(03)	VALUE 0.
    private int wrkQt = 0;

    // 77 WRK-ACUM	PIC 9(08)V99	VALUE ZEROS.
    private BigDecimal wrkAcum = BigDecimal.ZERO;

    // Helper para entrada de dados do console
    private Scanner consoleScanner;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal para a execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob15().run();
    }

    /**
     * Executa a lógica principal do programa, análogo à PROCEDURE DIVISION.
     */
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            this.consoleScanner = scanner;
            perform0001Principal();
        }
        // O STOP RUN do COBOL é implícito ao final deste método.
    }

    // ── Parágrafos convertidos (PROCEDURE DIVISION) ───────────────────────

    /**
     * Lógica principal do programa.
     * Corresponde ao parágrafo 0001-PRINCIPAL.
     */
    private void perform0001Principal() {
        perform0100Inicializar();

        if (wrkVendas.compareTo(BigDecimal.ZERO) > 0) {
            // PERFORM 0200-PROCESSAR UNTIL WRK-VENDAS = 0
            while (wrkVendas.compareTo(BigDecimal.ZERO) != 0) {
                perform0200Processar();
            }
        }

        perform0300Finalizar();
    }

    /**
     * Solicita e lê um valor de venda do usuário.
     * Corresponde ao parágrafo 0100-INICIALIZAR.
     */
    private void perform0100Inicializar() {
        // DISPLAY 'QUANTIDADE DE VENDAS NO DIA: '.
        System.out.print("QUANTIDADE DE VENDAS NO DIA: ");
        
        // ACCEPT WRK-VENDAS.
        try {
            String input = consoleScanner.nextLine();
            if (input == null || input.trim().isEmpty()) {
                // Trata entrada vazia como zero, que terminará o loop.
                wrkVendas = BigDecimal.ZERO;
            } else {
                // Substitui vírgula por ponto para aceitar formatos locais.
                String sanitizedInput = input.trim().replace(',', '.');
                wrkVendas = new BigDecimal(sanitizedInput);
            }
        } catch (NumberFormatException e) {
            // Se a entrada não for um número válido, assume zero para parar o processamento.
            System.err.println("ERRO: Entrada inválida. Assumindo valor 0 para finalizar.");
            wrkVendas = BigDecimal.ZERO;
        }
    }

    /**
     * Processa o valor de venda atual, acumulando totais e lendo o próximo valor.
     * Corresponde ao parágrafo 0200-PROCESSAR.
     */
    private void perform0200Processar() {
        // ADD 1 TO WRK-QT.
        wrkQt++;
        
        // ADD WRK-VENDAS TO WRK-ACUM.
        wrkAcum = wrkAcum.add(wrkVendas);
        
        // PERFORM 0100-INICIALIZAR.
        perform0100Inicializar();
    }

    /**
     * Exibe os resultados finais do processamento.
     * Corresponde ao parágrafo 0300-FINALIZAR.
     */
    private void perform0300Finalizar() {
        System.out.println("==========================================");
        // Formata a saída para garantir duas casas decimais, como em COBOL.
        System.out.println("TOTAL: " + wrkAcum.setScale(2, RoundingMode.HALF_UP));
        System.out.println("QUANTIDADE DE REGISTROS: " + wrkQt);
        System.out.println("FINAL DE PROCESSAMENTO");
    }
}