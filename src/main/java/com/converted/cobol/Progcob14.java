package com.converted.cobol;

/**
 * Classe convertida do programa COBOL: PROGCOB14
 * 
 * Arquivo original: PROGCOB14.cob
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-10
 */
public class Progcob14 {

    // ========== Campos ==========

    /** Origem COBOL: WRK-NUMERO
    PIC: 9(02) */
    private int wrkNumero;
    /** Origem COBOL: WRK-CONTADOR
    PIC: 9(02) */
    private int wrkContador;
    /** Origem COBOL: WRK-RESUL
    PIC: 9(02) */
    private int wrkResul;

    // ========== Construtor ==========

    public Progcob14() {
        // Inicialização padrão
        this.wrkNumero = 0;
        this.wrkContador = 1;
        this.wrkResul = 0;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        // Convertido via LLM (comandos não suportados: 3)
        {
            // TODO: A classe deve gerenciar a entrada de dados (ex: um objeto Scanner).
            // A criação de um novo Scanner a cada chamada pode não ser o ideal.
            java.util.Scanner scanner = new java.util.Scanner(System.in);
        
            // Lógica de 0100-INICIALIZAR
            System.out.print("DIGITE UM NUMERO PARA REALIZAR A TABUADA: ");
            wrkNumero = scanner.nextInt();
        
            // TODO: A regra pede BigDecimal para cálculos monetários.
            // Como esta é uma tabuada de inteiros, os tipos primitivos foram mantidos.
            // Se os valores fossem monetários, a conversão seria necessária.
            
            // Lógica de 0200-PROCESSAR (PERFORM VARYING)
            for (wrkContador = 1; wrkContador <= 10; wrkContador++) {
                // COMPUTE WRK-RESUL = WRK-NUMERO * WRK-CONTADOR
                wrkResul = wrkNumero * wrkContador;
        
                // DISPLAY WRK-NUMERO ' x ' WRK-CONTADOR
                // O COBOL original não exibia o resultado, que foi adicionado para clareza.
                System.out.println(wrkNumero + " x " + wrkContador + " = " + wrkResul);
            }
        
            // Lógica de PERFORM 0300-FINALIZAR
            // TODO: Implementar a lógica correspondente ao parágrafo 0300-FINALIZAR.
            // finalizar(); // Chamada a um método hipotético.
        
            // A instrução 'STOP RUN' do COBOL finaliza o programa. Em Java, o método
            // simplesmente termina e o controle volta para quem o chamou.
        }
    }

    /**
     * Origem COBOL: END-PERFORM
     */
    public void endPerform() {
        // Convertido via LLM (comandos não suportados: 1)
        {
            // TODO: Substituir System.out.println por um framework de log (ex: SLF4J, Log4j2)
            System.out.println("==========================================");
            System.out.println("FINAL DE PROCESSAMENTO");
        }
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Progcob14().endIf();
    }

    // ========== Getters e Setters ==========

    public int getWrkNumero() {
        return this.wrkNumero;
    }
    
    public void setWrkNumero(int wrkNumero) {
        this.wrkNumero = wrkNumero;
    }

    public int getWrkContador() {
        return this.wrkContador;
    }
    
    public void setWrkContador(int wrkContador) {
        this.wrkContador = wrkContador;
    }

    public int getWrkResul() {
        return this.wrkResul;
    }
    
    public void setWrkResul(int wrkResul) {
        this.wrkResul = wrkResul;
    }

}