package com.converted.cobol;

import java.util.Arrays;

/**
 * Classe convertida do programa COBOL: PROGCOB17
 * 
 * Arquivo original: PROGCOB17.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob17 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-MESES-EXTENSO */
    private Object wrkMesesExtenso;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler3;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler4;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler5;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler6;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler7;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler8;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler9;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler10;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler11;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler12;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler13;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(03) */
    private String filler14;
    /** Origem COBOL: WRK-MESES */
    private Object wrkMeses;
    /** Origem COBOL: WRK-MES
    PIC: X(3)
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

    public Progcob17() {
        // Inicialização padrão
        this.filler3 = "JAN";
        this.filler4 = "FEV";
        this.filler5 = "MAR";
        this.filler6 = "ABR";
        this.filler7 = "MAI";
        this.filler8 = "JUN";
        this.filler9 = "JUL";
        this.filler10 = "AGO";
        this.filler11 = "SET";
        this.filler12 = "OUT";
        this.filler13 = "NOV";
        this.filler14 = "DEZ";
        this.wrkMes = new String[12];
        this.anosys = 0;
        this.messys = 0;
        this.diasys = 0;
    }

    // ========== Getters e Setters ==========

    public Object getWrkMesesExtenso() {
        return this.wrkMesesExtenso;
    }
    
    public void setWrkMesesExtenso(Object wrkMesesExtenso) {
        this.wrkMesesExtenso = wrkMesesExtenso;
    }

    public String getFiller3() {
        return this.filler3;
    }
    
    public void setFiller3(String filler3) {
        this.filler3 = filler3;
    }

    public String getFiller4() {
        return this.filler4;
    }
    
    public void setFiller4(String filler4) {
        this.filler4 = filler4;
    }

    public String getFiller5() {
        return this.filler5;
    }
    
    public void setFiller5(String filler5) {
        this.filler5 = filler5;
    }

    public String getFiller6() {
        return this.filler6;
    }
    
    public void setFiller6(String filler6) {
        this.filler6 = filler6;
    }

    public String getFiller7() {
        return this.filler7;
    }
    
    public void setFiller7(String filler7) {
        this.filler7 = filler7;
    }

    public String getFiller8() {
        return this.filler8;
    }
    
    public void setFiller8(String filler8) {
        this.filler8 = filler8;
    }

    public String getFiller9() {
        return this.filler9;
    }
    
    public void setFiller9(String filler9) {
        this.filler9 = filler9;
    }

    public String getFiller10() {
        return this.filler10;
    }
    
    public void setFiller10(String filler10) {
        this.filler10 = filler10;
    }

    public String getFiller11() {
        return this.filler11;
    }
    
    public void setFiller11(String filler11) {
        this.filler11 = filler11;
    }

    public String getFiller12() {
        return this.filler12;
    }
    
    public void setFiller12(String filler12) {
        this.filler12 = filler12;
    }

    public String getFiller13() {
        return this.filler13;
    }
    
    public void setFiller13(String filler13) {
        this.filler13 = filler13;
    }

    public String getFiller14() {
        return this.filler14;
    }
    
    public void setFiller14(String filler14) {
        this.filler14 = filler14;
    }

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