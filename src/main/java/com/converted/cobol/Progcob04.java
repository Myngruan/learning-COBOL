package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB04
 * @author auto-converted
 *
 * <p><b>COBOL Remarks:</b></p>
 * <pre>
 * AUTHOR = LUCAS  LRM
 * DATA   = 16/11/2020
 * OBJETIVO: RECEBER NOME E SALÁRIO
 * IMPRIMIR FORMATADO - USO DA VÍRGULA
 * </pre>
 */
public class Progcob04 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────

    // 77 WRK-NOME           PIC X(20) VALUE SPACES.
    private String wrkNome = "";

    // 77 WRK-SALARIO        PIC 9(06)V99 VALUE ZEROS.
    private BigDecimal wrkSalario = BigDecimal.ZERO;

    // 77 WRK-SALARIO-ED     PIC $ZZZ.ZZ9,99
    // Este é um campo de edição/formatação. Em Java, a formatação é aplicada
    // no momento da exibição, em vez de mover para uma variável separada.

    /**
     * Ponto de entrada principal que executa a lógica do programa COBOL.
     * Corresponde à PROCEDURE DIVISION.
     */
    public void run() {
        // A cláusula 'DECIMAL-POINT IS COMMA' do COBOL afeta a interpretação de
        // literais numéricos e a formatação. Em Java, isso é gerenciado
        // durante a conversão de String para número e na formatação para exibição.

        try (Scanner console = new Scanner(System.in)) {
            // ACCEPT WRK-NOME FROM CONSOLE.
            if (console.hasNextLine()) {
                wrkNome = console.nextLine();
                // A cláusula PIC X(20) implica um limite de tamanho.
                if (wrkNome.length() > 20) {
                    wrkNome = wrkNome.substring(0, 20);
                }
            }

            // ACCEPT WRK-SALARIO FROM CONSOLE.
            if (console.hasNextLine()) {
                String salarioInput = console.nextLine().trim();
                try {
                    // Para o parser do BigDecimal, o separador decimal deve ser um ponto.
                    // Como o COBOL está configurado para 'DECIMAL-POINT IS COMMA',
                    // o usuário digitará "1234,56", que precisa ser convertido para "1234.56".
                    String parsableSalario = salarioInput.replace(',', '.');
                    wrkSalario = new BigDecimal(parsableSalario);
                    // Garante a escala de 2 casas decimais, conforme PIC V99.
                    wrkSalario = wrkSalario.setScale(2, RoundingMode.HALF_UP);
                } catch (NumberFormatException e) {
                    System.err.println("Erro: Formato de salário inválido. Usando valor zero.");
                    wrkSalario = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
                }
            }

            // ************ MOSTRA DADOS
            // DISPLAY 'NOME' WRK-NOME.
            System.out.println("NOME " + wrkNome);

            // MOVE WRK-SALARIO TO WRK-SALARIO-ED.
            // Esta linha no COBOL formata o valor numérico para uma string de exibição.
            // O programa original, no entanto, não exibe esta variável formatada.
            // A operação é executada, mas o resultado não é usado.
            // Para manter a fidelidade, realizamos a formatação, embora o resultado não seja impresso.
            formatSalary(wrkSalario); // Ação realizada, mas resultado descartado.

            // DISPLAY 'SALARIO' WRK-SALARIO.
            // O programa COBOL exibe a variável numérica original, não a formatada.
            // A representação padrão de BigDecimal.toString() em Java é usada aqui.
            System.out.println("SALARIO " + wrkSalario);

            // STOP RUN.
            // A execução termina ao final deste método.
        }
    }

    /**
     * Formata o salário de acordo com a máscara COBOL 'PIC $ZZZ.ZZ9,99'
     * e a configuração 'DECIMAL-POINT IS COMMA'.
     * @param salary O valor BigDecimal a ser formatado.
     * @return Uma string formatada do salário.
     */
    private String formatSalary(BigDecimal salary) {
        // O padrão COBOL $ZZZ.ZZ9,99 se traduz para o seguinte padrão Java:
        // $: literal
        // Z: suprime zero à esquerda (corresponde a # em Java)
        // 9: mostra o dígito, mesmo que seja zero (corresponde a 0 em Java)
        // .: separador de milhar
        // ,: separador decimal (devido a DECIMAL-POINT IS COMMA)
        String pattern = "$###.##0,00";

        // Define os símbolos para usar vírgula como decimal e ponto como milhar.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));

        DecimalFormat salaryFormatter = new DecimalFormat(pattern, symbols);
        return salaryFormatter.format(salary);
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Método main para iniciar a execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob04().run();
    }
}