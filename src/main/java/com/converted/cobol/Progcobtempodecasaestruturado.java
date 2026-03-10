package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOBTEMPODECASAESTRUTURADO.
 * Orquestra a leitura de dados de funcionários, o cálculo do tempo de casa e a geração de um relatório.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcobtempodecasaestruturado.java
 */
public class Progcobtempodecasaestruturado {

    private final EmployeeRepository employeeRepository;
    private final YearsOfServiceReportService reportService;

    /**
     * Construtor que inicializa os serviços e repositórios necessários.
     */
    public Progcobtempodecasaestruturado() {
        this.employeeRepository = new EmployeeRepository();
        this.reportService = new YearsOfServiceReportService();
    }

    /**
     * Orquestra o fluxo de alto nível do programa: carregar dados, processar e gerar relatório.
     * Este método corresponde ao parágrafo MAIN-PROCEDURE do COBOL.
     */
    public void run() {
        try {
            // Corresponde a 1000-INICIALIZAR (parcialmente) e 9000-LER-ARQUIVO
            List<EmployeeInputRecord> records = employeeRepository.loadAll();
            
            // Corresponde a 2000-PROCESSAR
            reportService.generateReport(records);
            
            System.out.println("Relatório 'SAIDA.DAT' gerado com sucesso.");

        } catch (IOException e) {
            System.err.println("Erro durante a execução do processo: " + e.getMessage());
            e.printStackTrace();
        }
        // Corresponde a 3000-FINALIZAR (tratado por try-with-resources nos colaboradores)
    }

    /**
     * Ponto de entrada da aplicação Java.
     * Apenas instancia o serviço de aplicação e invoca o método run.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobtempodecasaestruturado().run();
    }
}

// ── Value Object ── SEM "public" (package-private) ──────────────────────────
/**
 * Representa os dados de um registro de entrada (REG-ENTRADA).
 * É um Value Object, pois representa um valor sem identidade própria,
 * contendo os dados lidos do arquivo de entrada.
 */
class EmployeeInputRecord {
    private final String name;
    private final LocalDate admissionDate;
    private final LocalDate currentDate;

    /**
     * Constrói um registro de funcionário.
     * @param name Nome do funcionário (NOME-ENT).
     * @param admissionDate Data de admissão (DATA-ADM-ENT).
     * @param currentDate Data atual para cálculo (DATA-ATUAL-ENT).
     */
    EmployeeInputRecord(String name, LocalDate admissionDate, LocalDate currentDate) {
        this.name = name;
        this.admissionDate = admissionDate;
        this.currentDate = currentDate;
    }

    String getName() {
        return name;
    }

    /**
     * Calcula o tempo de casa em anos.
     * Esta lógica corresponde ao parágrafo 2100-CALCULAR-TEMPO.
     * A fórmula COBOL `(DATA-ATUAL - DATA-ADM) / 10000` é uma forma de subtrair
     * apenas os anos de duas datas no formato YYYYMMDD.
     * @return O número de anos completos de serviço.
     */
    int calculateYearsOfService() {
        return currentDate.getYear() - admissionDate.getYear();
    }
}

// ── Repositório ── SEM "public" (package-private) ───────────────────────────
/**
 * Responsável por ler os dados do arquivo de entrada (ENTRADA.DAT).
 * Encapsula os detalhes de I/O, separando-os da lógica de negócio.
 * Corresponde às operações de OPEN, READ e CLOSE no arquivo ENTRADA.
 */
class EmployeeRepository {
    private static final String INPUT_FILE_NAME = "ENTRADA.DAT";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * Carrega todos os registros do arquivo de entrada e os converte em uma lista de objetos.
     * Corresponde ao loop de leitura em 2000-PROCESSAR e à lógica de 9000-LER-ARQUIVO.
     * @return Uma lista de {@link EmployeeInputRecord}.
     * @throws IOException Se ocorrer um erro ao ler o arquivo.
     */
    List<EmployeeInputRecord> loadAll() throws IOException {
        createDummyInputFileIfNotExists();
        
        Path inputPath = Paths.get(INPUT_FILE_NAME);
        List<EmployeeInputRecord> records = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(inputPath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() >= 36) { // Garante que a linha tem o tamanho mínimo esperado
                    records.add(parseLine(line));
                }
            }
        }
        // O 'WS-FIM-ARQUIVO' é representado pelo fim do loop (reader.readLine() == null)
        return records;
    }

    /**
     * Converte uma única linha do arquivo de entrada em um objeto EmployeeInputRecord.
     * @param line A linha de texto do arquivo.
     * @return Um objeto {@link EmployeeInputRecord} preenchido.
     */
    private EmployeeInputRecord parseLine(String line) {
        // Mapeamento baseado na FD ENTRADA e WS-REG-ENTRADA
        // 05 NOME-ENT         PIC X(20).
        // 05 DATA-ADM-ENT     PIC 9(08).
        // 05 DATA-ATUAL-ENT   PIC 9(08).
        String name = line.substring(0, 20).trim();
        LocalDate admissionDate = LocalDate.parse(line.substring(20, 28), DATE_FORMATTER);
        LocalDate currentDate = LocalDate.parse(line.substring(28, 36), DATE_FORMATTER);

        return new EmployeeInputRecord(name, admissionDate, currentDate);
    }

    /**
     * Cria um arquivo de entrada de exemplo se ele não existir,
     * para que o programa possa ser executado sem configuração manual.
     */
    private void createDummyInputFileIfNotExists() throws IOException {
        Path path = Paths.get(INPUT_FILE_NAME);
        if (!Files.exists(path)) {
            System.out.println("Arquivo '" + INPUT_FILE_NAME + "' não encontrado. Criando um arquivo de exemplo.");
            List<String> lines = List.of(
                "JOAO SILVA          2010051520240101",
                "MARIA SOUZA         2005112020240101",
                "CARLOS PEREIRA      2022011020240101",
                "ANA CLARA           1999032520240101"
            );
            Files.write(path, lines);
        }
    }
}

