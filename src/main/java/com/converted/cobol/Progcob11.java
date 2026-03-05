package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB11
 * @author auto-converted
 *
 * <p><strong>Análise do COBOL Original:</strong></p>
 * <ul>
 *   <li><strong>PROGCOB11:</strong> Programa interativo simples.</li>
 *   <li><strong>Objetivo:</strong> Recebe largura e comprimento, calcula e exibe a área.</li>
 *   <li><strong>I/O:</strong> Usa DISPLAY para prompts e resultados, e ACCEPT para entrada do usuário.</li>
 *   <li><strong>Tipos de Dados:</strong> Utiliza números decimais (PIC 9(03)V99), indicando a necessidade de BigDecimal em Java.</li>
 *   <li><strong>Configuração:</strong> DECIMAL-POINT IS COMMA, o que exige tratamento especial na leitura e formatação de números em Java.</li>
 * </ul>
 */
public class Progcob11 {

    // ── Campos de trabalho (WORKING-STORAGE SECTION) ──────────────────────
    // 77 WRK-LARGURA      PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkLargura = BigDecimal.ZERO;

    // 77 WRK-COMPRIMENTO  PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkComprimento = BigDecimal.ZERO;

    // 77 WRK-AREA         PIC 9(03)V99   VALUE ZEROS.
    private BigDecimal wrkArea = BigDecimal.ZERO;

    /**
     * Ponto de entrada principal que executa a lógica do programa COBOL.
     * Corresponde à PROCEDURE DIVISION.
     */
    public void run() {
        // O Scanner é usado para substituir o comando ACCEPT do COBOL.
        // O try-with-resources garante que o Scanner seja fechado corretamente.
        try (Scanner scanner = new Scanner(System.in)) {
            
            System.out.print("LARGURA: ");
            wrkLargura = acceptDecimal(scanner);

            System.out.print("COMPRIMENTO: ");
            wrkComprimento = acceptDecimal(scanner);

            // IF WRK-LARGURA > 0 AND WRK-COMPRIMENTO > 0
            if (wrkLargura.compareTo(BigDecimal.ZERO) > 0 && wrkComprimento.compareTo(BigDecimal.ZERO) > 0) {
                // COMPUTE WRK-AREA = (WRK-LARGURA * WRK-COMPRIMENTO)
                wrkArea = wrkLargura.multiply(wrkComprimento);

                System.out.println("---------------");
                // A formatação do número garante a compatibilidade com a cláusula PIC e DECIMAL-POINT IS COMMA.
                System.out.println("AREA: " + formatDecimal(wrkArea));
            } else {
                System.out.println("FALTA INFORMAR ALGO");
            }
        } catch (Exception e) {
            System.err.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
        // STOP RUN é implícito ao final do método.
    }

    /**
     * Simula o comando ACCEPT do COBOL para um campo numérico com ponto decimal implícito.
     * Trata a entrada de dados com vírgula como separador decimal, conforme 'DECIMAL-POINT IS COMMA'.
     * @param scanner O objeto Scanner para ler a entrada do console.
     * @return Um BigDecimal com o valor lido, com escala de 2 casas decimais.
     */
    private BigDecimal acceptDecimal(Scanner scanner) {
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        // Substitui a vírgula pelo ponto para que o construtor do BigDecimal possa interpretar o número.
        String parsableInput = input.replace(',', '.');
        
        try {
            // Cria o BigDecimal e define a escala para 2, conforme PIC V99.
            return new BigDecimal(parsableInput).setScale(2, RoundingMode.HALF_UP);
        } catch (NumberFormatException e) {
            System.err.println("Entrada inválida '" + input + "'. Assumindo valor zero.");
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
    }

    /**
     * Formata um BigDecimal para exibição, simulando a cláusula PIC 9(03)V99
     * e a configuração 'DECIMAL-POINT IS COMMA'.
     * @param value O valor BigDecimal a ser formatado.
     * @return Uma String formatada (ex: 123,45).
     */
    private String formatDecimal(BigDecimal value) {
        // Garante que o valor tenha a escala correta antes de formatar.
        BigDecimal scaledValue = value.setScale(2, RoundingMode.HALF_UP);

        // Configura o formatador para usar vírgula como separador decimal (padrão pt-BR).
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        
        // O formato "000.00" garante 3 dígitos na parte inteira e 2 na fracionária.
        DecimalFormat df = new DecimalFormat("000.00", symbols);
        
        return df.format(scaledValue);
    }

    /**
     * Método main para inicializar e executar a aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob11().run();
    }
}