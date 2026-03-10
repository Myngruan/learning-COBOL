package com.converted.cobol;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: PROGCOBAUMENTOSALARIAL
 * 
 * Arquivo original: PROGCOBAUMENTOSALARIAL.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcobaumentosalarial {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NOME
    PIC: X(30) */
    private String wrkNome;
    /** Origem COBOL: WRK-ANOENTRADA
    PIC: 9(04) */
    private int wrkAnoentrada;
    /** Origem COBOL: WRK-SALARIO
    PIC: 9(06)V99 */
    private BigDecimal wrkSalario;
    /** Origem COBOL: WRK-AUMENTO
    PIC: 9(03)V99 */
    private BigDecimal wrkAumento;
    /** Origem COBOL: WRK-TEMPOCASA
    PIC: 9(02) */
    private int wrkTempocasa;
    /** Origem COBOL: WRK-DATASISTEMA */
    private Object wrkDatasistema;
    /** Origem COBOL: WRK-DATAANO
    PIC: 9(04) */
    private int wrkDataano;
    /** Origem COBOL: WRK-DATAMES
    PIC: 9(02) */
    private int wrkDatames;
    /** Origem COBOL: WRK-DATADIA
    PIC: 9(02) */
    private int wrkDatadia;

    // ========== Construtor ==========

    public Progcobaumentosalarial() {
        // Inicialização padrão
        this.wrkNome = "";
        this.wrkAnoentrada = 0;
        this.wrkSalario = BigDecimal.ZERO;
        this.wrkAumento = BigDecimal.ZERO;
        this.wrkTempocasa = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-EVALUATE
     */
    public void endEvaluate() {
        System.out.println("AUMENTO SALARIO DE " + this.wrkAumento);
                return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcobaumentosalarial().endEvaluate();
    }

    // ========== Getters e Setters ==========

    public String getWrkNome() {
        return this.wrkNome;
    }
    
    public void setWrkNome(String wrkNome) {
        this.wrkNome = wrkNome;
    }

    public int getWrkAnoentrada() {
        return this.wrkAnoentrada;
    }
    
    public void setWrkAnoentrada(int wrkAnoentrada) {
        this.wrkAnoentrada = wrkAnoentrada;
    }

    public BigDecimal getWrkSalario() {
        return this.wrkSalario;
    }
    
    public void setWrkSalario(BigDecimal wrkSalario) {
        this.wrkSalario = wrkSalario;
    }

    public BigDecimal getWrkAumento() {
        return this.wrkAumento;
    }
    
    public void setWrkAumento(BigDecimal wrkAumento) {
        this.wrkAumento = wrkAumento;
    }

    public int getWrkTempocasa() {
        return this.wrkTempocasa;
    }
    
    public void setWrkTempocasa(int wrkTempocasa) {
        this.wrkTempocasa = wrkTempocasa;
    }

    public Object getWrkDatasistema() {
        return this.wrkDatasistema;
    }
    
    public void setWrkDatasistema(Object wrkDatasistema) {
        this.wrkDatasistema = wrkDatasistema;
    }

    public int getWrkDataano() {
        return this.wrkDataano;
    }
    
    public void setWrkDataano(int wrkDataano) {
        this.wrkDataano = wrkDataano;
    }

    public int getWrkDatames() {
        return this.wrkDatames;
    }
    
    public void setWrkDatames(int wrkDatames) {
        this.wrkDatames = wrkDatames;
    }

    public int getWrkDatadia() {
        return this.wrkDatadia;
    }
    
    public void setWrkDatadia(int wrkDatadia) {
        this.wrkDatadia = wrkDatadia;
    }

}