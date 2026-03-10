package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: MENU02
 * 
 * Arquivo original: MENU02.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Menu02 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-OPCAO
    PIC: X(1) */
    private String wrkOpcao;
    /** Origem COBOL: WRK-TITULO
    PIC: X(20) */
    private String wrkTitulo;
    /** Origem COBOL: TELA */
    private Object tela;
    /** Origem COBOL: LIMPA-TELA */
    private Object limpaTela;
    /** Origem COBOL: BLANK */
    private Object blank;
    /** Origem COBOL: LINE
    PIC: X(20) */
    private String line;
    /** Origem COBOL: MENU */
    private Object menu;
    /** Origem COBOL: LINE */
    private Object line2;
    /** Origem COBOL: LINE */
    private Object line3;
    /** Origem COBOL: LINE */
    private Object line4;
    /** Origem COBOL: LINE */
    private Object line5;
    /** Origem COBOL: LINE */
    private Object line6;
    /** Origem COBOL: LINE */
    private Object line7;
    /** Origem COBOL: LINE */
    private Object line8;
    /** Origem COBOL: LINE */
    private Object line9;

    // ========== Construtor ==========

    public Menu02() {
        // Inicialização padrão
        this.line = "1";
        this.line2 = 2;
        this.line3 = 3;
        this.line4 = 4;
        this.line5 = 5;
        this.line6 = "X";
        this.line7 = "OPCAO:";
    }

    // ========== Getters e Setters ==========

    public String getWrkOpcao() {
        return this.wrkOpcao;
    }
    
    public void setWrkOpcao(String wrkOpcao) {
        this.wrkOpcao = wrkOpcao;