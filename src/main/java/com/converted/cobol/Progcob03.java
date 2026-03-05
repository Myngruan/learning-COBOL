package com.converted.cobol;

import java.time.LocalDate;

/**
 * Convertido do programa COBOL: PROGCOB03
 * @author auto-converted
 *
 * OBJETIVO: RECEBER E IMPRIMIR A DATA DO SISTEMA
 * UTILIZAR VARIAVEIS NIVEL 01.02... (ESTRUTURADA)
 */
public class Progcob03 {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    
    /**
     * Estrutura de dados para WRK-DATA.
     */
    static class WrkData {
        // 02 WRK-ANO PIC 9(04) VALUE ZEROS.
        int wrkAno = 0;
        
        // 02 WRK-MES PIC 9(02) VALUE ZEROS.
        int wrkMes = 0;
        
        // 02 WRK-DIA PIC 9(02) VALUE ZEROS.
        int wrkDia = 0;
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    private WrkData wrkData = new WrkData();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Lógica principal do programa, convertida da PROCEDURE DIVISION.
     */
    public void run() {
        // COBOL: ACCEPT WRK-DATA FROM DATE YYYYMMDD.
        // Em Java, obtemos a data atual e atribuímos os componentes à estrutura.
        LocalDate hoje = LocalDate.now();
        wrkData.wrkAno = hoje.getYear();
        wrkData.wrkMes = hoje.getMonthValue();
        wrkData.wrkDia = hoje.getDayOfMonth();

        // COBOL: DISPLAY 'DATA ' WRK-DIA ' DE ' WRK-MES ' DE ' WRK-ANO.
        // Usamos System.out.println para exibir a data formatada.
        // O uso de String.format garante a formatação com zeros à esquerda, se necessário.
        System.out.printf("DATA %02d DE %02d DE %04d%n", wrkData.wrkDia, wrkData.wrkMes, wrkData.wrkAno);

        // COBOL: STOP RUN.
        // O método run() termina, finalizando a execução do programa.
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