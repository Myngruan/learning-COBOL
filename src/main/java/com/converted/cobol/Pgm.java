package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Convertido do programa COBOL: PGM
 * @author auto-converted
 *
 * <p><b>Análise do COBOL Original:</b></p>
 * <ul>
 *   <li><b>PGM:</b> Programa que calcula o aumento salarial de dois funcionários com base no tempo de casa.</li>
 *   <li><b>Dados:</b> As informações dos funcionários são hardcoded na WORKING-STORAGE e interpretadas via REDEFINES.</li>
 *   <li><b>Lógica Principal:</b>
 *     <ol>
 *       <li>Obtém a data atual do sistema.</li>
 *       <li>Para cada funcionário, calcula o tempo de casa (em anos).</li>
 *       <li>Usa uma estrutura EVALUATE (equivalente a switch/case) para determinar o percentual de aumento com base no tempo de casa.</li>
 *       <li>Calcula e exibe o valor do aumento.</li>
 *     </ol>
 *   </li>
 *   <li><b>Mapeamentos Chave:</b>
 *     <ul>
 *       <li><code>OCCURS 2</code> foi mapeado para um array de 2 posições.</li>
 *       <li><code>REDEFINES</code> foi implementado parseando uma String hardcoded para um array de objetos.</li>
 *       <li><code>PIC 9(n)V9(m)</code> e campos monetários foram mapeados para <code>BigDecimal</code> para precisão.</li>
 *       <li><code>EVALUATE</code> foi convertido para uma expressão <code>switch</code> do Java 21.</li>
 *       <li><code>DECIMAL-POINT IS COMMA</code> foi considerado na formatação da saída monetária.</li>
 *     </ul>
 *   </li>
 * </ul>
 */
public class Pgm {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Mapeia a área WS01-CAMPOS, que contém os dados dos funcionários.
     * O REDEFINES é simulado pelo construtor que parseia uma String
     * para a estrutura de dados do array.
     */
    static class Ws01Campos {
        private final Ws03Informacoes[] ws03Informacoes = new Ws03Informacoes[2];

        /**
         * Mapeia a estrutura que ocorre 2 vezes (OCCURS 2).
         */
        static class Ws03Informacoes {
            int ws05Anoentrada;      // PIC 9(04)
            String ws05Nome;         // PIC X(30)
            BigDecimal ws05Salario;  // PIC 9(08) - interpretado com 2 casas decimais
        }

        public Ws01Campos() {
            // Simula o FILLER com os dados hardcoded
            String ws02Dados =
                "2013LUCAS DA ROSA MAGALHAES       00500000" +
                "1985DANTE ROBERTO DE VIT LUNARDI  00200000";

            // Parseia a string raw para a estrutura de array (simulando REDEFINES)
            for (int i = 0; i < 2; i++) {
                int offset = i * 42;
                String record = ws02Dados.substring(offset, offset + 42);

                ws03Informacoes[i] = new Ws03Informacoes();
                ws03Informacoes[i].ws05Anoentrada = Integer.parseInt(record.substring(0, 4));
                ws03Informacoes[i].ws05Nome = record.substring(4, 34).trim();
                // O salário PIC 9(08) (ex: 00500000) é tratado como 5000.00
                ws03Informacoes[i].ws05Salario = new BigDecimal(record.substring(34, 42)).movePointLeft(2);
            }
        }
    }

    /**
     * Mapeia a área WS01-DATASISTEMA.
     */
    static class Ws01Datasistema {
        int ws03Ano;    // PIC 9(04)
        int ws03Mes;    // PIC 9(02)
        int ws03Dia;    // PIC 9(02)
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private BigDecimal ws77Aumento = BigDecimal.ZERO; // PIC 9(03)V99
    private int ws77Tempocasa = 0;                    // PIC 9(02)
    // WS77-IND é usado como índice e será uma variável de loop local em Java

    private final Ws01Campos ws01Campos = new Ws01Campos();
    private final Ws01Datasistema ws01Datasistema = new Ws01Datasistema();

    // ── Ponto de entrada ─────────────────────────────────────────────────

    /**
     * Ponto de entrada principal, equivalente ao parágrafo 0000-PRINCIPAL.
     */
    public void run() {
        p0100Iniciar();
        p0200Processar();
        p0300Finalizar();
        // Corresponde ao STOP RUN no final de 0000-PRINCIPAL
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Equivalente ao parágrafo 0100-INICIAR.
     * Obtém a data do sistema e exibe o cabeçalho.
     */
    private void p0100Iniciar() {
        // ACCEPT WS01-DATASISTEMA FROM DATE YYYYMMDD
        LocalDate hoje = LocalDate.now();
        ws01Datasistema.ws03Ano = hoje.getYear();
        ws01Datasistema.ws03Mes = hoje.getMonthValue();
        ws01Datasistema.ws03Dia = hoje.getDayOfMonth();

        String dataFormatada = hoje.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("===========================================================================");
        System.out.println("DATA ATUAL: " + dataFormatada);
        System.out.println("===========================================================================");
    }

    /**
     * Equivalente ao parágrafo 0200-PROCESSAR.
     * Itera sobre os funcionários e chama o parágrafo de processamento individual.
     */
    private void p0200Processar() {
        // O COBOL original processa o índice 1 e depois o 2.
        // Em Java, com arrays 0-indexados, isso corresponde a um loop de 0 a 1.
        for (int i = 0; i < 2; i++) {
            p0250Processar(i);
        }
    }

    /**
     * Equivalente ao parágrafo 0250-PROCESSAR.
     * Calcula e exibe o aumento para um único funcionário.
     * @param index O índice do funcionário no array (0 ou 1).
     */
    private void p0250Processar(int index) {
        Ws01Campos.Ws03Informacoes info = ws01Campos.ws03Informacoes[index];

        System.out.println("NOME: " + info.ws05Nome +
                           " ANO DE ENTRADA: " + info.ws05Anoentrada +
                           " SALARIO: " + String.format(Locale.forLanguageTag("pt-BR"), "%.2f", info.ws05Salario));

        // COMPUTE WS77-TEMPOCASA = WS03-ANO - WS05-ANOENTRADA(WS77-IND)
        ws77Tempocasa = ws01Datasistema.ws03Ano - info.ws05Anoentrada;

        // EVALUATE WS77-TEMPOCASA ... END-EVALUATE
        ws77Aumento = switch (ws77Tempocasa) {
            case 0, 1 -> BigDecimal.ZERO;
            case int t when t >= 2 && t <= 5 -> info.ws05Salario.multiply(new BigDecimal("0.05"));
            case int t when t >= 6 && t <= 15 -> info.ws05Salario.multiply(new BigDecimal("0.10"));
            default -> info.ws05Salario.multiply(new BigDecimal("0.15"));
        };

        // Garante a escala correta (2 casas decimais) para o resultado
        ws77Aumento = ws77Aumento.setScale(2, RoundingMode.HALF_UP);

        // A cláusula DECIMAL-POINT IS COMMA afeta a formatação do DISPLAY
        String aumentoFormatado = String.format(Locale.forLanguageTag("pt-BR"), "%.2f", ws77Aumento);

        System.out.println("TEMPO DE CASA: " + ws77Tempocasa + " ANO(S) " +
                           "AUMENTO: R$ " + aumentoFormatado);
        System.out.println("===========================================================================");
    }

    /**
     * Equivalente ao parágrafo 0300-FINALIZAR.
     */
    private void p0300Finalizar() {
        // O comando "STOP 'FIM'" em alguns dialetos COBOL exibe a mensagem e termina.
        System.out.println("FIM");
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Pgm().run();
    }
}