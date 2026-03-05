package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBINVESTIMENTOFINANCEIRO
 * <p>
 * OBJETIVO: MONTAR UM PROGRAMA QUE SIMULE UM INVESTIMENTO FINANCEIRO
 * DESCRICAO: VALOR INICIAL DE INVESTIMENTO, PERIODO (NUMERO DE MESES) 
 * E TAXAS DE CORRECAO MENSAL. AO FINAL, RECEBEREMOS O VALOR CORRIGIDO
 * EM TELA.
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
    
    // 77 WRK-VALOR-ED   PIC ZZZ.ZZ9,99     VALUE ZEROS.
    // Este é um campo de exibição, tratado pela formatação em Java.

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Lógica de execução principal, equivalente ao parágrafo 0001-PRINCIPAL do COBOL.
     */
    public void run() {
        try (Scanner consoleInput = new Scanner(System.in)) {
            // PERFORM 0100-INICIAR.
            iniciar(consoleInput);
            // PERFORM 0200-PROCESSAR.
            processar();
            // PERFORM 0300-FINALIZAR.
            finalizar();
        } catch (Exception e) {
            System.err.println("Erro durante a execução: " + e.getMessage());
            // Em uma aplicação real, um tratamento de erro mais robusto seria necessário.
        }
        // STOP RUN é implícito quando o método run() termina.
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Equivalente a 0100-INICIAR.
     * Lida com a entrada do usuário para os detalhes do investimento.
     * @param scanner O scanner para ler a entrada do console.
     */
    private void iniciar(Scanner scanner) {
        System.out.print("VALOR INVESTIDO ");
        // ACCEPT WRK-VALOR.
        // Lê como string para lidar com '.' e ',' como separadores decimais do usuário.
        String valorStr = scanner.nextLine().trim().replace(',', '.');
        this.wrkValor = new BigDecimal(valorStr).setScale(2, RoundingMode.HALF_UP);

        System.out.print("MESES DE APLICACAO ");
        // ACCEPT WRK-MESES.
        this.wrkMeses = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("TAXA MENSAL ");
        // ACCEPT WRK-TAXA-MES.
        this.wrkTaxaMes = Integer.parseInt(scanner.nextLine().trim());
    }

    /**
     * Equivalente a 0200-PROCESSAR.
     * Calcula os juros compostos durante o período especificado.
     */
    private void processar() {
        // PERFORM WRK-MESES TIMES
        // 		COMPUTE WRK-VALOR = WRK-VALOR * (WRK-TAXA-MES / 100 + 1)               
        // END-PERFORM.
        
        if (wrkMeses > 0) {
            BigDecimal cem = new BigDecimal("100");
            BigDecimal um = BigDecimal.ONE;
            BigDecimal taxa = new BigDecimal(wrkTaxaMes);

            // Calcula o multiplicador mensal: (taxa / 100 + 1)
            // Usando uma escala alta para a divisão para manter a precisão durante o cálculo.
            BigDecimal multiplicador = taxa.divide(cem, 10, RoundingMode.HALF_UP).add(um);

            for (int i = 0; i < wrkMeses; i++) {
                this.wrkValor = this.wrkValor.multiply(multiplicador);
            }
        }
        
        // O resultado é arredondado para a precisão da variável original (2 casas decimais).
        this.wrkValor = this.wrkValor.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Equivalente a 0300-FINALIZAR.
     * Formata e exibe o valor final calculado.
     */
    private void finalizar() {
        // MOVE WRK-VALOR TO WRK-VALOR-ED
        // O formato COBOL é ZZZ.ZZ9,99 com DECIMAL-POINT IS COMMA.
        // Isso corresponde a um formato numérico brasileiro/português.
        Locale brasil = new Locale("pt", "BR");
        // O padrão ###,##0.00 garante separadores de agrupamento e duas casas decimais.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(brasil);
        DecimalFormat df = new DecimalFormat("###,##0.00", symbols);
        
        String wrkValorEd = df.format(this.wrkValor);

        // DISPLAY 'VALOR CORRIGIDO ' WRK-VALOR-ED.
        System.out.println("VALOR CORRIGIDO " + wrkValorEd);
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada para a aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobinvestimentofinanceiro().run();
    }
}