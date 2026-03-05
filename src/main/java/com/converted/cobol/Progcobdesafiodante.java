package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Convertido do programa COBOL: PROGCOBDESAFIODANTE
 * @author auto-converted
 *
 * <p><b>Análise do COBOL Original:</b></p>
 * <ul>
 *   <li>O programa define dois registros de funcionários fixos (hardcoded).</li>
 *   <li>Obtém a data atual do sistema.</li>
 *   <li>Exibe os dados dos dois funcionários.</li>
 *   <li>Calcula o tempo de casa (em anos) para o primeiro funcionário ("LUCAS").</li>
 *   <li>Com base no tempo de casa, calcula um percentual de aumento salarial.</li>
 *   <li>Exibe o tempo de casa e o valor do aumento calculado.</li>
 *   <li>O cálculo para o segundo funcionário ("DANTE") não é realizado.</li>
 * </ul>
 */
public class Progcobdesafiodante {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Mapeia a estrutura 01 WS01-CAMPOS.
     * Usada para parsear os dados dos funcionários.
     */
    static class Ws01Campos {
        // 05 WS05-NOME PIC X(30).
        String ws05Nome = "";
        // 05 WS05-ANOENTRADA PIC 9(04).
        int ws05Anoentrada = 0;
        // 05 WS05-SALARIO PIC 9(08).
        long ws05Salario = 0L;
    }

    /**
     * Mapeia a estrutura 01 WS01-DATASISTEMA.
     */
    static class Ws01Datasistema {
        // 03 WS03-ANO PIC 9(04).
        int ws03Ano = 0;
        // 03 WS03-MES PIC 9(02).
        int ws03Mes = 0;
        // 03 WS03-DIA PIC 9(02).
        int ws03Dia = 0;
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────

    // 77 WS77-AUMENTO PIC 9(03)V99 VALUE ZEROS.
    private BigDecimal ws77Aumento = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);

    // 77 WS77-TEMPOCASA PIC 9(02) VALUE ZEROS.
    private int ws77Tempocasa = 0;

    // 77 WS77-CAD PIC X(42) VALUE "LUCAS DA ROSA MAGALHAES       201300500000".
    private final String ws77Cad = "LUCAS DA ROSA MAGALHAES       201300500000";

    // 77 WS77-CAD1 PIC X(42) VALUE "DANTE ROBERTO DE VIT LUNARDI  198500200000".
    private final String ws77Cad1 = "DANTE ROBERTO DE VIT LUNARDI  198500200000";

    // Instâncias das estruturas de dados
    private Ws01Campos ws01Campos = new Ws01Campos();
    private Ws01Datasistema ws01Datasistema = new Ws01Datasistema();


    // ── Ponto de entrada ─────────────────────────────────────────────────

