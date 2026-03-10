package com.converted.cobol;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: PROGCOB08
 * 
 * Arquivo original: PROGCOB08.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob08 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NOTA1
    PIC: 9(02) */
    private int wrkNota1;
    /** Origem COBOL: WRK-NOTA2
    PIC: 9(02) */
    private int wrkNota2;
    /** Origem COBOL: WRK-MEDIA
    PIC: 9(02)V9 */
    private BigDecimal wrkMedia;

    // ========== Construtor ==========

    public Progcob08() {
        // Inicialização padrão
        this.wrkNota1 = 0;
        this.wrkNota2 = 0;
        this.wrkMedia = BigDecimal.ZERO;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-EVALUATE
     */
    public void endEvaluate() {
        return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcob08().endEvaluate();
    }

    // ========== Getters e Setters ==========

    public int getWrkNota1() {
        return this.wrkNota1;
    }
    
    public void setWrkNota1(int wrkNota1) {
        this.wrkNota1 = wrkNota1;
    }

    public int getWrkNota2() {
        return this.wrkNota2;
    }
    
    public void setWrkNota2(int wrkNota2) {
        this.wrkNota2 = wrkNota2;
    }

    public BigDecimal getWrkMedia() {
        return this.wrkMedia;
    }
    
    public void setWrkMedia(BigDecimal wrkMedia) {
        this.wrkMedia = wrkMedia;
    }

}