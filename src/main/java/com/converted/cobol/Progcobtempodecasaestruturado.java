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
     * Mapeia a estrutura 01 WRK-DATASISTEMA.
     */
    private static class WrkDatasistema {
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

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Mapeia a PROCEDURE DIVISION principal (0000-PRINCIPAL).
     */
    public void run() {
        // O Scanner é o equivalente moderno do ACCEPT interativo.
        // Usamos try-with-resources para garantir que ele seja fechado.
        try (Scanner scanner = new Scanner(System.in)) {
            iniciar(scanner);
            processar();
            finalizar();
        }
        // STOP RUN é implícito ao final do método.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Mapeia o parágrafo 0100-INICIAR.
     * Coleta a data do sistema e as entradas do usuário.
     * @param scanner Instância do Scanner para ler a entrada do console.
     */
    private void iniciar(Scanner scanner) {
        // ACCEPT WRK-DATASISTEMA FROM DATE YYYYMMDD.
        LocalDate hoje = LocalDate.now();
        wrkDatasistema.wrkAno = hoje.getYear();
        wrkDatasistema.wrkMes = hoje.getMonthValue();
        wrkDatasistema.wrkDia = hoje.getDayOfMonth();

        System.out.println("==========================================");
        // Formata a data para exibição com zeros à esquerda, se necessário.
        System.out.printf("DATA ATUAL: %02d/%02d/%04d%n", wrkDatasistema.wrkDia, wrkDatasistema.wrkMes, wrkDatasistema.wrkAno);
        System.out.println("==========================================");

        // DISPLAY 'NOME DO FUNCIONARIO: '. ACCEPT WRK-NOME.
        System.out.print("NOME DO FUNCIONARIO: ");
        wrkNome = scanner.nextLine();

        // DISPLAY 'ANO DE ENTRADA NA EMPRESA '. ACCEPT WRK-ANOENTRADA.
        System.out.println("ANO DE ENTRADA NA EMPRESA ");
        wrkAnoentrada = scanner.nextInt();
        scanner.nextLine(); // Consome o caractere de nova linha deixado pelo nextInt()

        // DISPLAY 'SALARIO ATUAL '. ACCEPT WRK-SALARIO.
        System.out.println("SALARIO ATUAL ");
        // COBOL com "DECIMAL-POINT IS COMMA" espera vírgula.
        // O código Java lê a string, substitui a vírgula por ponto para o parser do BigDecimal.
        String salarioStr = scanner.nextLine().replace('.', Character.MIN_VALUE).replace(',', '.');
        wrkSalario = new BigDecimal(salarioStr);
    }

    /**
     * Mapeia o parágrafo 0200-PROCESSAR.
     * Calcula o tempo de casa e o respectivo aumento salarial.
     */
    private void processar() {
        // COMPUTE WRK-TEMPOCASA = WRK-ANO - WRK-ANOENTRADA.
        wrkTempocasa = wrkDatasistema.wrkAno - wrkAnoentrada;

        // EVALUATE WRK-TEMPOCASA ... END-EVALUATE.
        // Convertido para uma expressão switch do Java 21, que é mais moderna e legível.
        wrkAumento = switch (wrkTempocasa) {
            case 0, 1 -> BigDecimal.ZERO;
            case int i when i >= 2 && i <= 5 -> wrkSalario.multiply(new BigDecimal("0.05"));
            case int i when i >= 6 && i <= 15 -> wrkSalario.multiply(new BigDecimal("0.10"));
            default -> wrkSalario.multiply(new BigDecimal("0.15"));
        };
    }

    /**
     * Mapeia o parágrafo 0300-FINALIZAR.
     * Exibe os resultados calculados.
     */
    private void finalizar() {
        // Para emular "DECIMAL-POINT IS COMMA" na saída, usamos um DecimalFormat.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        DecimalFormat df = new DecimalFormat("#,##0.00", symbols);

        System.out.println("==========================================");
        System.out.printf("TEMPO DE CASA %d ANO(S)%n", wrkTempocasa);
        
        // Garante que o valor do aumento tenha a escala correta (2 casas decimais) antes de formatar.
        BigDecimal aumentoFormatado = wrkAumento.setScale(2, RoundingMode.HALF_UP);
        System.out.println("AUMENTO DE SALARIO DE " + df.format(aumentoFormatado));
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada padrão para a aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobtempodecasaestruturado().run();
    }
}