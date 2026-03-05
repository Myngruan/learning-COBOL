package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: PROGCOB06
 * 
 * Arquivo original: PROGCOB06.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-05
 */
public class Progcob06 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NUM1
    PIC: 9(02) */
    private int wrkNum1;
    /** Origem COBOL: WRK-NUM2
    PIC: 9(02) */
    private int wrkNum2;
    /** Origem COBOL: WRK-RESUL
    PIC: S9(03) */
    private int wrkResul;
    /** Origem COBOL: WRK-RESUL-ED
    PIC: -ZZ9 */
    private String wrkResulEd;

    // ========== Construtor ==========

    public Progcob06() {
        // Inicialização padrão
        this.wrkNum1 = 0;
        this.wrkNum2 = 0;
        this.wrkResul = 0;
        this.wrkResulEd = "0";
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

    public String getWrkResulEd() {
        return this.wrkResulEd;
    }
    
    public void setWrkResulEd(String wrkResulEd) {
        this.wrkResulEd = wrkResulEd;
    }

}