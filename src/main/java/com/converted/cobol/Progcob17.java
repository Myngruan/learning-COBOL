package com.converted.cobol;

import java.time.LocalDate;

/**
 * Convertido do programa COBOL: PROGCOB17
 * AUTOR: LUCAS LRM
 * DATA: 01/12/2020
 * OBJETIVO: RECEBER E IMPRIMIR A DATA DO SISTEMA
 * UTILIZAR: VARIAVEL TIPO TABELA - REDEFINES
 * @author auto-converted
 */
public class Progcob17 {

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

    // Mapeia 01 WRK-MESES REDEFINES WRK-MESES-EXTENSO.
    // A estrutura WRK-MESES-EXTENSO com FILLERs serve como inicialização de dados
    // para a tabela WRK-MES. Em Java, isso é representado por um array inicializado.
    // 02 WRK-MES PIC X(3) OCCURS 12 TIMES.
    private final String[] wrkMes = {
        "JAN", "FEV", "MAR", "ABR", "MAI", "JUN",
        "JUL", "AGO", "SET", "OUT", "NOV", "DEZ"
    };

    // Mapeia 01 WRK-DATASYS.
    private WrkDatasys wrkDatasys = new WrkDatasys();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal do programa, equivalente à PROCEDURE DIVISION.
     */
    public void run() {
        // COBOL: ACCEPT WRK-DATASYS FROM DATE YYYYMMDD.
        LocalDate today = LocalDate.now();
        wrkDatasys.anosys = today.getYear();
        wrkDatasys.messys = today.getMonthValue(); // Retorna 1-12, compatível com a lógica COBOL
        wrkDatasys.diasys = today.getDayOfMonth();

        // COBOL: DISPLAY 'DATA ' DIASYS ' DE ' WRK-MES(MESSYS) ' DE ' ANOSYS.
        // O acesso ao array em COBOL é 1-based, então subtraímos 1 para o índice 0-based do Java.
        String monthAbbreviation = wrkMes[wrkDatasys.messys - 1];
        
        // Usamos printf para formatar os números com zeros à esquerda,
        // replicando o comportamento do DISPLAY com PIC 9(02) e 9(04).
        System.out.printf("DATA %02d DE %s DE %04d%n",
            wrkDatasys.diasys,
            monthAbbreviation,
            wrkDatasys.anosys);
            
        // COBOL: STOP RUN.
        // O método run() termina, finalizando a execução do programa.
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob17().run();
    }
}