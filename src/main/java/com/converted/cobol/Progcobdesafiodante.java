package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Convertido do programa COBOL: PROGCOBDESAFIODANTE
 * @author auto-converted
 */
public class Progcobdesafiodante {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Corresponde a WS01-CAMPOS, que define o layout de WS03-INFORMACOES.
     */
    static class Ws01Campos {
        String ws05Nome = "";
        int ws05Anoentrada = 0;
        int ws05Salario = 0; // Salário armazenado como inteiro (centavos)
    }

    /**
     * Corresponde a WS01-DATASISTEMA.
     */
    static class Ws01Datasistema {
        int ws03Ano = 0;
        int ws03Mes = 0;
        int ws03Dia = 0;
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────

    // 77 WS77-AUMENTO PIC 9(03)V99
    private BigDecimal ws77Aumento = BigDecimal.ZERO;

    // 77 WS77-TEMPOCASA PIC 9(02)
    private int ws77Tempocasa = 0;

    // 77 WS77-CAD PIC X(42)
    private final String ws77Cad = "LUCAS DA ROSA MAGALHAES       201300500000";

    // 77 WS77-CAD1 PIC X(42)
    private final String ws77Cad1 = "DANTE ROBERTO DE VIT LUNARDI  198500200000";

    // Instâncias das estruturas de dados
    private Ws01Campos ws01Campos = new Ws01Campos();
    private Ws01Datasistema ws01Datasistema = new Ws01Datasistema();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        principal();
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Corresponde a 0000-PRINCIPAL.
     */
    private void principal() {
        iniciar();
        processar();
        finalizar();
        // STOP RUN é implícito ao final do método.
    }

    /**
     * Corresponde a 0100-INICIAR.
     */
    private void iniciar() {
        // ACCEPT WS01-DATASISTEMA FROM DATE YYYYMMDD
        LocalDate hoje = LocalDate.now();
        ws01Datasistema.ws03Ano = hoje.getYear();
        ws01Datasistema.ws03Mes = hoje.getMonthValue();
        ws01Datasistema.ws03Dia = hoje.getDayOfMonth();

        System.out.println("======================================================");
        System.out.printf("DATA ATUAL: %02d/%02d/%04d%n", ws01Datasistema.ws03Dia, ws01Datasistema.ws03Mes, ws01Datasistema.ws03Ano);
        System.out.println("======================================================");

        // MOVE WS77-CAD TO WS03-INFORMACOES
        parseInformacoes(ws77Cad, ws01Campos);
        System.out.println("CAD: " +
                ws01Campos.ws05Nome +
                " " +
                ws01Campos.ws05Anoentrada +
                " " +
                ws01Campos.ws05Salario);

        // MOVE WS77-CAD1 TO WS03-INFORMACOES
        parseInformacoes(ws77Cad1, ws01Campos);
        System.out.println("CAD1: " +
                ws01Campos.ws05Nome +
                " " +
                ws01Campos.ws05Anoentrada +
                " " +
                ws01Campos.ws05Salario);
        System.out.println("======================================================");
    }

    /**
     * Corresponde a 0200-PROCESSAR.
     */
    private void processar() {
        // MOVE WS77-CAD TO WS03-INFORMACOES
        parseInformacoes(ws77Cad, ws01Campos);

        // COMPUTE WS77-TEMPOCASA = WS03-ANO - WS05-ANOENTRADA
        ws77Tempocasa = ws01Datasistema.ws03Ano - ws01Campos.ws05Anoentrada;

        // O salário em COBOL PIC 9(08) (ex: 00500000) representa 5000.00.
        // Convertemos o inteiro para um BigDecimal com 2 casas decimais.
        BigDecimal salarioDecimal = new BigDecimal(ws01Campos.ws05Salario).movePointLeft(2);

        // EVALUATE WS77-TEMPOCASA ... END-EVALUATE
        // Convertido para uma switch expression do Java 21.
        ws77Aumento = switch (ws77Tempocasa) {
            case 0, 1 -> BigDecimal.ZERO;
            case 2, 3, 4, 5 -> salarioDecimal.multiply(new BigDecimal("0.05"));
            case int i when i >= 6 && i <= 15 -> salarioDecimal.multiply(new BigDecimal("0.10"));
            default -> salarioDecimal.multiply(new BigDecimal("0.15"));
        };

        // Garante a escala correta (2 casas decimais) para o resultado, como em PIC 9(03)V99.
        ws77Aumento = ws77Aumento.setScale(2, RoundingMode.HALF_UP);

        System.out.println("TEMPO DE CASA LUCAS: " + ws77Tempocasa + " ANO(S)");
        // Formata a saída para usar vírgula como separador decimal, conforme "DECIMAL-POINT IS COMMA".
        System.out.println("AUMENTO LUCAS: R$ " + String.format("%,.2f", ws77Aumento));
        System.out.println("======================================================");
    }

