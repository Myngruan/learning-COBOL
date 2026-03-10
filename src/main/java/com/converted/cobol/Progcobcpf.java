package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOBCPF.
 * Orquestra a leitura de registros de clientes, validação de CPFs e geração de um relatório de status.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcobcpf.java
 */
public class Progcobcpf {

    private static final String INPUT_FILE_NAME = "ENTRADA.DAT";
    private static final String OUTPUT_FILE_NAME = "SAIDA.DAT";

    private final CustomerRecordRepository customerRepository;
    private final CpfValidationService cpfValidationService;
    private final ValidationReportGenerator reportGenerator;

    /**
     * Construtor do serviço de aplicação. Instancia seus colaboradores.
     */
    public Progcobcpf() {
        this.customerRepository = new CustomerRecordRepository();
        this.cpfValidationService = new CpfValidationService();
        this.reportGenerator = new ValidationReportGenerator();
    }

    /**
     * Orquestra o fluxo de alto nível, correspondendo ao parágrafo 1000-PRINCIPAL do COBOL.
     * Este método não contém regras de negócio, apenas coordena as etapas do processo.
     */
    public void run() {
        try {
            // Corresponde a PERFORM 3100-LER-ENTRADA em loop
            List<CustomerRecord> records = customerRepository.loadAll(INPUT_FILE_NAME);
            System.out.println("Arquivo de entrada lido com " + records.size() + " registros.");

            // Corresponde a PERFORM 3000-PROCESSAR
            List<ValidationResult> results = processRecords(records);

            // Corresponde a PERFORM 3400-GRAVAR-SAIDA
            reportGenerator.generate(OUTPUT_FILE_NAME, results);
            System.out.println("Processamento concluído. Relatório gerado em " + OUTPUT_FILE_NAME);

        } catch (IOException e) {
            System.err.println("Erro de I/O durante o processamento: " + e.getMessage());
            // Em um app real, usaríamos um logger e talvez uma exceção customizada.
        }
    }

    /**
     * Processa uma lista de registros de clientes, validando o CPF de cada um.
     * @param records A lista de registros a serem processados.
     * @return Uma lista de resultados de validação.
     */
    private List<ValidationResult> processRecords(List<CustomerRecord> records) {
        List<ValidationResult> results = new ArrayList<>();
        for (CustomerRecord record : records) {
            // Corresponde a PERFORM 3200-VALIDAR-CPF
            Cpf cpf = new Cpf(record.cpfNumber());
            boolean isValid = cpfValidationService.isValid(cpf);
            results.add(new ValidationResult(record, isValid));
        }
        return results;
    }

    /**
     * Ponto de entrada da aplicação.
     * Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcobcpf().run();
    }
}

// ── Value Object: CPF ── SEM "public" (package-private) ──────────────────
/**
 * Representa o conceito de um CPF como um Value Object.
 * Garante que o valor seja um CPF de 11 dígitos numéricos.
 * Derivado de WS-CPF-NUM.
 */
final class Cpf {
    private final String value;

    Cpf(String value) {
        Objects.requireNonNull(value, "CPF value cannot be null");
        String cleanedValue = value.trim();
        if (!cleanedValue.matches("\\d{11}")) {
            throw new IllegalArgumentException("Invalid CPF format. Must be 11 digits. Received: " + value);
        }
        this.value = cleanedValue;
    }

    String getValue() {
        return value;
    }

    /**
     * Converte a string do CPF em um array de inteiros.
     * Corresponde à estrutura WS-CPF-RED REDEFINES WS-CPF-NUM.
     * @return um array de 11 inteiros.
     */
    int[] getDigits() {
        int[] digits = new int[11];
        for (int i = 0; i < 11; i++) {
            digits[i] = Character.getNumericValue(value.charAt(i));
        }
        return digits;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cpf cpf = (Cpf) o;
        return value.equals(cpf.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}

// ── Value Object: Registro do Cliente ── SEM "public" (package-private) ──
/**
 * Representa um registro de dados lido do arquivo de entrada (ENTRADA).
 * É um record imutável, servindo como um Data Transfer Object (DTO).
 * Derivado de REG-ENTRADA.
 */
record CustomerRecord(String cpfNumber, String name) {}

// ── Value Object: Resultado da Validação ── SEM "public" (package-private) ──
/**
 * Representa o resultado do processamento de um CustomerRecord.
 * Contém o registro original e o status da validação do CPF.
 */
record ValidationResult(CustomerRecord record, boolean isValid) {}


// ── Repositório ── SEM "public" (package-private) ───────────────────────────
/**
 * Responsável por ler os dados do arquivo de entrada (ENTRADA).
 * Encapsula a lógica de I/O, correspondendo a OPEN INPUT e READ ENTRADA.
 */
class CustomerRecordRepository {

    /**
     * Carrega todos os registros do arquivo de entrada.
     * Corresponde ao loop de `READ ENTRADA AT END...`.
     * @param filePath O caminho para o arquivo de entrada.
     * @return Uma lista de {@link CustomerRecord}.
     * @throws IOException Se ocorrer um erro ao ler o arquivo.
     */
    List<CustomerRecord> loadAll(String filePath) throws IOException {
        List<CustomerRecord> records = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() >= 41) { // 11 para CPF + 30 para Nome
                    String cpf = line.substring(0, 11);
                    String name = line.substring(11, 41).trim();
                    records.add(new CustomerRecord(cpf, name));
                }
            }
        }
        return records;
    }
}

