package com.converted.cobol;

import java.math.BigDecimal;
import java.util.Arrays;

/**
 * Classe convertida do programa COBOL: PGM
 * 
 * Arquivo original: PGM.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Pgm {

    // ========== Campos ==========

    /** Origem COBOL: WS77-AUMENTO
    PIC: 9(03)V99 */
    private BigDecimal ws77Aumento;
    /** Origem COBOL: WS77-TEMPOCASA
    PIC: 9(02) */
    private int ws77Tempocasa;
    /** Origem COBOL: WS77-IND
    PIC: 9(02) */
    private int ws77Ind;
    /** Origem COBOL: WS01-CAMPOS */
    private Object ws01Campos;
    /** Origem COBOL: WS02-DADOS */
    private Object ws02Dados;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(42) */
    private String filler1;
    /** Origem COBOL: FILLER
    FILLER - usado para espaçamento/formatação
    PIC: X(42) */
    private String filler2;
    /** Origem COBOL: WS02-DADOS-R */
    private Object ws02DadosR;
    /** Origem COBOL: WS03-INFORMACOES
    OCCURS 2 TIMES */
    private Object[] ws03Informacoes;
    /** Origem COBOL: WS05-ANOENTRADA
    PIC: 9(04) */
    private int ws05Anoentrada;
    /** Origem COBOL: WS05-NOME
    PIC: X(30) */
    private String ws05Nome;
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

    public Pgm() {
        // Inicialização padrão
        this.ws77Aumento = BigDecimal.ZERO;
        this.ws77Tempocasa = 0;
        this.ws77Ind = 0;
        this.ws03Informacoes = new Object[2];
        this.ws03Ano = 0;
        this.ws03Mes = 0;
        this.ws03Dia = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-EVALUATE
     */
    public void endEvaluate() {
        // Convertido via LLM (comandos não suportados: 2)
        {
            // DISPLAY 'TEMPO DE CASA: ' WS77-TEMPOCASA ' ANO(S) ' 'AUMENTO: R$ ' WS77-AUMENTO.
            System.out.println("TEMPO DE CASA: " + ws77Tempocasa + " ANO(S) " + "AUMENTO: R$ " + ws77Aumento);
        
            // DISPLAY '========================================================================'.
            System.out.println("========================================================================");
        
            // 0300-FINALIZAR.
            // Em COBOL, isso é um rótulo de parágrafo. Em Java, o fluxo de código continua.
            
            // STOP 'FIM'.
            // TODO: A instrução STOP em COBOL termina a execução do programa.
            // System.exit() é o equivalente direto, mas seu uso em métodos
            // é geralmente desaconselhado em aplicações Java complexas.
            // Avalie se lançar uma exceção ou retornar um status seria mais apropriado.
            System.out.println("FIM");
            System.exit(0);
        }
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Pgm().endEvaluate();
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

    public int getWs77Ind() {
        return this.ws77Ind;
    }
    
    public void setWs77Ind(int ws77Ind) {
        this.ws77Ind = ws77Ind;
    }

    public Object getWs01Campos() {
        return this.ws01Campos;
    }
    
    public void setWs01Campos(Object ws01Campos) {
        this.ws01Campos = ws01Campos;
    }

    public Object getWs02Dados() {
        return this.ws02Dados;
    }
    
    public void setWs02Dados(Object ws02Dados) {
        this.ws02Dados = ws02Dados;
    }

    public String getFiller1() {
        return this.filler1;
    }
    
    public void setFiller1(String filler1) {
        this.filler1 = filler1;
    }

    public String getFiller2() {
        return this.filler2;
    }
    
    public void setFiller2(String filler2) {
        this.filler2 = filler2;
    }

    public Object getWs02DadosR() {
        return this.ws02DadosR;
    }
    
    public void setWs02DadosR(Object ws02DadosR) {
        this.ws02DadosR = ws02DadosR;
    }

    public Object[] getWs03Informacoes() {
        return this.ws03Informacoes;
    }
    
    public void setWs03Informacoes(Object[] ws03Informacoes) {
        this.ws03Informacoes = ws03Informacoes;
    }

    public int getWs05Anoentrada() {
        return this.ws05Anoentrada;
    }
    
    public void setWs05Anoentrada(int ws05Anoentrada) {
        this.ws05Anoentrada = ws05Anoentrada;
    }

    public String getWs05Nome() {
        return this.ws05Nome;
    }
    
    public void setWs05Nome(String ws05Nome) {
        this.ws05Nome = ws05Nome;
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