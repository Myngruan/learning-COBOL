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

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    
    /**
     * Estrutura para armazenar a data do sistema.
     * COBOL: 01 WRK-DATASISTEMA.
     */
    static class WrkDatasistema {
        // 02 WRK-DATAANO PIC 9(04).
        int wrkDataano;
        // 02 WRK-DATAMES PIC 9(02).
        int wrkDatames;
        // 02 WRK-DATADIA PIC 9(02).
        int wrkDatadia;
    }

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
    
    private final WrkDatasistema wrkDatasistema = new WrkDatasistema();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal da lógica do programa.
     */
    public void run() {
        // O try-with-resources garante que o Scanner será fechado ao final.
        try (Scanner scanner = new Scanner(System.in)) {
            procedureDivision(scanner);
        }
    }

    // ── Lógica principal (PROCEDURE DIVISION) ─────────────────────────────
    
    /**
     * Contém a lógica de negócio principal convertida da PROCEDURE DIVISION.
     * @param scanner Instância para ler a entrada do console.
     */
    private void procedureDivision(Scanner scanner) {
        // COBOL: ACCEPT WRK-DATASISTEMA FROM DATE YYYYMMDD.
        LocalDate today = LocalDate.now();
        wrkDatasistema.wrkDataano = today.getYear();
        wrkDatasistema.wrkDatames = today.getMonthValue();
        wrkDatasistema.wrkDatadia = today.getDayOfMonth();

        // COBOL: DISPLAY 'NOME DO FUNCIONARIO '.
        //        ACCEPT WRK-NOME.
        System.out.print("NOME DO FUNCIONARIO ");
        wrkNome = scanner.nextLine();

        // COBOL: DISPLAY 'ANO DE ENTRADA NA EMPRESA '.
        //        ACCEPT WRK-ANOENTRADA.
        System.out.print("ANO DE ENTRADA NA EMPRESA ");
        wrkAnoentrada = Integer.parseInt(scanner.nextLine());

        // COBOL: DISPLAY 'SALARIO ATUAL '
        //        ACCEPT WRK-SALARIO.
        // A cláusula "DECIMAL-POINT IS COMMA" exige tratamento especial.
        System.out.print("SALARIO ATUAL ");
        String salarioInput = scanner.nextLine().replace(',', '.');
        // PIC 9(06)V99 -> scale 2
        wrkSalario = new BigDecimal(salarioInput).setScale(2, RoundingMode.HALF_UP);

        // COBOL: COMPUTE WRK-TEMPOCASA = WRK-DATAANO - WRK-ANOENTRADA.
        wrkTempocasa = wrkDatasistema.wrkDataano - wrkAnoentrada;

        // COBOL: DISPLAY 'TEMPO DE CASA ' WRK-TEMPOCASA ' ANO(S)'.
        System.out.println("TEMPO DE CASA " + wrkTempocasa + " ANO(S)");

        // COBOL: EVALUATE WRK-TEMPOCASA ... END-EVALUATE.
        // Convertido para uma switch expression do Java 21 para clareza e modernidade.
        wrkAumento = switch (wrkTempocasa) {
            case 0, 1 -> 
                // WHEN 0 THRU 1 -> COMPUTE WRK-AUMENTO = 0
                BigDecimal.ZERO;
            case int n when n >= 2 && n <= 5 -> 
                // WHEN 2 THRU 5 -> COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,05
                wrkSalario.multiply(new BigDecimal("0.05"));
            case int n when n >= 6 && n <= 15 -> 
                // WHEN 6 THRU 15 -> COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,10
                wrkSalario.multiply(new BigDecimal("0.10"));
            default -> 
                // WHEN OTHER -> COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,15
                wrkSalario.multiply(new BigDecimal("0.15"));
        };

        // Garante a escala correta para o resultado, conforme PIC 9(03)V99
        wrkAumento = wrkAumento.setScale(2, RoundingMode.HALF_UP);

        // COBOL: DISPLAY 'AUMENTO SALARIO DE  ' WRK-AUMENTO.
        // A formatação respeita a cláusula "DECIMAL-POINT IS COMMA".
        System.out.println("AUMENTO SALARIO DE  " + formatDecimal(wrkAumento));

        // COBOL: STOP RUN.
        // O método termina aqui, o que é equivalente ao STOP RUN.
    }

    /**
     * Formata um BigDecimal para uma String com vírgula como separador decimal,
     * respeitando a cláusula COBOL "DECIMAL-POINT IS COMMA".
     * @param value O valor BigDecimal a ser formatado.
     * @return A string formatada com vírgula decimal.
     */
    private String formatDecimal(BigDecimal value) {
        // Usar Locale.ROOT para evitar formatação de milhar indesejada.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ROOT);
        symbols.setDecimalSeparator(',');
        
        // O formato "0.00" garante duas casas decimais.
        DecimalFormat df = new DecimalFormat("0.00", symbols);
        return df.format(value);
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método main para execução da classe.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobaumentosalarial().run();
    }
}