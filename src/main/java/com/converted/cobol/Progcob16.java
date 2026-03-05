package com.converted.cobol;

import java.util.Arrays;

/**
 * Classe convertida do programa COBOL: PROGCOB16
 * 
 * Arquivo original: PROGCOB16.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-05
 */
public class Progcob16 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-MESES */
    private Object wrkMeses;
    /** Origem COBOL: WRK-MES
    PIC: X(09)
    OCCURS 12 TIMES */
    private String[] wrkMes;
    /** Origem COBOL: WRK-DATASYS */
    private Object wrkDatasys;
    /** Origem COBOL: ANOSYS
    PIC: 9(04) */
    private int anosys;
    /** Origem COBOL: MESSYS
    PIC: 9(02) */
    private int messys;
    /** Origem COBOL: DIASYS
    PIC: 9(02) */
    private int diasys;

    // ========== Construtor ==========

    public Progcob16() {
        // Inicialização padrão
        this.wrkMes = new String[12];
        this.anosys = 0;
        this.messys = 0;
        this.diasys = 0;
    }

    // ========== Getters e Setters ==========

    public Object getWrkMeses() {
        return this.wrkMeses;
    }
    
    public void setWrkMeses(Object wrkMeses) {
        this.wrkMeses = wrkMeses;
    }

    public String[] getWrkMes() {
        return this.wrkMes;
    }
    
    public void setWrkMes(String[] wrkMes) {
        this.wrkMes = wrkMes;
    }

    public Object getWrkDatasys() {
        return this.wrkDatasys;
    }
    
    public void setWrkDatasys(Object wrkDatasys) {
        this.wrkDatasys = wrkDatasys;
    }

    public int getAnosys() {
        return this.anosys;
    }
    
    public void setAnosys(int anosys) {
        this.anosys = anosys;
    }

    public int getMessys() {
        return this.messys;
    }
    
    public void setMessys(int messys) {
        this.messys = messys;
    }

    public int getDiasys() {
        return this.diasys;
    }
    
    public void setDiasys(int diasys) {
        this.diasys = diasys;
    }

}