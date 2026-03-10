package com.converted.cobol;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Optional;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB06.
 * Orquestra a leitura de dados de alunos, o cálculo de suas médias e situação,
 * e a geração de um relatório de saída.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob06.java
 */
public class Progcob06 {

    // Colaboradores declarados como package-private abaixo neste mesmo arquivo
    private final StudentFileReader studentFileReader;
    private final ReportWriter reportWriter;
    private final StudentReportService studentReportService;

    /**
     * Construtor que inicializa os serviços e handlers necessários.
     */
    public Progcob06() {
        this.studentFileReader = new StudentFileReader();
        this.reportWriter = new ReportWriter();
        this.studentReportService = new StudentReportService();
    }

    /**
     * Orquestra o fluxo de alto nível, espelhando a PROCEDURE DIVISION do COBOL.
     * Este método não contém regras de negócio, apenas coordena as chamadas.
     */
    public void run() {
        try {
            initializeProcessing();
            processStudentRecords();
        } catch (IOException e) {
            System.err.println("Erro de I/O durante o processamento: " + e.getMessage());
        } finally {
            finalizeProcessing();
        }
    }

    /**
     * Etapa de inicialização, correspondente ao parágrafo 100-INICIALIZAR.
     * Abre os arquivos e escreve o cabeçalho do relatório.
     * @throws IOException se ocorrer um erro ao abrir arquivos ou escrever o cabeçalho.
     */
    private void initializeProcessing() throws IOException {
        studentFileReader.open();
        reportWriter.open();
        reportWriter.writeHeader();
    }

    /**
     * Etapa de processamento principal, correspondente ao parágrafo 200-PROCESSAR.
     * Lê os registros de alunos em um loop, processa cada um e imprime a linha de detalhe.
     * @throws IOException se ocorrer um erro durante a leitura ou escrita.
     */
    private void processStudentRecords() throws IOException {
        long recordCount = 0;
        Optional<Student> studentOpt = studentFileReader.readNext();

        while (studentOpt.isPresent()) {
            Student student = studentOpt.get();

            // Delega o cálculo das regras de negócio para o serviço de domínio
            StudentResult result = studentReportService.calculateResult(student);

            // Delega a formatação e escrita da linha de detalhe
            reportWriter.writeDetailLine(result);

            recordCount++;
            studentOpt = studentFileReader.readNext();
        }
        // O total de registros é passado para a finalização
        reportWriter.setTotalRecords(recordCount);
    }

    /**
     * Etapa de finalização, correspondente ao parágrafo 300-FINALIZAR.
     * Escreve o rodapé do relatório e fecha os arquivos.
     */
    private void finalizeProcessing() {
        try {
            reportWriter.writeFooter();
        } catch (IOException e) {
            System.err.println("Erro ao escrever o rodapé: " + e.getMessage());
        } finally {
            studentFileReader.close();
            reportWriter.close();
        }
    }

    /**
     * Ponto de entrada da aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob06().run();
    }
}

// ── Entidade de domínio ── SEM "public" (package-private) ──────────────────
/**
 * Entidade que representa um Aluno.
 * Contém os dados brutos lidos do arquivo de entrada.
 * Mapeia o registro REG-ENTRADA da FD ENT-ALUNOS.
 */
class Student {
    private final String id;       // Mapeia ENT-NUMERO
    private final String name;     // Mapeia ENT-NOME
    private final BigDecimal grade1; // Mapeia ENT-NOTA-1
    private final BigDecimal grade2; // Mapeia ENT-NOTA-2

    Student(String id, String name, BigDecimal grade1, BigDecimal grade2) {
        this.id = id;
        this.name = name;
        this.grade1 = grade1;
        this.grade2 = grade2;
    }