// ── Serviço de Domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula a lógica de negócio para gerar o relatório de tempo de casa.
 * Corresponde às operações de OPEN, WRITE e CLOSE no arquivo SAIDA,
 * e à lógica de montagem do relatório em 2200-MONTAR-SAIDA.
 */
class YearsOfServiceReportService {
    private static final String OUTPUT_FILE_NAME = "SAIDA.DAT";

    /**
     * Gera o relatório com base nos registros de funcionários fornecidos.
     * @param records A lista de registros de funcionários a serem processados.
     * @throws IOException Se ocorrer um erro ao escrever o arquivo de saída.
     */
    void generateReport(List<EmployeeInputRecord> records) throws IOException {
        Path outputPath = Paths.get(OUTPUT_FILE_NAME);

        // try-with-resources garante que o arquivo será fechado (equivalente a 3000-FINALIZAR)
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
            // Corresponde a parte de 1000-INICIALIZAR que escreve o cabeçalho
            writeHeader(writer);

            // Corresponde ao loop de 2000-PROCESSAR que chama a montagem da saída
            for (EmployeeInputRecord record : records) {
                int yearsOfService = record.calculateYearsOfService();
                String detailLine = formatDetailLine(record.getName(), yearsOfService);
                writer.write(detailLine);
                writer.newLine();
            }
        }
    }

    /**
     * Escreve o cabeçalho do relatório no arquivo.
     * @param writer O escritor do arquivo.
     * @throws IOException Se ocorrer um erro de escrita.
     */
    private void writeHeader(BufferedWriter writer) throws IOException {
        // Corresponde a 'MOVE WS-CABECALHO TO WS-REG-SAIDA' e 'WRITE'
        writer.write("RELATORIO DE TEMPO DE CASA");
        writer.newLine();
        writer.newLine(); // Linha em branco para melhor formatação
    }

    /**
     * Formata uma linha de detalhe do relatório.
     * Corresponde à lógica de 2200-MONTAR-SAIDA.
     * @param name Nome do funcionário.
     * @param years Anos de serviço.
     * @return A linha de detalhe formatada.
     */
    private String formatDetailLine(String name, int years) {
        // Mapeamento baseado em WS-DETALHE:
        // 05 WS-NOME-SAI      PIC X(20).
        // 05 FILLER           PIC X(05) VALUE SPACES.
        // 05 WS-TEMPO-SAI     PIC ZZZ9.
        // 05 FILLER           PIC X(05) VALUE ' ANOS'.
        // A formatação Java "%-20s" alinha à esquerda e preenche com espaços.
        // A formatação Java "%4d" alinha à direita e preenche com espaços (simulando ZZZ9).
        return String.format("%-20.20s     %4d ANOS", name, years);
    }
}