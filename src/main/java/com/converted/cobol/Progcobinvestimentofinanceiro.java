package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBINVESTIMENTOFINANCEIRO
 * 
 * <p><strong>OBJETIVO:</strong> MONTAR UM PROGRAMA QUE SIMULE UM INVESTIMENTO FINANCEIRO</p>
 * <p><strong>DESCRICAO:</strong> VALOR INICIAL DE INVESTIMENTO, PERIODO (NUMERO DE MESES) 
 * E TAXAS DE CORRECAO MENSAL. AO FINAL, RECEBEREMOS O VALOR CORRIGIDO
 * EM TELA.</p>
 * 
 * @author auto-converted
 */
public class Progcobinvestimentofinanceiro {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    // 77 WRK-VALOR      PIC 9(06)V99       VALUE ZEROS.
    private BigDecimal wrkValor = BigDecimal.ZERO;

    // 77 WRK-MESES      PIC 9(03)          VALUE ZEROS.
    private int wrkMeses = 0;

    // 77 WRK-TAXA-MES   PIC 9(02)          VALUE ZEROS.
    private int wrkTaxaMes = 0;

    // ── Helpers para I/O e formatação ─────────────────────────────────────
    
    private final Scanner scanner;
    private final DecimalFormat outputFormatter;

    /**
     * Construtor da classe.
     * Inicializa o Scanner para entrada de dados e o DecimalFormat para saída,
     * respeitando a cláusula COBOL "DECIMAL-POINT IS COMMA".
     */
    public Progcobinvestimentofinanceiro() {
        this.scanner = new Scanner(System.in);
        
        // Configura o formatador para o padrão brasileiro (ponto como milhar, vírgula como decimal)
        // para corresponder a PIC ZZZ.ZZ9,99
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        this.outputFormatter = new DecimalFormat("###,##0.00", symbols);
    }

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal que executa a lógica do programa COBOL.
     * Corresponde ao parágrafo 0001-PRINCIPAL.
     */
    public void run() {
        try {
            // PERFORM 0100-INICIAR.
            iniciar();
            // PERFORM 0200-PROCESSAR.
            processar();
            // PERFORM 0300-FINALIZAR.
            finalizar();
        } finally {
            // Garante que o scanner seja fechado ao final da execução.
            if (scanner != null) {
                scanner.close();
            }
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo 0100-INICIAR.
     * Coleta os dados de entrada do usuário via console.
     */
    private void iniciar() {
        // DISPLAY 'VALOR INVESTIDO '.
        System.out.print("VALOR INVESTIDO ");
        // ACCEPT WRK-VALOR.
        try {
            String valorInput = scanner.nextLine();
            // Trata a entrada com vírgula decimal, removendo pontos de milhar.
            String parsableValor = valorInput.replace(".", "").replace(",", ".");
            wrkValor = new BigDecimal(parsableValor).setScale(2, RoundingMode.HALF_UP);
        } catch (Exception e) {
            System.err.println("Entrada de valor inválida. Usando 0,00.");
            wrkValor = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        // DISPLAY 'MESES DE APLICACAO '
        System.out.print("MESES DE APLICACAO ");
        // ACCEPT WRK-MESES.
        try {
            wrkMeses = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Entrada de meses inválida. Usando 0.");
            wrkMeses = 0;
        }

        // DISPLAY 'TAXA MENSAL '
        System.out.print("TAXA MENSAL ");
        // ACCEPT WRK-TAXA-MES.
        try {
            wrkTaxaMes = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Entrada de taxa inválida. Usando 0.");
            wrkTaxaMes = 0;
        }
    }

    /**
     * Corresponde ao parágrafo 0200-PROCESSAR.
     * Realiza o cálculo de juros compostos sobre o valor investido.
     */
    private void processar() {
        // PERFORM WRK-MESES TIMES
        if (wrkMeses > 0 && wrkTaxaMes > 0) {
            // Prepara o fator multiplicador para o cálculo de juros
            // (WRK-TAXA-MES / 100 + 1)
            BigDecimal taxaDecimal = new BigDecimal(wrkTaxaMes)
                .divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP);
            BigDecimal fatorMultiplicador = BigDecimal.ONE.add(taxaDecimal);

            for (int i = 0; i < wrkMeses; i++) {
                // COMPUTE WRK-VALOR = WRK-VALOR * (fator)
                wrkValor = wrkValor.multiply(fatorMultiplicador);
            }
        }
        
        // Arredonda o valor final para 2 casas decimais, padrão para moeda.
        wrkValor = wrkValor.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Corresponde ao parágrafo 0300-FINALIZAR.
     * Formata e exibe o resultado final.
     */
    private void finalizar() {
        // MOVE WRK-VALOR TO WRK-VALOR-ED
        String valorCorrigidoFormatado = outputFormatter.format(wrkValor);

        // DISPLAY 'VALOR CORRIGIDO ' WRK-VALOR-ED.
        System.out.println("VALOR CORRIGIDO " + valorCorrigidoFormatado);

        // STOP RUN.
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método main para iniciar a execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobinvestimentofinanceiro().run();
    }
}