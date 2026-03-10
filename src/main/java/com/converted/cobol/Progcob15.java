package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB15
 * 
 * <p><b>Objetivo original:</b> RECEBER UM NUMERO E GERAR A TABUADA DE 1 A 10
 * <p><b>Observação:</b> A implementação real do código COBOL soma valores de vendas
 * inseridos interativamente até que o valor 0 seja digitado, em vez de gerar uma tabuada.
 * A conversão segue a implementação do código, não o comentário de objetivo.
 * 
 * @author auto-converted
 */
public class Progcob15 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * COBOL: 77 WRK-VENDAS PIC 9(06)V99 VALUE ZEROS.
     */
    private BigDecimal wrkVendas;

    /**
     * COBOL: 77 WRK-QT PIC 9(03) VALUE 0.
     */
    private int wrkQt;

    /**
     * COBOL: 77 WRK-ACUM PIC 9(08)V99 VALUE ZEROS.
     */
    private BigDecimal wrkAcum;

    // ── Recursos de I/O (ex: Scanner para ACCEPT) ────────────────────────
    private Scanner scanner;

    /**
     * Ponto de entrada da aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob15().run();
    }

    /**
     * Lógica principal, convertida do parágrafo 0001-PRINCIPAL.
     */
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
            this.scanner = sc;
            initializeWorkingStorage();
            
            // Lógica de 0001-PRINCIPAL
            p0100Inicializar();
            if (wrkVendas.compareTo(BigDecimal.ZERO) > 0) {
                // PERFORM 0200-PROCESSAR UNTIL WRK-VENDAS = 0
                while (wrkVendas.compareTo(BigDecimal.ZERO) != 0) {
                    p0200Processar();
                }
            }
            p0300Finalizar();
            
            // STOP RUN é implícito ao final deste método.
        }
    }

    /**
     * Inicializa as variáveis da WORKING-STORAGE SECTION.
     */
    private void initializeWorkingStorage() {
        wrkVendas = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        wrkQt = 0;
        wrkAcum = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Convertido do parágrafo 0100-INICIALIZAR.
     * <p>Solicita e lê um valor de venda do usuário.
     */
    private void p0100Inicializar() {
        System.out.print("QUANTIDADE DE VENDAS NO DIA: ");
        try {
            String input = scanner.nextLine().trim().replace(',', '.');
            if (input.isEmpty()) {
                wrkVendas = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
            } else {
                wrkVendas = new BigDecimal(input).setScale(2, RoundingMode.HALF_UP);
            }
        } catch (NumberFormatException | InputMismatchException e) {
            System.err.println("AVISO: Entrada inválida. Assumindo valor 0.");
            wrkVendas = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
    }

    /**
     * Convertido do parágrafo 0200-PROCESSAR.
     * <p>Processa o valor de venda atual e solicita o próximo.
     */
    private void p0200Processar() {
        // ADD 1 TO WRK-QT.
        wrkQt++;
        
        // ADD WRK-VENDAS TO WRK-ACUM.
        wrkAcum = wrkAcum.add(wrkVendas);
        
        // PERFORM 0100-INICIALIZAR.
        p0100Inicializar();
    }

    /**
     * Convertido do parágrafo 0300-FINALIZAR.
     * <p>Exibe os resultados finais do processamento.
     */
    private void p0300Finalizar() {
        System.out.println("==========================================");
        System.out.println("TOTAL: " + wrkAcum);
        System.out.println("QUANTIDADE DE REGISTROS: " + wrkQt);
        System.out.println("FINAL DE PROCESSAMENTO");
    }
}