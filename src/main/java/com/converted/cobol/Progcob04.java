package com.converted.cobol;

import java.math.BigDecimal;

/**
 * Classe convertida do programa COBOL: PROGCOB04
 * 
 * Arquivo original: PROGCOB04.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob04 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NOME
    PIC: X(20) */
    private String wrkNome;
    /** Origem COBOL: WRK-SALARIO
    PIC: 9(06)V99 */
    private BigDecimal wrkSalario;
    /** Origem COBOL: WRK-SALARIO-ED
    PIC: $ZZZ */
    private String wrkSalarioEd;

    // ========== Construtor ==========

    public Progcob04() {
        // Inicialização padrão
        this.wrkNome = "";
        this.wrkSalario = BigDecimal.ZERO;
    }

    // ========== Getters e Setters ==========

    public String getWrkNome() {
        return this.wrkNome;
    }
    
    public void setWrkNome(String wrkNome) {
        this.wrkNome = wrkNome;
    }

    public BigDecimal getWrkSalario() {
        return this.wrkSalario;
    }
    
    public void setWrkSalario(BigDecimal wrkSalario) {
        this.wrkSalario = wrkSalario;
    }

    public String getWrkSalarioEd() {
        return this.wrkSalarioEd;
    }
    
    public void setWrkSalarioEd(String wrkSalarioEd) {
        this.wrkSalarioEd = wrkSalarioEd;
    }

}