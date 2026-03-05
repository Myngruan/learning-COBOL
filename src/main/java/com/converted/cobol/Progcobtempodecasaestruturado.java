package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBTEMPODECASAESTRUTURADO
 * @author auto-converted
 */
public class Progcobtempodecasaestruturado {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    
    /**
     * Mapeia o grupo 01 WRK-DATASISTEMA.
     */
    static class WrkDatasistema {
        int wrkAno = 0;
        int wrkMes = 0;
        int wrkDia = 0;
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
    private WrkDatasistema wrkDatasistema = new WrkDatasistema();

    // ── Utilitários de I/O e Formatação ───────────────────────────────────
    
    private Scanner scanner;
    private DecimalFormat decimalFormat;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa, análogo ao parágrafo 0000-PRINCIPAL.
     */
    public void run() {
        // Configura o Scanner para usar a localidade pt-BR, que utiliza vírgula
        // como separador decimal, conforme 'DECIMAL-POINT IS COMMA'.
        Locale localePtBr = new Locale("pt", "BR");
        scanner = new Scanner(System.in).useLocale(localePtBr);

        // Configura o formatador para exibir números com vírgula decimal.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(localePtBr);
        decimalFormat = new DecimalFormat("#,##0.00", symbols);

        try {
            // COBOL: PERFORM 0100-INICIAR.
            iniciar();
            // COBOL: PERFORM 0200-PROCESSAR.
            processar();
            // COBOL: PERFORM 0300-FINALIZAR.
            finalizar();
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
        // COBOL: STOP RUN.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Lógica do parágrafo 0100-INICIAR.
     * Coleta a data do sistema e os dados de entrada do usuário.
     */
    private void iniciar() {
        // COBOL: ACCEPT WRK-DATASISTEMA FROM DATE YYYYMMDD.
        LocalDate hoje = LocalDate.now();
        wrkDatasistema.wrkAno = hoje.getYear();
        wrkDatasistema.wrkMes = hoje.getMonthValue();
        wrkDatasistema.wrkDia = hoje.getDayOfMonth();

        System.out.println("==========================================");
        System.out.printf("DATA ATUAL: %02d/%02d/%04d%n", wrkDatasistema.wrkDia, wrkDatasistema.wrkMes, wrkDatasistema.wrkAno);
        System.out.println("==========================================");
        
        // COBOL: DISPLAY 'NOME DO FUNCIONARIO: '. ACCEPT WRK-NOME.
        System.out.print("NOME DO FUNCIONARIO: ");
        wrkNome = scanner.nextLine();

        // COBOL: DISPLAY 'ANO DE ENTRADA NA EMPRESA '. ACCEPT WRK-ANOENTRADA.
        System.out.print("ANO DE ENTRADA NA EMPRESA: ");
        wrkAnoentrada = scanner.nextInt();

        // COBOL: DISPLAY 'SALARIO ATUAL '. ACCEPT WRK-SALARIO.
        System.out.print("SALARIO ATUAL: ");
        wrkSalario = scanner.nextBigDecimal();
    }

    /**
     * Lógica do parágrafo 0200-PROCESSAR.
     * Calcula o tempo de casa e o respectivo aumento salarial.
     */
    private void processar() {
        // COBOL: COMPUTE WRK-TEMPOCASA = WRK-ANO - WRK-ANOENTRADA.
        wrkTempocasa = wrkDatasistema.wrkAno - wrkAnoentrada;

        // COBOL: EVALUATE WRK-TEMPOCASA ... END-EVALUATE.
        // Utilizando switch expression do Java 21 para mapear o EVALUATE.
        BigDecimal fatorAumento = switch (wrkTempocasa) {
            case 0, 1 -> new BigDecimal("0.00"); // WHEN 0 THRU 1
            case int i when i >= 2 && i <= 5 -> new BigDecimal("0.05"); // WHEN 2 THRU 5
            case int i when i >= 6 && i <= 15 -> new BigDecimal("0.10"); // WHEN 6 THRU 15
            default -> new BigDecimal("0.15"); // WHEN OTHER
        };

        // COBOL: COMPUTE WRK-AUMENTO = WRK-SALARIO * fator
        wrkAumento = wrkSalario.multiply(fatorAumento);
        
        // Garante a escala correta (2 casas decimais) para corresponder a PIC 9(03)V99
        wrkAumento = wrkAumento.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Lógica do parágrafo 0300-FINALIZAR.
     * Exibe os resultados calculados.
     */
    private void finalizar() {
        System.out.println("==========================================");
        // COBOL: DISPLAY 'TEMPO DE CASA ' WRK-TEMPOCASA ' ANO(S)'.
        System.out.println("TEMPO DE CASA " + wrkTempocasa + " ANO(S)");
        
        // COBOL: DISPLAY 'AUMENTO DE SALARIO DE ' WRK-AUMENTO.
        System.out.println("AUMENTO DE SALARIO DE " + decimalFormat.format(wrkAumento));
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobtempodecasaestruturado().run();
    }
}