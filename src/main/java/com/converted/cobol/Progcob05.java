package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: PROGCOB05
 * 
 * Arquivo original: PROGCOB05.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob05 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NUM1
    PIC: 9(02) */
    private int wrkNum1;
    /** Origem COBOL: WRK-NUM2
    PIC: 9(02) */
    private int wrkNum2;
    /** Origem COBOL: WRK-RESUL
    PIC: 9(04) */
    private int wrkResul;
    /** Origem COBOL: WRK-RESTO
    PIC: 9(02) */
    private int wrkResto;

    // ========== Construtor ==========

    public Progcob05() {
        // Inicialização padrão
        this.wrkNum1 = 0;
        this.wrkNum2 = 0;
        this.wrkResul = 0;
        this.wrkResto = 0;
    }

    // ========== Getters e Setters ==========

    public int getWrkNum1() {
        return this.wrkNum1;
    }
    
    public void setWrkNum1(int wrkNum1) {
        this.wrkNum1 = wrkNum1;
    }

    public int getWrkNum2() {
        return this.wrkNum2;
    }
    
    public void setWrkNum2(int wrkNum2) {
        this.wrkNum2 = wrkNum2;
    }

    public int getWrkResul() {
        return this.wrkResul;
    }
    
    public void setWrkResul(int wrkResul) {
        this.wrkResul = wrkResul;
    }

    public int getWrkResto() {
        return this.wrkResto;
    }
    
    public void setWrkResto(int wrkResto) {
        this.wrkResto = wrkResto;
    }

}