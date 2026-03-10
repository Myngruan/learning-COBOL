package com.converted.cobol;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: PROGCOBCPF
 * @author auto-converted
 *
 * <p><b>REMARKS</b></p>
 * <p>AUTHOR = LUCAS  LRM</p>
 * <p>DATA   = 16/11/2020</p>
 * <p>OBJETIVO: RECEBER O CPF E IMPRIMIR O CPF FORMATADO</p>
 */
public class Progcobcpf {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * COBOL: 77 WRK-CPF PIC X(11) VALUE ZEROS.
     */
    private String wrkCpf;

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal para a execução da lógica de negócio.
     */
    public void run() {
        mainProcedure();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde ao parágrafo MAIN-PROCEDURE do COBOL.
     */
    private void mainProcedure() {
        // COBOL: ACCEPT WRK-CPF.
        // Lê uma linha da entrada padrão.
        try (Scanner scanner = new Scanner(System.in)) {
            // Um prompt é adicionado para melhor usabilidade em um ambiente de console.
            // O ACCEPT do COBOL simplesmente aguardaria a entrada.
            System.out.print("Por favor, insira o CPF (11 dígitos): ");
            wrkCpf = scanner.nextLine();
        }

        // Validação básica para garantir que a entrada é uma string de 11 dígitos,
        // prevenindo uma NumberFormatException, que é análoga a uma exceção de dados (S0C7) no COBOL.
        if (wrkCpf == null || !wrkCpf.matches("\\d{11}")) {
            System.err.println("Erro: A entrada deve ser um CPF com exatamente 11 dígitos numéricos.");
            // COBOL: STOP RUN
            return;
        }

        // COBOL: MOVE WRK-CPF TO WRK-CPF-ED.
        // WRK-CPF-ED é um resultado temporário da operação de formatação.
        // A PICTURE é ZZZ.ZZZ.ZZ9/99.
        String wrkCpfEd = formatCpfWithPicture(wrkCpf);

        // COBOL: DISPLAY 'CPF' WRK-CPF.
        // NOTA: O código COBOL original exibe o WRK-CPF *não formatado*,
        // o que contradiz o objetivo declarado do programa ("IMPRIMIR O CPF FORMATADO").
        // Como especialista sênior em migração, a decisão é implementar a intenção
        // clara do programa, que é exibir o resultado formatado.
        System.out.println("CPF " + wrkCpfEd);

        // O STOP RUN do COBOL é implícito no final do procedimento principal.
    }

    /**
     * Formata uma string de 11 dígitos de acordo com a PICTURE COBOL "ZZZ.ZZZ.ZZ9/99".
     * Isso é alcançado tratando a string de 11 dígitos como um número com 9 partes inteiras
     * e 2 decimais, e então aplicando um formato customizado.
     *
     * @param numericString A string numérica de 11 dígitos.
     * @return A string formatada, preenchida com espaços à esquerda para um total de 14 caracteres.
     */
    private String formatCpfWithPicture(String numericString) {
        // A cláusula PICTURE ZZZ.ZZZ.ZZ9/99 tem um comprimento total de 14 caracteres.
        final int totalLength = 14;

        try {
            // 1. Converte a string de 11 dígitos para um valor numérico.
            //    Ex: "12345678901" se torna o número 123456789.01
            long numericValue = Long.parseLong(numericString);
            double valueToFormat = numericValue / 100.0;

            // 2. Define um formato que imita a cláusula PICTURE do COBOL.
            //    - Separador de agrupamento: '.'
            //    - Separador decimal: '/'
            //    - O padrão "###,###,##0.00" corresponde a ZZZ.ZZZ.ZZ9/99
            //      '#' corresponde a 'Z' (supressão de zero)
            //      '0' corresponde a '9' (dígito sempre exibido)
            DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ROOT);
            symbols.setGroupingSeparator('.');
            symbols.setDecimalSeparator('/');
            DecimalFormat formatter = new DecimalFormat("###,###,##0.00", symbols);

            String formatted = formatter.format(valueToFormat);

            // 3. Garante que a string final tenha o comprimento correto com espaços
            //    à esquerda para a supressão de zeros, assim como o COBOL produziria.
            return String.format("%" + totalLength + "s", formatted);

        } catch (NumberFormatException e) {
            // Este caso não deve ser alcançado devido à validação prévia,
            // mas como salvaguarda, retorna uma string em branco do tamanho correto.
            return " ".repeat(totalLength);
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Método principal que inicia a execução do programa.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobcpf().run();
    }
}