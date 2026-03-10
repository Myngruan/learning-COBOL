package com.converted.cobol;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Convertido do programa COBOL: PROGCOB17
 * OBJETIVO: RECEBER E IMPRIMIR A DATA DO SISTEMA
 * UTILIZAR: VARIAVEL TIPO TABELA - REDEFINES
 * @author auto-converted
 */
public class Progcob17 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────

    /**
     * COBOL:
     * 01 WRK-MESES-EXTENSO.
     *    03 FILLER PIC X(03) VALUE 'JAN'.
     *    ...
     * 01 WRK-MESES REDEFINES WRK-MESES-EXTENSO.
     *    02 WRK-MES PIC X(3) OCCURS 12 TIMES.
     *
     * A estrutura REDEFINES é usada aqui para inicializar uma tabela.
     * A tradução idiomática em Java é um array de String inicializado diretamente.
     */
    private final String[] wrkMes = {
        "JAN", "FEV", "MAR", "ABR", "MAI", "JUN",
        "JUL", "AGO", "SET", "OUT", "NOV", "DEZ"
    };

    /**
     * COBOL:
     * 01 WRK-DATASYS.
     *    02 ANOSYS 	PIC 9(04)  VALUE ZEROS.
     *    02 MESSYS 	PIC 9(02)  VALUE ZEROS.
     *    02 DIASYS 	PIC 9(02)  VALUE ZEROS.
     */
    private WrkDatasys wrkDatasys = new WrkDatasys();

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    static class WrkDatasys {
        int anosys = 0;
        int messys = 0;
        int diasys = 0;
    }

    // ── Ponto de entrada e lógica principal ────────────────────────────────
    
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        // COBOL: ACCEPT WRK-DATASYS FROM DATE YYYYMMDD.
        // Em Java, obtemos a data atual usando a API java.time.
        LocalDate today = LocalDate.now();
        
        wrkDatasys.anosys = today.getYear();
        wrkDatasys.messys = today.getMonthValue(); // Retorna 1 para Janeiro, 12 para Dezembro
        wrkDatasys.diasys = today.getDayOfMonth();

        // COBOL: DISPLAY 'DATA ' DIASYS ' DE ' WRK-MES(MESSYS) ' DE ' ANOSYS.
        // Arrays em Java são 0-based, então subtraímos 1 do mês.
        // Ex: Mês 1 (Janeiro) corresponde ao índice 0.
        if (wrkDatasys.messys >= 1 && wrkDatasys.messys <= 12) {
            String mesPorExtenso = wrkMes[wrkDatasys.messys - 1];
            System.out.println("DATA " + wrkDatasys.diasys + " DE " + mesPorExtenso + " DE " + wrkDatasys.anosys);
        } else {
            // Tratamento de erro para um valor de mês inválido, embora improvável com LocalDate.
            System.err.println("Mês inválido recebido do sistema: " + wrkDatasys.messys);
        }
        
        // COBOL: STOP RUN.
        // O método run() termina, e o programa encerra.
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