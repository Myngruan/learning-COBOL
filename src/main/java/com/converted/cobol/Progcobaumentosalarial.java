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
     * Corresponde a 01 WRK-DATASISTEMA.
     */
    private static class WrkDatasistema {
        int wrkDataano;
        int wrkDatames;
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
    
    // 01 WRK-DATASISTEMA.
    private final WrkDatasistema wrkDatasistema = new WrkDatasistema();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa COBOL.
     */
    public void run() {
        // O Scanner é usado para ler a entrada do usuário, equivalente ao ACCEPT.
        // O try-with-resources garante que o Scanner seja fechado corretamente.
        try (Scanner scanner = new Scanner(System.in)) {
            
            // COBOL: ACCEPT WRK-DATASISTEMA FROM DATE YYYYMMDD.
            LocalDate today = LocalDate.now();
            wrkDatasistema.wrkDataano = today.getYear();
            wrkDatasistema.wrkDatames = today.getMonthValue();
            wrkDatasistema.wrkDatadia = today.getDayOfMonth();

            // COBOL: DISPLAY 'NOME DO FUNCIONARIO '.
            // COBOL: ACCEPT WRK-NOME.
            System.out.print("NOME DO FUNCIONARIO ");
            wrkNome = scanner.nextLine();

            // COBOL: DISPLAY 'ANO DE ENTRADA NA EMPRESA '.
            // COBOL: ACCEPT WRK-ANOENTRADA.
            System.out.print("ANO DE ENTRADA NA EMPRESA ");
            // Lendo como String e convertendo para int para maior robustez.
            wrkAnoentrada = Integer.parseInt(scanner.nextLine());

            // COBOL: DISPLAY 'SALARIO ATUAL '
            // COBOL: ACCEPT WRK-SALARIO.
            System.out.print("SALARIO ATUAL ");
            String salarioInput = scanner.nextLine();
            // COBOL: DECIMAL-POINT IS COMMA. O Java espera um ponto.
            // Substituímos a vírgula por ponto antes de criar o BigDecimal.
            String salarioFormatted = salarioInput.replace(',', '.');
            wrkSalario = new BigDecimal(salarioFormatted);

            // COBOL: COMPUTE WRK-TEMPOCASA = WRK-DATAANO - WRK-ANOENTRADA.
            wrkTempocasa = wrkDatasistema.wrkDataano - wrkAnoentrada;
            
            // COBOL: DISPLAY 'TEMPO DE CASA ' WRK-TEMPOCASA ' ANO(S)'.
            System.out.println("TEMPO DE CASA " + wrkTempocasa + " ANO(S)");

            // COBOL: EVALUATE WRK-TEMPOCASA ... END-EVALUATE.
            // A estrutura EVALUATE é convertida para uma cadeia if-else if.
            if (wrkTempocasa <= 1) { // WHEN 0 THRU 1
                // COMPUTE WRK-AUMENTO = 0
                wrkAumento = BigDecimal.ZERO;
            } else if (wrkTempocasa <= 5) { // WHEN 2 THRU 5
                // COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,05
                wrkAumento = wrkSalario.multiply(new BigDecimal("0.05"));
            } else if (wrkTempocasa <= 15) { // WHEN 6 THRU 15
                // COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,10
                wrkAumento = wrkSalario.multiply(new BigDecimal("0.10"));
            } else { // WHEN OTHER
                // COMPUTE WRK-AUMENTO = WRK-SALARIO * 0,15
                wrkAumento = wrkSalario.multiply(new BigDecimal("0.15"));
            }
            
            // Garante que o resultado tenha a escala correta (2 casas decimais)
            // como definido em PIC 9(03)V99.
            wrkAumento = wrkAumento.setScale(2, RoundingMode.HALF_UP);

            // COBOL: DISPLAY 'AUMENTO SALARIO DE  ' WRK-AUMENTO.
            // Formatando a saída para usar vírgula como separador decimal,
            // para emular o comportamento do COBOL com DECIMAL-POINT IS COMMA.
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
            DecimalFormat df = new DecimalFormat("#,##0.00", symbols);
            System.out.println("AUMENTO SALARIO DE  " + df.format(wrkAumento));
            
            // COBOL: STOP RUN.
            // O método run() termina, finalizando a execução do programa.
        } catch (NumberFormatException e) {
            System.err.println("Erro: Entrada numérica inválida. " + e.getMessage());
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