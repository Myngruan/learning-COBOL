package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Serviço de aplicação principal para o programa COBOL RELATORIOEMTELA02.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Relatorioemtela02.java
 * Orquestra a carga de dados, processamento e geração de um relatório de valores na tela.
 */
public class Relatorioemtela02 {

    private final RegistroRepository registroRepository;
    private final RelatorioService relatorioService;

    /**
     * Constrói o serviço de aplicação injetando suas dependências.
     */
    public Relatorioemtela02() {
        // Na vida real, isso seria feito por um framework de injeção de dependência.
        ReportPrinter reportPrinter = new ReportPrinter();
        this.registroRepository = new RegistroRepository();
        this.relatorioService = new RelatorioService(reportPrinter);
    }

    /**
     * Orquestra o fluxo de alto nível do programa: carregar dados e gerar o relatório.
     * Corresponde ao parágrafo 000-PRINCIPAL do COBOL.
     */
    public void run() {
        List<Registro> registros = registroRepository.findAll();
        relatorioService.gerarRelatorio(registros);
    }

    /**
     * Ponto de entrada da aplicação Java.
     * Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Relatorioemtela02().run();
    }
}

// ── Entidade de Domínio (modelada como Value Object) ── SEM "public" ────────
/**
 * Representa um registro de dados, análogo à estrutura WS-REGISTRO no COBOL.
 * Por ser imutável e não ter identidade própria neste contexto, atua como um Value Object.
 */
class Registro {
    private final int codigo;       // Mapeado de WS-CODIGO PIC 9(02)
    private final String nome;      // Mapeado de WS-NOME PIC X(20)
    private final BigDecimal valor; // Mapeado de WS-VALOR PIC 9(05)V99
    private final char status;      // Mapeado de WS-STATUS PIC X(01)

    Registro(int codigo, String nome, BigDecimal valor, char status) {
        this.codigo = codigo;
        this.nome = nome;
        this.valor = valor;
        this.status = status;
    }

    int getCodigo() {
        return codigo;
    }

    String getNome() {
        return nome;
    }

    BigDecimal getValor() {
        return valor;
    }

    /**
     * Verifica se o registro está ativo. Encapsula a regra de negócio 'STATUS = A'.
     * @return true se o status for 'A', false caso contrário.
     */
    boolean isAtivo() {
        return this.status == 'A';
    }
}

// ── Repositório ── SEM "public" ─────────────────────────────────────────────
/**
 * Responsável por fornecer os dados dos registros.
 * Simula a leitura de dados, que no programa COBOL original estavam hardcoded
 * na WORKING-STORAGE SECTION (WS-TABELA).
 */
class RegistroRepository {

    /**
     * Carrega todos os registros disponíveis.
     * @return Uma lista de objetos Registro.
     */
    List<Registro> findAll() {
        // Dados hardcoded que estavam na cláusula VALUE da WS-TABELA no COBOL.
        List<Registro> registros = new ArrayList<>();
        registros.add(new Registro(1, "PRODUTO A", new BigDecimal("150.75"), 'A'));
        registros.add(new Registro(2, "PRODUTO B", new BigDecimal("200.00"), 'I'));
        registros.add(new Registro(3, "PRODUTO C", new BigDecimal("50.25"), 'A'));
        registros.add(new Registro(4, "PRODUTO D", new BigDecimal("300.50"), 'A'));
        registros.add(new Registro(5, "PRODUTO E", new BigDecimal("10.00"), 'I'));
        return registros;
    }
}

// ── Serviço de Domínio ── SEM "public" ─────────────────────────────────────
/**
 * Encapsula as regras de negócio centrais do programa RELATORIOEMTELA02.
 * Corresponde à lógica principal encontrada na PROCEDURE DIVISION.
 */
class RelatorioService {

    private final ReportPrinter printer;

    RelatorioService(ReportPrinter printer) {
        this.printer = printer;
    }

    /**
     * Processa uma lista de registros para gerar um relatório.
     * Corresponde aos parágrafos 200-PROCESSAR, 300-FINALIZAR e à lógica de cálculo.
     * @param registros A lista de registros a serem processados.
     */
    void gerarRelatorio(List<Registro> registros) {
        // Corresponde a 100-INICIALIZAR
        printer.imprimirCabecalho();
        BigDecimal totalGeral = BigDecimal.ZERO;

        // Corresponde a 200-PROCESSAR
        for (Registro registro : registros) {
            if (registro.isAtivo()) {
                totalGeral = totalGeral.add(registro.getValor());
                printer.imprimirDetalhe(registro);
            }
        }

        // Corresponde a 300-FINALIZAR
        printer.imprimirRodape(totalGeral);
    }
}

// ── Classe de Infraestrutura/Apresentação ── SEM "public" ──────────────────
/**
 * Responsável exclusivamente pela formatação e impressão do relatório na console.
 * Isola os detalhes de I/O (System.out) e formatação de string da lógica de negócio.
 * Corresponde aos parágrafos 400-IMPRIMIR-CABECALHO, 500-IMPRIMIR-DETALHE e 600-IMPRIMIR-RODAPE.
 */
class ReportPrinter {

    private final DecimalFormat valorFormatter;

    ReportPrinter() {
        // Configura o formatador para o padrão brasileiro (vírgula como decimal)
        // para emular o 'PIC ZZZ.ZZ9,99' do COBOL.
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));
        this.valorFormatter = new DecimalFormat("#,##0.00", symbols);
    }

    /**
     * Imprime o cabeçalho do relatório.
     * Mapeado de 400-IMPRIMIR-CABECALHO.
     */
    void imprimirCabecalho() {
        System.out.println("--- RELATORIO DE VALORES ---");
        System.out.println("CODIGO  NOME                 VALOR");
        System.out.println("---------------------------------------");
    }

    /**
     * Formata e imprime uma linha de detalhe para um registro.
     * Mapeado de 500-IMPRIMIR-DETALHE.
     * @param registro O registro a ser impresso.
     */
    void imprimirDetalhe(Registro registro) {
        String valorFormatado = valorFormatter.format(registro.getValor());

        // Usa String.format para alinhar as colunas como no layout COBOL.
        // %-8d: código, alinhado à esquerda em 8 caracteres.
        // %-21s: nome, alinhado à esquerda em 21 caracteres.
        // %10s: valor, alinhado à direita em 10 caracteres.
        String linha = String.format("%-8d%-21s%10s",
            registro.getCodigo(),
            registro.getNome(),
            valorFormatado);
        System.out.println(linha);
    }

    /**
     * Imprime o rodapé do relatório com o total geral.
     * Mapeado de 600-IMPRIMIR-RODAPE.
     * @param totalGeral O valor total a ser impresso.
     */
    void imprimirRodape(BigDecimal totalGeral) {
        System.out.println("---------------------------------------");
        String totalFormatado = valorFormatter.format(totalGeral);

        // Alinha o total com a coluna de valores.
        // "TOTAL GERAL:" (13 chars) + 13 espaços + valor alinhado à direita (13 chars)
        String linha = String.format("TOTAL GERAL: %26s", totalFormatado);
        System.out.println(linha);
    }
}