    String getId() { return id; }
    String getName() { return name; }
    BigDecimal getGrade1() { return grade1; }
    BigDecimal getGrade2() { return grade2; }
}

// ── Value Object ── SEM "public" (package-private) ────────────────────────
/**
 * Value Object que representa o resultado do processamento de um aluno.
 * Contém a média calculada e a situação, derivados dos dados do aluno.
 */
class StudentResult {
    private final Student student;
    private final BigDecimal average; // Mapeia WS-MEDIA
    private final String status;      // Mapeia WS-SITUACAO

    StudentResult(Student student, BigDecimal average, String status) {
        this.student = student;
        this.average = average;
        this.status = status;
    }

    Student getStudent() { return student; }
    BigDecimal getAverage() { return average; }
    String getStatus() { return status; }
}

// ── Serviço de domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula as regras de negócio para processamento de alunos.
 * Corresponde à lógica central do parágrafo 200-PROCESSAR.
 */
class StudentReportService {

    private static final BigDecimal APPROVAL_THRESHOLD = new BigDecimal("7.00");
    private static final BigDecimal FAIL_THRESHOLD = new BigDecimal("3.00");
    private static final BigDecimal DIVISOR = new BigDecimal("2");

    /**
     * Calcula a média e determina a situação de um aluno.
     * @param student A entidade Aluno com os dados de entrada.
     * @return um StudentResult contendo os dados calculados.
     */
    StudentResult calculateResult(Student student) {
        BigDecimal sum = student.getGrade1().add(student.getGrade2());
        BigDecimal average = sum.divide(DIVISOR, 2, RoundingMode.HALF_UP);

        String status;
        if (average.compareTo(APPROVAL_THRESHOLD) >= 0) {
            status = "APROVADO";
        } else if (average.compareTo(FAIL_THRESHOLD) < 0) {
            status = "REPROVADO";
        } else {
            status = "RECUPERACAO";
        }

        return new StudentResult(student, average, status);
    }
}

// ── Leitor de Arquivo (Repositório) ── SEM "public" (package-private) ──────
/**
 * Responsável por ler e parsear o arquivo de entrada de alunos (ENT-ALUNOS).
 * Encapsula os detalhes de I/O e a lógica do parágrafo 500-LER-ARQUIVO.
 */
class StudentFileReader {
    private static final String INPUT_FILE_NAME = "ENT-ALUNOS.DAT";
    private BufferedReader reader;

    /**
     * Abre o arquivo de entrada para leitura.
     * @throws IOException se o arquivo não puder ser aberto.
     */
    void open() throws IOException {
        // Simula a criação de um arquivo de entrada se ele não existir
        createSampleInputFileIfNotExists();
        this.reader = new BufferedReader(new FileReader(INPUT_FILE_NAME));
    }

    /**
     * Lê a próxima linha do arquivo e a converte em um objeto Student.
     * @return um Optional contendo o Student se a leitura for bem-sucedida,
     *         ou um Optional vazio se o fim do arquivo for alcançado.
     * @throws IOException se ocorrer um erro de leitura.
     */
    Optional<Student> readNext() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return Optional.empty(); // Corresponde a AT END
        }
        return Optional.of(parseLine(line));
    }

    /**
     * Fecha o leitor de arquivo.
     */
    void close() {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                System.err.println("Erro ao fechar o arquivo de entrada: " + e.getMessage());
            }
        }
    }

    /**
     * Converte uma linha de texto do arquivo em um objeto Student.
     * @param line A linha de texto com formato fixo.
     * @return O objeto Student populado.
     */
    private Student parseLine(String line) {
        // REG-ENTRADA layout:
        // 01 ENT-NUMERO   PIC 9(05). (pos 0-4)
        // 01 ENT-NOME     PIC X(20). (pos 5-24)
        // 01 ENT-NOTA-1   PIC 9(02)V99. (pos 25-28)
        // 01 ENT-NOTA-2   PIC 9(02)V99. (pos 29-32)
        String id = line.substring(0, 5);
        String name = line.substring(5, 25).trim();
        BigDecimal grade1 = parseCobolPackedDecimal(line.substring(25, 29), 2);
        BigDecimal grade2 = parseCobolPackedDecimal(line.substring(29, 33), 2);

        return new Student(id, name, grade1, grade2);
    }

    /**
     * Converte uma string numérica (ex: "0750") em um BigDecimal (ex: 7.50).
     * @param value A string numérica.
     * @param scale O número de casas decimais.
     * @return O BigDecimal correspondente.
     */
    private BigDecimal parseCobolPackedDecimal(String value, int scale) {
        return new BigDecimal(value).movePointLeft(scale);
    }

    /**
     * Método auxiliar para criar um arquivo de exemplo para testes.
     */
    private void createSampleInputFileIfNotExists() throws IOException {
        java.io.File file = new java.io.File(INPUT_FILE_NAME);
        if (!file.exists()) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("00001JOAO DA SILVA        07500800\n");
                writer.write("00002MARIA PEREIRA        09001000\n");
                writer.write("00003CARLOS SOUZA         05000650\n");
                writer.write("00004ANA CLARA            02000300\n");
                writer.write("00005PEDRO HENRIQUE       01500250\n");
            }
        }
    }
}

