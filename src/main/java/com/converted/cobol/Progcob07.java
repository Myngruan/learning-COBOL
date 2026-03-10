package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: PROGCOB07
 * 
 * Arquivo original: PROGCOB07.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob07 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NOTA1
    PIC: 9(02) */
    private int wrkNota1;
    /** Origem COBOL: WRK-NOTA2
    PIC: 9(02) */
    private int wrkNota2;
    /** Origem COBOL: WRK-MEDIA
    PIC: 9(02) */
    private int wrkMedia;

    // ========== Construtor ==========

    public Progcob07() {
        // Inicialização padrão
        this.wrkNota1 = 0;
        this.wrkNota2 = 0;
        this.wrkMedia = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        System.out.println('MEDIA: ' WRK-MEDIA);
                return; // STOP RUN
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcob07().endIf();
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

    public int getWrkMedia() {
        return this.wrkMedia;
    }
    
    public void setWrkMedia(int wrkMedia) {
        this.wrkMedia = wrkMedia;
    }

}