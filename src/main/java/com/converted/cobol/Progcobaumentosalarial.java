package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBAUMENTOSALARIAL
 * @author auto-converted
 */
public class Progcobaumentosalarial {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-NOME           PIC X(30)      VALUE SPACES.
    private String wrkNome = "";
    
    // 77 WRK-ANOENTRADA     PIC 9(04)      VALUE ZEROS.
    private int wrkAnoentrada = 0;
    
    // 77 WRK-SALARIO        PIC 9(06)V99   VALUE ZEROS.
    private BigDecimal wrkSalario = BigDecimal.ZERO;
    
    // 77 WRK-AUMENTO        PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkAumento = BigDecimal.ZERO;
    
    // 77 WRK-TEMPOCASA      PIC 9(02)      VALUE ZEROS.
    private int wrkTempocasa = 0;
    
    // 01 WRK-DATASISTEMA.
    private WrkDatasistema wrkDatasistema = new WrkDatasistema();

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    
    /**
     * Estrutura de dados para WRK-DATASISTEMA.
     */
    static class WrkDatasistema {
        // 02 WRK-DATAANO PIC 9(04).
        int wrkDataano;
        // 02 WRK-DATAMES PIC 9(02).
        int wrkDatames;
        // 02 WRK-DATADIA PIC 9(02).
        int wrkDatadia;
    }

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        // Usando try-with-resources para garantir que o Scanner seja fechado.
        // Locale "pt-BR" é usado para interpretar a vírgula como separador decimal,
        // conforme "DECIMAL-POINT IS COMMA." no COBOL.
        try (Scanner scanner = new Scanner(System.in).useLocale(new Locale("pt", "BR"))) {
            
            // COBOL: ACCEPT WRK-DATASISTEMA FROM DATE YYYYMMDD.
            LocalDate hoje = LocalDate.now();
            wrkDatasistema.wrkDataano = hoje.getYear();
            wrkDatasistema.wrkDatames = hoje.getMonthValue();
            wrkDatasistema.wrkDatadia = hoje.getDayOfMonth();

            // COBOL: DISPLAY 'NOME DO FUNCIONARIO '.
            //        ACCEPT WRK-NOME.
            System.out.print("NOME DO FUNCIONARIO ");
            wrkNome = scanner.nextLine();

            // COBOL: DISPLAY 'ANO DE ENTRADA NA EMPRESA '.
            //        ACCEPT WRK-ANOENTRADA.
            System.out.print("ANO DE ENTRADA NA EMPRESA ");
            wrkAnoentrada = scanner.nextInt();

            // COBOL: DISPLAY 'SALARIO ATUAL '
            //        ACCEPT WRK-SALARIO.
            System.out.print("SALARIO ATUAL ");
            wrkSalario = scanner.nextBigDecimal();
            // Garante a escala correta (2 casas decimais) para o salário lido
            wrkSalario = wrkSalario.setScale(2, RoundingMode.HALF_UP);

            // COBOL: COMPUTE WRK-TEMPOCASA = WRK-DATAANO - WRK-ANOENTRADA.
            wrkTempocasa = wrkDatasistema.wrkDataano - wrkAnoentrada;
            
            // COBOL: DISPLAY 'TEMPO DE CASA ' WRK-TEMPOCASA ' ANO(S)'.
            System.out.println("TEMPO DE CASA " + wrkTempocasa + " ANO(S)");

            // COBOL: EVALUATE WRK-TEMPOCASA ... END-EVALUATE.
            if (wrkTempocasa >= 0 && wrkTempocasa <= 1) {
                // WHEN 0 THRU 1
                // COMPUTE WRK-AUMENTO = 0
                wrkAumento = BigDecimal.ZERO;
            } else if (wrkTempocasa >= 2 && wrkTempocasa <= 5) {
                // WHEN 2 THRU 5
                // COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,05
                wrkAumento = wrkSalario.multiply(new BigDecimal("0.05"));
            } else if (wrkTempocasa >= 6 && wrkTempocasa <= 15) {
                // WHEN 6 THRU 15
                // COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,10
                wrkAumento = wrkSalario.multiply(new BigDecimal("0.10"));
            } else {
                // WHEN OTHER
                // COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,15
                wrkAumento = wrkSalario.multiply(new BigDecimal("0.15"));
            }

            // Garante que o resultado do aumento tenha a escala correta
            wrkAumento = wrkAumento.setScale(2, RoundingMode.HALF_UP);

            // Formata a saída para usar vírgula como separador decimal
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
            DecimalFormat df = new DecimalFormat("0.00", symbols);

            // COBOL: DISPLAY 'AUMENTO SALARIO DE  ' WRK-AUMENTO.
            System.out.println("AUMENTO SALARIO DE  " + df.format(wrkAumento));
            
            // COBOL: STOP RUN.
            // O método termina aqui, equivalente ao STOP RUN.
        } catch (Exception e) {
            System.err.println("Ocorreu um erro durante a execução: " + e.getMessage());
            // Em caso de erro, o programa termina com status de erro.
            System.exit(1);
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobaumentosalarial().run();
    }
}