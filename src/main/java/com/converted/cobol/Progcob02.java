package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: PROGCOB02
 * 
 * Arquivo original: PROGCOB02.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob02 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NOME
    PIC: X(20) */
    private String wrkNome;

    // ========== Construtor ==========

    public Progcob02() {
        // Inicialização padrão
        this.wrkNome = "";
    }

    // ========== Getters e Setters ==========

    public String getWrkNome() {
        return this.wrkNome;
    }
    
    public void setWrkNome(String wrkNome) {
        this.wrkNome = wrkNome;
    }

}