package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: PROGCOBSTRING
 * 
 * Arquivo original: PROGCOBSTRING.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcobstring {

    // ========== Campos ==========

    /** Origem COBOL: FIB1
    PIC: 999 */
    private int fib1;
    /** Origem COBOL: FIB2
    PIC: 999 */
    private int fib2;
    /** Origem COBOL: FIB3
    PIC: 999 */
    private int fib3;
    /** Origem COBOL: I
    PIC: 99 */
    private int i;
    /** Origem COBOL: FIBST
    PIC: XXX */
    private String fibst;
    /** Origem COBOL: RES
    PIC: X(64) */
    private String res;

    // ========== Construtor ==========

    public Progcobstring() {
        // Inicialização padrão
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-PERFORM
     */
    public void endPerform() {
        System.out.println(res ");
                return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcobstring().endPerform();
    }

    // ========== Getters e Setters ==========

    public int getFib1() {
        return this.fib1;
    }
    
    public void setFib1(int fib1) {
        this.fib1 = fib1;
    }

    public int getFib2() {
        return this.fib2;
    }
    
    public void setFib2(int fib2) {
        this.fib2 = fib2;
    }

    public int getFib3() {
        return this.fib3;
    }
    
    public void setFib3(int fib3) {
        this.fib3 = fib3;
    }

    public int getI() {
        return this.i;
    }
    
    public void setI(int i) {
        this.i = i;
    }

    public String getFibst() {
        return this.fibst;
    }
    
    public void setFibst(String fibst) {
        this.fibst = fibst;
    }

    public String getRes() {
        return this.res;
    }
    
    public void setRes(String res) {
        this.res = res;
    }

}