    /**
     * Executa a lógica principal do programa, equivalente ao parágrafo 0000-PRINCIPAL.
     */
    public void run() {
        principal();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * COBOL: 0000-PRINCIPAL.
     */
    private void principal() {
        iniciar();
        processar();
        finalizar();
        // COBOL: STOP RUN.
    }

    /**
     * COBOL: 0100-INICIAR.
     * Inicializa variáveis, obtém a data do sistema e exibe os dados iniciais.
     */
    private void iniciar() {
        // COBOL: ACCEPT WS01-DATASISTEMA FROM DATE YYYYMMDD.
        LocalDate today = LocalDate.now();
        ws01Datasistema.ws03Ano = today.getYear();
        ws01Datasistema.ws03Mes = today.getMonthValue();
        ws01Datasistema.ws03Dia = today.getDayOfMonth();

        System.out.println("======================================================");
        // Formata a data para exibição com dois dígitos para dia e mês
        String dataFormatada = String.format("%02d/%02d/%04d",
            ws01Datasistema.ws03Dia, ws01Datasistema.ws03Mes, ws01Datasistema.ws03Ano);
        System.out.println("DATA ATUAL: " + dataFormatada);
        System.out.println("======================================================");

        // COBOL: MOVE WS77-CAD TO WS03-INFORMACOES.
        parseWs03Informacoes(ws77Cad, ws01Campos);
        System.out.println("CAD: " + ws01Campos.ws05Nome + " " + ws01Campos.ws05Anoentrada + " " + ws01Campos.ws05Salario);

        // COBOL: MOVE WS77-CAD1 TO WS03-INFORMACOES.
        parseWs03Informacoes(ws77Cad1, ws01Campos);
        System.out.println("CAD1: " + ws01Campos.ws05Nome + " " + ws01Campos.ws05Anoentrada + " " + ws01Campos.ws05Salario);
        System.out.println("======================================================");
    }

    /**
     * COBOL: 0200-PROCESSAR.
     * Processa os dados do primeiro funcionário para calcular o aumento.
     */
    private void processar() {
        // COBOL: MOVE WS77-CAD TO WS03-INFORMACOES.
        parseWs03Informacoes(ws77Cad, ws01Campos);

        // COBOL: COMPUTE WS77-TEMPOCASA = WS03-ANO - WS05-ANOENTRADA.
        ws77Tempocasa = ws01Datasistema.ws03Ano - ws01Campos.ws05Anoentrada;

        // Converte o salário para BigDecimal para os cálculos
        BigDecimal salarioBD = new BigDecimal(ws01Campos.ws05Salario);
        BigDecimal cem = new BigDecimal("100");

        // COBOL: EVALUATE WS77-TEMPOCASA ... END-EVALUATE.
        // Convertido para uma switch expression do Java 21.
        ws77Aumento = switch (ws77Tempocasa) {
            case 0, 1 -> BigDecimal.ZERO;
            case int n when n >= 2 && n <= 5 -> salarioBD.divide(cem, 2, RoundingMode.HALF_UP).multiply(new BigDecimal("0.05"));
            case int n when n >= 6 && n <= 15 -> salarioBD.divide(cem, 2, RoundingMode.HALF_UP).multiply(new BigDecimal("0.10"));
            default -> salarioBD.divide(cem, 2, RoundingMode.HALF_UP).multiply(new BigDecimal("0.15"));
        };

        // Garante que o resultado final tenha a escala correta (PIC 9(03)V99)
        ws77Aumento = ws77Aumento.setScale(2, RoundingMode.HALF_UP);

        System.out.println("TEMPO DE CASA LUCAS: " + ws77Tempocasa + " ANO(S)");
        // A formatação do valor monetário pode ser ajustada conforme a necessidade.
        // O COBOL simplesmente exibe o valor.
        System.out.println("AUMENTO LUCAS: R$ " + ws77Aumento);
        System.out.println("======================================================");
    }

    /**
     * COBOL: 0300-FINALIZAR.
     * Parágrafo de finalização, vazio no programa original.
     */
    private void finalizar() {
        // Nenhuma ação necessária.
    }

    // ── Métodos auxiliares ───────────────────────────────────────────────

    /**
     * Simula o 'MOVE' de uma string para uma estrutura de dados (record),
     * parseando a string de origem nos campos do objeto de destino.
     * @param source A string de 42 caracteres a ser parseada.
     * @param target O objeto Ws01Campos a ser preenchido.
     */
    private void parseWs03Informacoes(String source, Ws01Campos target) {
        if (source == null || source.length() < 42) {
            // Trata entrada inválida para evitar exceções
            target.ws05Nome = "";
            target.ws05Anoentrada = 0;
            target.ws05Salario = 0L;
            return;
        }
        // 05 WS05-NOME PIC X(30) -> Posições 1-30
        target.ws05Nome = source.substring(0, 30);
        // 05 WS05-ANOENTRADA PIC 9(04) -> Posições 31-34
        target.ws05Anoentrada = Integer.parseInt(source.substring(30, 34));
        // 05 WS05-SALARIO PIC 9(08) -> Posições 35-42
        target.ws05Salario = Long.parseLong(source.substring(34, 42));
    }

    // ── main ─────────────────────────────────────────────────────────────

    /**
     * Ponto de entrada da aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        // Define o Locale para garantir que o ponto decimal seja '.' para BigDecimal
        Locale.setDefault(Locale.US);
        new Progcobdesafiodante().run();
    }

I've translated the COBOL paragraph to Java. The `private void finalizar()` method is complete. I will keep in mind the `BigDecimal` calculations.



I've translated the COBOL paragraph to Java. The `private void finalizar()` method is complete. I will keep in mind the `BigDecimal` calculations.



I've translated the COBOL paragraph to Java. The `private void finalizar()` method is complete. I will keep in mind the `BigDecimal` calculations.



I've translated the COBOL paragraph to Java. The `private void finalizar()` method is complete. I will keep in mind the `BigDecimal` calculations.



I've translated the COBOL paragraph to Java. The `private void finalizar()` method is complete. I will keep in mind the `BigDecimal` calculations.
}