    /**
     * Corresponde a 0300-FINALIZAR (parágrafo chamado mas não definido no original).
     */
    private void finalizar() {
        // Nenhuma ação necessária, corresponde ao final do processamento.
    }

    /**
     * Helper para parsear a string de dados no record.
     * Simula o 'MOVE' de uma string para um layout de registro em COBOL.
     * @param source A string de 42 caracteres a ser parseada.
     * @param target O objeto de destino para preencher com os dados parseados.
     */
    private void parseInformacoes(String source, Ws01Campos target) {
        if (source != null && source.length() == 42) {
            target.ws05Nome = source.substring(0, 30);
            target.ws05Anoentrada = Integer.parseInt(source.substring(30, 34));
            target.ws05Salario = Integer.parseInt(source.substring(34, 42));
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Progcobdesafiodante().run();
    }

private void finalizar() {
        // A instrução 'MOVE WS77-CAD1 TO WS03-INFORMACOES' foi omitida
        // pois as variáveis não foram encontradas nos campos da classe.

        // COMPUTE WS77-TEMPOCASA = WS03-ANO - WS05-ANOENTRADA.
        ws77Tempocasa = ws01Datasistema.getWs03Ano() - ws01Campos.getWs05Anoentrada();

        // EVALUATE WS77-TEMPOCASA
        if (ws77Tempocasa >= 0 && ws77Tempocasa <= 1) {
            // WHEN 0 THRU 1
            // COMPUTE WS77-AUMENTO = 0
            ws77Aumento = BigDecimal.ZERO;
        } else if (ws77Tempocasa >= 2 && ws77Tempocasa <= 5) {
            // WHEN 2 THRU 5
            // COMPUTE WS77-AUMENTO = (WS05-SALARIO / 100) * 0,05
            ws77Aumento = ws01Campos.getWs05Salario()
                .divide(new BigDecimal("100"))
                .multiply(new BigDecimal("0.05"));
        } else if (ws77Tempocasa >= 6 && ws77Tempocasa <= 15) {
            // WHEN 6 THRU 15
            // COMPUTE WS77-AUMENTO = (WS05-SALARIO / 100) * 0,10
            ws77Aumento = ws01Campos.getWs05Salario()
                .divide(new BigDecimal("100"))
                .multiply(new BigDecimal("0.10"));
        } else {
            // WHEN OTHER
            // COMPUTE WS77-AUMENTO = (WS05-SALARIO / 100) * 0,15
            ws77Aumento = ws01Campos.getWs05Salario()
                .divide(new BigDecimal("100"))
                .multiply(new BigDecimal("0.15"));
        }

        // DISPLAY 'TEMPO DE CASA DANTE: ' WS77-TEMPOCASA ' ANO(S)'.
        System.out.println("TEMPO DE CASA DANTE: " + ws77Tempocasa + " ANO(S)");

        // DISPLAY 'AUMENTO DANTE: R$ ' WS77-AUMENTO.
        System.out.println("AUMENTO DANTE: R$ " + ws77Aumento);

        // DISPLAY '======================================================'.
        System.out.println("======================================================");
    }
}