// ── Serviço de domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula a lógica de negócio para validar um CPF.
 * Corresponde aos parágrafos 3200-VALIDAR-CPF, 3210-CALCULAR-DIGITO-1 e 3220-CALCULAR-DIGITO-2.
 */
class CpfValidationService {

    /**
     * Valida um CPF de acordo com as regras do algoritmo (módulo 11).
     * @param cpf O objeto {@link Cpf} a ser validado.
     * @return {@code true} se o CPF for válido, {@code false} caso contrário.
     */
    public boolean isValid(Cpf cpf) {
        // Regra: CPFs com todos os dígitos iguais são inválidos.
        if (hasAllSameDigits(cpf.getValue())) {
            return false;
        }

        int[] digits = cpf.getDigits();

        // Corresponde a PERFORM 3210-CALCULAR-DIGITO-1
        int firstVerifierDigit = calculateVerifierDigit(digits, 9);

        // Corresponde a PERFORM 3220-CALCULAR-DIGITO-2
        int secondVerifierDigit = calculateVerifierDigit(digits, 10);

        // Compara os dígitos calculados com os dígitos reais do CPF
        return firstVerifierDigit == digits[9] && secondVerifierDigit == digits[10];
    }

    /**
     * Verifica se todos os dígitos de uma string de CPF são idênticos.
     * @param cpfValue A string de 11 dígitos do CPF.
     * @return {@code true} se todos os dígitos forem iguais.
     */
    private boolean hasAllSameDigits(String cpfValue) {
        char firstChar = cpfValue.charAt(0);
        for (int i = 1; i < cpfValue.length(); i++) {
            if (cpfValue.charAt(i) != firstChar) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calcula um dígito verificador (o primeiro ou o segundo).
     * @param digits O array com os 11 dígitos do CPF.
     * @param length O número de dígitos a serem usados no cálculo (9 para o primeiro, 10 para o segundo).
     * @return O dígito verificador calculado.
     */
    private int calculateVerifierDigit(int[] digits, int length) {
        int sum = 0;
        // Corresponde ao PERFORM VARYING WS-CONTADOR...
        for (int i = 0; i < length; i++) {
            sum += digits[i] * ((length + 1) - i);
        }

        // Corresponde a DIVIDE 11 BY WS-SOMA GIVING ... REMAINDER WS-RESTO
        int remainder = sum % 11;

        // Corresponde ao IF WS-RESTO < 2...
        return (remainder < 2) ? 0 : (11 - remainder);
    }
}

// ── Serviço de Geração de Relatório ── SEM "public" (package-private) ───────
/**
 * Responsável por gerar o arquivo de saída (SAIDA) com os resultados da validação.
 * Encapsula a lógica de formatação e escrita, correspondendo a 3300-MONTAR-SAIDA e 3400-GRAVAR-SAIDA.
 */
class ValidationReportGenerator {

    /**
     * Gera o arquivo de relatório.
     * @param filePath O caminho para o arquivo de saída.
     * @param results A lista de resultados da validação.
     * @throws IOException Se ocorrer um erro ao escrever o arquivo.
     */
    public void generate(String filePath, List<ValidationResult> results) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(filePath))) {
            for (ValidationResult result : results) {
                // Corresponde a 3300-MONTAR-SAIDA
                String formattedLine = formatReportLine(result);
                // Corresponde a WRITE REG-SAIDA
                writer.write(formattedLine);
                writer.newLine();
            }
        }
    }

    /**
     * Formata uma única linha do relatório.
     * @param result O resultado da validação para uma linha.
     * @return A string formatada para ser escrita no arquivo.
     */
    private String formatReportLine(ValidationResult result) {
        String cpf = result.record().cpfNumber();
        String formattedCpf = String.format("%s.%s.%s-%s",
            cpf.substring(0, 3),
            cpf.substring(3, 6),
            cpf.substring(6, 9),
            cpf.substring(9, 11)
        );

        String name = result.record().name();
        String status = result.isValid() ? "VALIDO" : "INVALIDO";

        // Usa String.format para emular o layout do PIC X do COBOL
        // WS-CPF-SAI(14) + FILLER(2) + WS-NOME-SAI(30) + FILLER(2) + WS-STATUS-SAI(10)
        return String.format("%-14s  %-30s  %-10s", formattedCpf, name, status);
    }
}