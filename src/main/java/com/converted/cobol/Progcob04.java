package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOB04
 * <p>
 * OBJETIVO: RECEBER NOME E SALÁRIO E IMPRIMIR FORMATADO.
 * Esta conversão simula a leitura de dados do console e a formatação
 * numérica conforme as regras do COBOL, incluindo a cláusula
 * DECIMAL-POINT IS COMMA.
 *
 * @author auto-converted
 */
public class Progcob04 {

    // ── Campos de trabalho (WORKING-STORAGE SECTION) ──────────────────────

    /**
     * COBOL: 77 WRK-NOME PIC X(20) VALUE SPACES.
     */
    private String wrkNome = "";

    /**
     * COBOL: 77 WRK-SALARIO PIC 9(06)V99 VALUE ZEROS.
     * Usamos BigDecimal para representar valores monetários com precisão.
     * A escala é definida como 2 para corresponder a V99.
     */
    private BigDecimal wrkSalario = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    /**
     * COBOL: 77 WRK-SALARIO-ED PIC $ZZZ.ZZ9,99
     * Este campo é para a representação formatada do salário.
     */
    private String wrkSalarioEd = "";

    /**
     * Ponto de entrada principal da lógica do programa.
     * Corresponde à PROCEDURE DIVISION do COBOL.
     */
    public void run() {
        // Usamos um Scanner para ler da entrada padrão, simulando 'ACCEPT FROM CONSOLE'.
        try (Scanner console = new Scanner(System.in)) {

            // COBOL: ACCEPT WRK-NOME FROM CONSOLE.
            // Lê uma linha de texto para o nome.
            if (console.hasNextLine()) {
                this.wrkNome = console.nextLine();
            }

            // COBOL: ACCEPT WRK-SALARIO FROM CONSOLE.
            // Lê a próxima linha para o salário.
            if (console.hasNextLine()) {
                String salaryInput = console.nextLine().trim();
                try {
                    // A cláusula 'DECIMAL-POINT IS COMMA' significa que a entrada usa ','
                    // como separador decimal. Java BigDecimal espera '.'.
                    String normalizedSalary = salaryInput.replace(',', '.');
                    this.wrkSalario = new BigDecimal(normalizedSalary);
                } catch (NumberFormatException e) {
                    // Se a entrada não for um número válido, o COBOL pode ter um
                    // comportamento indefinido ou de erro. Atribuir zero é uma
                    // abordagem segura.
                    System.err.println("Aviso: Formato de salário inválido. Usando 0.");
                    this.wrkSalario = BigDecimal.ZERO;
                }
            }
            
            // Garante que a escala do BigDecimal corresponda a PIC 9(06)V99.
            this.wrkSalario = this.wrkSalario.setScale(2, RoundingMode.HALF_UP);

            //************ MOSTRA DADOS
            // COBOL: DISPLAY 'NOME' WRK-NOME.
            System.out.println("NOME " + this.wrkNome);

            // COBOL: MOVE WRK-SALARIO TO WRK-SALARIO-ED.
            // Esta operação formata o valor numérico de wrkSalario para a string
            // wrkSalarioEd, de acordo com a máscara de edição (PIC).
            formatSalary();

            // COBOL: DISPLAY 'SALARIO' WRK-SALARIO.
            // Nota: No COBOL, exibir um campo numérico (COMP/binary) resulta na
            // impressão dos dígitos (ex: 123456,78 se torna "12345678").
            // A tradução direta em Java com BigDecimal.toString() é mais legível
            // e exibe o ponto decimal (ex: "123456.78").
            System.out.println("SALARIO " + this.wrkSalario);

            // O programa COBOL original calcula WRK-SALARIO-ED mas nunca o exibe.
            // Esta conversão mantém esse comportamento. Para exibir o valor formatado,
            // a linha abaixo seria usada:
            // System.out.println("SALARIO FORMATADO " + this.wrkSalarioEd);

        } catch (Exception e) {
            System.err.println("Ocorreu um erro durante a execução: " + e.getMessage());
        }
        // COBOL: STOP RUN.
        // O método run() termina, finalizando a execução do programa.
    }

    /**
     * Formata o valor de wrkSalario e armazena o resultado em wrkSalarioEd.
     * Simula a operação 'MOVE' para um campo de edição numérica.
     * COBOL: MOVE WRK-SALARIO TO WRK-SALARIO-ED. (PIC $ZZZ.ZZ9,99)
     */
    private void formatSalary() {
        // Configura os símbolos de formatação para corresponder à cláusula
        // 'DECIMAL-POINT IS COMMA' e à máscara de edição.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setCurrencySymbol("$");
        symbols.setGroupingSeparator('.');      // Milhares
        symbols.setDecimalSeparator(',');       // Decimal

        // O padrão de formatação Java que corresponde a 'PIC $ZZZ.ZZ9,99'
        // \u00A4 é o símbolo de moeda.
        // # representa um dígito opcional (como Z em COBOL).
        // 0 representa um dígito obrigatório (como 9 em COBOL).
        String pattern = "\u00A4 ###.##0,00";
        DecimalFormat formatter = new DecimalFormat(pattern, symbols);

        this.wrkSalarioEd = formatter.format(this.wrkSalario);
    }

    /**
     * Método main para iniciar a execução do programa.
     */
    public static void main(String[] args) {
        new Progcob04().run();
    }
}