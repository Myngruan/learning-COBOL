package com.converted.cobol;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Convertido do programa COBOL: PROGCOB03
 * <p>
 * OBJETIVO: RECEBER E IMPRIMIR A DATA DO SISTEMA
 * UTILIZAR VARIAVEIS NIVEL 01.02... (ESTRUTURADA)
 *
 * @author auto-converted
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
    public void run() {
        // PROCEDURE DIVISION.
        procedureDivision();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Contém a lógica principal da PROCEDURE DIVISION.
     */
    private void procedureDivision() {
        // ACCEPT WRK-DATA FROM DATE YYYYMMDD.
        // Em Java, obtemos a data atual e atribuímos os componentes à estrutura.
        LocalDate today = LocalDate.now();
        wrkData.wrkAno = today.getYear();
        wrkData.wrkMes = today.getMonthValue();
        wrkData.wrkDia = today.getDayOfMonth();

        // DISPLAY 'DATA ' WRK-DIA ' DE ' WRK-MES ' DE ' WRK-ANO.
        // Usamos printf para formatar a saída de forma similar ao COBOL.
        // O formato %02d garante o zero à esquerda para dia e mês, se necessário.
        System.out.printf("DATA %02d DE %02d DE %d%n", wrkData.wrkDia, wrkData.wrkMes, wrkData.wrkAno);

        // STOP RUN.
        // A execução termina ao final deste método.
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcob03().run();
    }
}