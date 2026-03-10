package com.converted.cobol;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: PROGCOB11
 * 
 * Arquivo original: PROGCOB11.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob11 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-LARGURA
    PIC: 9(03)V99 */
    private BigDecimal wrkLargura;
    /** Origem COBOL: WRK-COMPRIMENTO
    PIC: 9(03)V99 */
    private BigDecimal wrkComprimento;
    /** Origem COBOL: WRK-AREA
    PIC: 9(03)V99 */
    private BigDecimal wrkArea;

    // ========== Construtor ==========

    public Progcob11() {
        // Inicialização padrão
        this.wrkLargura = BigDecimal.ZERO;
        this.wrkComprimento = BigDecimal.ZERO;
        this.wrkArea = BigDecimal.ZERO;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcob11().endIf();
    }

    // ========== Getters e Setters ==========

    public BigDecimal getWrkLargura() {
        return this.wrkLargura;
    }
    
    public void setWrkLargura(BigDecimal wrkLargura) {
        this.wrkLargura = wrkLargura;
    }

    public BigDecimal getWrkComprimento() {
        return this.wrkComprimento;
    }
    
    public void setWrkComprimento(BigDecimal wrkComprimento) {
        this.wrkComprimento = wrkComprimento;
    }

    public BigDecimal getWrkArea() {
        return this.wrkArea;
    }
    
    public void setWrkArea(BigDecimal wrkArea) {
        this.wrkArea = wrkArea;
    }

}