package com.converted.cobol;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Convertido do programa COBOL: PROGCOB03
 * 
 * <p><strong>OBJETIVO:</strong> RECEBER E IMPRIMIR A DATA DO SISTEMA
 * UTILIZAR VARIAVEIS NIVEL 01.02... (ESTRUTURADA)
 * 
 * @author auto-converted (original: LUCAS LRM)
 */
public class Progcob03 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * Estrutura de dados para a data do sistema.
     * COBOL: 01 WRK-DATA.
     */
    private WrkData wrkData = new WrkData();

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Mapeia a estrutura COBOL '01 WRK-DATA'.
     */
    static class WrkData {
        /**
         * COBOL: 02 WRK-ANO PIC 9(04) VALUE ZEROS.
         */
        int wrkAno = 0;

        /**
         * COBOL: 02 WRK-MES PIC 9(02) VALUE ZEROS.
         */
        int wrkMes = 0;

        /**
         * COBOL: 02 WRK-DIA PIC 9(02) VALUE ZEROS.
         */
        int wrkDia = 0;
    }

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        // COBOL: PROCEDURE DIVISION.
        
        // COBOL: ACCEPT WRK-DATA FROM DATE YYYYMMDD.
        // Obtém a data atual do sistema.
        LocalDate currentDate = LocalDate.now();
        wrkData.wrkAno = currentDate.getYear();
        wrkData.wrkMes = currentDate.getMonthValue();
        wrkData.wrkDia = currentDate.getDayOfMonth();

        // COBOL: DISPLAY 'DATA ' WRK-DIA ' DE ' WRK-MES ' DE ' WRK-ANO.
        // Formata a saída para garantir dois dígitos para dia e mês,
        // o que é implícito no PIC 9(02) do COBOL.
        System.out.printf("DATA %02d DE %02d DE %d%n", 
            wrkData.wrkDia, 
            wrkData.wrkMes, 
            wrkData.wrkAno);

        // COBOL: STOP RUN.
        // A execução do método termina aqui, equivalente ao STOP RUN.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob03().run();
    }
}