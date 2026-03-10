package com.converted.cobol;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: PROGCOBDESAFIODANTE
 * 
 * Arquivo original: PROGCOBDESAFIODANTE.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcobdesafiodante {

    // ========== Campos ==========

    /** Origem COBOL: WS77-AUMENTO
    PIC: 9(03)V99 */
    private BigDecimal ws77Aumento;
    /** Origem COBOL: WS77-TEMPOCASA
    PIC: 9(02) */
    private int ws77Tempocasa;
    /** Origem COBOL: WS77-CAD
    PIC: X(42) */
    private String ws77Cad;
    /** Origem COBOL: WS77-CAD1
    PIC: X(42) */
    private String ws77Cad1;
    /** Origem COBOL: WS01-CAMPOS */
    private Object ws01Campos;
    /** Origem COBOL: WS03-INFORMACOES */
    private Object ws03Informacoes;
    /** Origem COBOL: WS05-NOME
    PIC: X(30) */
    private String ws05Nome;
    /** Origem COBOL: WS05-ANOENTRADA
    PIC: 9(04) */
    private int ws05Anoentrada;
    /** Origem COBOL: WS05-SALARIO
    PIC: 9(08) */
    private int ws05Salario;
    /** Origem COBOL: WS01-DATASISTEMA */
    private Object ws01Datasistema;
    /** Origem COBOL: WS03-ANO
    PIC: 9(04) */
    private int ws03Ano;
    /** Origem COBOL: WS03-MES
    PIC: 9(02) */
    private int ws03Mes;
    /** Origem COBOL: WS03-DIA
    PIC: 9(02) */
    private int ws03Dia;

    // ========== Construtor ==========

    public Progcobdesafiodante() {
        // Inicialização padrão
        this.ws77Aumento = BigDecimal.ZERO;
        this.ws77Tempocasa = 0;
        this.ws03Ano = 0;
        this.ws03Mes = 0;
        this.ws03Dia = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: WS05-SALARIO
     */
    public void ws05Salario() {
        ws03Informacoes = ws77Cad1;
                System.out.println('CAD1: ' WS05-NOME ' ' WS05-ANOENTRADA ' ');
    }

    /**
     * Origem COBOL: WS05-SALARIO
     */
    public void ws05Salario() {
        System.out.println('======================================================');
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 0200-PROCESSAR
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                ws03Informacoes = ws77Cad;
                ws77Tempocasa = ws03Ano - ws05Anoentrada;
                switch (ws77Tempocasa) {
                case 0 THRU 1:
                ws77Aumento = 0;
                case 2 THRU 5:
                ws77Aumento = (ws05Salario / 100) * 0,05;
                case 6 THRU 15:
                ws77Aumento = (ws05Salario / 100) * 0,10;
                default:
                ws77Aumento = (ws05Salario / 100) * 0,15;
    }

    /**
     * Origem COBOL: END-EVALUATE
     */
    public void endEvaluate() {
        System.out.println('TEMPO DE CASA LUCAS: ' WS77-TEMPOCASA ' ANO(S)');
                System.out.println('AUMENTO LUCAS: R$ ' WS77-AUMENTO);
                System.out.println('======================================================');
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 0300-FINALIZAR
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                ws03Informacoes = ws77Cad1;
                ws77Tempocasa = ws03Ano - ws05Anoentrada;
                switch (ws77Tempocasa) {
                case 0 THRU 1:
                ws77Aumento = 0;
                case 2 THRU 5:
                ws77Aumento = (ws05Salario / 100) * 0,05;
                case 6 THRU 15:
                ws77Aumento = (ws05Salario / 100) * 0,10;
                default:
                ws77Aumento = (ws05Salario / 100) * 0,15;
    }

    /**
     * Origem COBOL: END-EVALUATE
     */
    public void endEvaluate() {
        System.out.println('TEMPO DE CASA DANTE: ' WS77-TEMPOCASA ' ANO(S)');
                System.out.println('AUMENTO DANTE: R$ ' WS77-AUMENTO);
                System.out.println('======================================================');
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcobdesafiodante().ws05Salario();
    }

    // ========== Getters e Setters ==========

    public BigDecimal getWs77Aumento() {
        return this.ws77Aumento;
    }
    
    public void setWs77Aumento(BigDecimal ws77Aumento) {
        this.ws77Aumento = ws77Aumento;
    }

    public int getWs77Tempocasa() {
        return this.ws77Tempocasa;
    }
    
    public void setWs77Tempocasa(int ws77Tempocasa) {
        this.ws77Tempocasa = ws77Tempocasa;
    }

    public String getWs77Cad() {
        return this.ws77Cad;
    }
    
    public void setWs77Cad(String ws77Cad) {
        this.ws77Cad = ws77Cad;
    }

    public String getWs77Cad1() {
        return this.ws77Cad1;
    }
    
    public void setWs77Cad1(String ws77Cad1) {
        this.ws77Cad1 = ws77Cad1;
    }

    public Object getWs01Campos() {
        return this.ws01Campos;
    }
    
    public void setWs01Campos(Object ws01Campos) {
        this.ws01Campos = ws01Campos;
    }

    public Object getWs03Informacoes() {
        return this.ws03Informacoes;
    }
    
    public void setWs03Informacoes(Object ws03Informacoes) {
        this.ws03Informacoes = ws03Informacoes;
    }

    public String getWs05Nome() {
        return this.ws05Nome;
    }
    
    public void setWs05Nome(String ws05Nome) {
        this.ws05Nome = ws05Nome;
    }

    public int getWs05Anoentrada() {
        return this.ws05Anoentrada;
    }
    
    public void setWs05Anoentrada(int ws05Anoentrada) {
        this.ws05Anoentrada = ws05Anoentrada;
    }

    public int getWs05Salario() {
        return this.ws05Salario;
    }
    
    public void setWs05Salario(int ws05Salario) {
        this.ws05Salario = ws05Salario;
    }

    public Object getWs01Datasistema() {
        return this.ws01Datasistema;
    }
    
    public void setWs01Datasistema(Object ws01Datasistema) {
        this.ws01Datasistema = ws01Datasistema;
    }

    public int getWs03Ano() {
        return this.ws03Ano;
    }
    
    public void setWs03Ano(int ws03Ano) {
        this.ws03Ano = ws03Ano;
    }

    public int getWs03Mes() {
        return this.ws03Mes;
    }
    
    public void setWs03Mes(int ws03Mes) {
        this.ws03Mes = ws03Mes;
    }

    public int getWs03Dia() {
        return this.ws03Dia;
    }
    
    public void setWs03Dia(int ws03Dia) {
        this.ws03Dia = ws03Dia;
    }

}