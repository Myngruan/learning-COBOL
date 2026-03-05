package com.converted.cobol;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: PROGCOBINVESTIMENTOFINANCEIRO
 * 
 * Arquivo original: PROGCOBINVESTIMENTOFINANCEIRO.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-05
 */
public class Progcobinvestimentofinanceiro {

    // ========== Campos ==========

    /** Origem COBOL: WRK-VALOR
    PIC: 9(06)V99 */
    private BigDecimal wrkValor;
    /** Origem COBOL: WRK-MESES
    PIC: 9(03) */
    private int wrkMeses;
    /** Origem COBOL: WRK-TAXA-MES
    PIC: 9(02) */
    private int wrkTaxaMes;
    /** Origem COBOL: WRK-VALOR-ED
    PIC: ZZZ */
    private String wrkValorEd;

    // ========== Construtor ==========

    public Progcobinvestimentofinanceiro() {
        // Inicialização padrão
        this.wrkValor = BigDecimal.ZERO;
        this.wrkMeses = 0;
        this.wrkTaxaMes = 0;
        this.wrkValorEd = "0";
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-PERFORM
     */
    public void endPerform() {
        // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 0300-FINALIZAR
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                wrkValorEd = wrkValor;
                System.out.println('VALOR CORRIGIDO ' WRK-VALOR-ED);
                return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcobinvestimentofinanceiro().endPerform();
    }

    // ========== Getters e Setters ==========

    public BigDecimal getWrkValor() {
        return this.wrkValor;
    }
    
    public void setWrkValor(BigDecimal wrkValor) {
        this.wrkValor = wrkValor;
    }

    public int getWrkMeses() {
        return this.wrkMeses;
    }
    
    public void setWrkMeses(int wrkMeses) {
        this.wrkMeses = wrkMeses;
    }

    public int getWrkTaxaMes() {
        return this.wrkTaxaMes;
    }
    
    public void setWrkTaxaMes(int wrkTaxaMes) {
        this.wrkTaxaMes = wrkTaxaMes;
    }

    public String getWrkValorEd() {
        return this.wrkValorEd;
    }
    
    public void setWrkValorEd(String wrkValorEd) {
        this.wrkValorEd = wrkValorEd;
    }

}