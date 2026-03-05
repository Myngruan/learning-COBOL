package com.converted.cobol;

import java.time.LocalDate;

/**
 * Convertido do programa COBOL: PROGCOB16
 * @author auto-converted
 *
 * OBJETIVO: RECEBER E IMPRIMIR A DATA DO SISTEMA
 * UTILIZAR: VARIAVEL TIPO TABELA - OCCURS
 */
public class Progcob16 {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Mapeia a estrutura 01 WRK-DATASYS.
     */
    static class WrkDatasys {
        // 02 ANOSYS PIC 9(04)
        int anosys = 0;
        // 02 MESSYS PIC 9(02)
        int messys = 0;
        // 02 DIASYS PIC 9(02)
        int diasys = 0;
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────

    /**
     * Mapeia 01 WRK-MESES.
     * 03 WRK-MES PIC X(09) OCCURS 12 TIMES.
     */
    private String[] wrkMes = new String[12];

    /**
     * Instância da estrutura de dados da data.
     */
    private WrkDatasys wrkDatasys = new WrkDatasys();

    // ── Ponto de entrada e Lógica Principal ───────────────────────────────

    /**
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // COBOL: ACCEPT WRK-DATASYS FROM DATE YYYYMMDD.
        LocalDate today = LocalDate.now();
        wrkDatasys.anosys = today.getYear();
        wrkDatasys.messys = today.getMonthValue();
        wrkDatasys.diasys = today.getDayOfMonth();

        // COBOL: PERFORM 0400-MONTAMES.
        p0400Montames();

        // COBOL: DISPLAY 'DATA ' DIASYS ' DE ' WRK-MES(MESSYS) 'DE ' ANOSYS.
        // O acesso ao array em Java é 0-based (índice = mês - 1).
        // O método trim() remove espaços/tabs em branco do nome do mês.
        System.out.println("DATA " + wrkDatasys.diasys + " DE " + wrkMes[wrkDatasys.messys - 1].trim() + " DE " + wrkDatasys.anosys);

        // COBOL: STOP RUN.
        // O método termina, finalizando a execução.
    }

    // ── Parágrafos Convertidos ────────────────────────────────────────────

    /**
     * Mapeia o parágrafo 0400-MONTAMES.
     * Popula o array com os nomes dos meses.
     */
    private void p0400Montames() {
        wrkMes[0] = "JANEIRO\t";    // MOVE 'JANEIRO ' TO WRK-MES(01).
        wrkMes[1] = "FEVEIRO\t";    // MOVE 'FEVEIRO ' TO WRK-MES(02).
        wrkMes[2] = "MARCO\t";      // MOVE 'MARCO ' TO WRK-MES(03).
        wrkMes[3] = "ABRIL\t";      // MOVE 'ABRIL ' TO WRK-MES(04).
        wrkMes[4] = "MAIO\t";       // MOVE 'MAIO ' TO WRK-MES(05).
        wrkMes[5] = "JUNHO\t";      // MOVE 'JUNHO ' TO WRK-MES(06).
        wrkMes[6] = "JULHO\t";      // MOVE 'JULHO ' TO WRK-MES(07).
        wrkMes[7] = "AGOSTO\t";     // MOVE 'AGOSTO ' TO WRK-MES(08).
        wrkMes[8] = "SETEMBRO";     // MOVE 'SETEMBRO' TO WRK-MES(09).
        wrkMes[9] = "OUTUBRO\t";    // MOVE 'OUTUBRO ' TO WRK-MES(10).
        wrkMes[10] = "NOVEMBRO";    // MOVE 'NOVEMBRO' TO WRK-MES(11).
        wrkMes[11] = "DEZEMBRO";    // MOVE 'DEZEMBRO' TO WRK-MES(12).
    }

    // ── main ─────────────────────────────────────────────────────────────

    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob16().run();
    }
}