// ── Escritor de Relatório (I/O Handler) ── SEM "public" (package-private) ──
/**
 * Responsável por escrever o relatório de saída formatado (SAI-RELATORIO).
 * Encapsula a lógica dos parágrafos 400-CABECALHO, 600-IMPRIMIR-DETALHE e
 * a escrita do rodapé de 300-FINALIZAR.
 */
class ReportWriter {
    private static final String OUTPUT_FILE_NAME = "SAI-RELATORIO.TXT";
    private BufferedWriter writer;
    private long totalRecords = 0;

    /**
     * Abre o arquivo de saída para escrita.
     * @throws IOException se o arquivo não puder ser aberto.
     */
    void open() throws IOException {
        this.writer = new BufferedWriter(new FileWriter(OUTPUT_FILE_NAME));
    }

    /**
     * Armazena o número total de registros para uso no rodapé.
     * @param count O total de registros processados.
     */
    void setTotalRecords(long count) {
        this.totalRecords = count;
    }

    /**
     * Escreve o cabeçalho do relatório. Corresponde a 400-CABECALHO.
     * @throws IOException se ocorrer um erro de escrita.
     */
    void writeHeader() throws IOException {
        writer.write("                     RELATORIO DE NOTAS DOS ALUNOS                      ");
        writer.newLine();
        writer.write("--------------------------------------------------------------------------------");
        writer.newLine();
        writer.write("NUMERO  NOME DO ALUNO           MEDIA    SITUACAO");
        writer.newLine();
        writer.write("--------------------------------------------------------------------------------");
        writer.newLine();
    }

    /**
     * Formata e escreve uma linha de detalhe para um aluno. Corresponde a 600-IMPRIMIR-DETALHE.
     * @param result O resultado do processamento do aluno.
     * @throws IOException se ocorrer um erro de escrita.
     */
    void writeDetailLine(StudentResult result) throws IOException {
        // Formata a média para o padrão Z9.99 do COBOL
        DecimalFormat mediaFormat = new DecimalFormat(" #0.00");
        String formattedMedia = mediaFormat.format(result.getAverage());

        // Monta a linha de detalhe usando String.format para alinhar
        String detailLine = String.format("%-8s%-22s%-9s%-11s",
            result.getStudent().getId(),
            result.getStudent().getName(),
            formattedMedia,
            result.getStatus()
        );
        writer.write(detailLine);
        writer.newLine();
    }

    /**
     * Escreve o rodapé do relatório com o total de registros.
     * @throws IOException se ocorrer um erro de escrita.
     */
    void writeFooter() throws IOException {
        if (writer != null) {
            writer.newLine();
            String footerLine = String.format("               TOTAL DE REGISTROS: %03d", totalRecords);
            writer.write(footerLine);
            writer.newLine();
        }
    }

    /**
     * Fecha o escritor de arquivo.
     */
    void close() {
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException e) {
                System.err.println("Erro ao fechar o arquivo de saída: " + e.getMessage());
            }
        }
    }
}