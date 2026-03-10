package com.converted.cobol;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Serviço de aplicação principal para o programa COBOL PROGCOB15.
 * Esta classe orquestra o fluxo de entrada de dados do aluno, processamento e exibição de resultados.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Progcob15.java
 */
public class Progcob15 {

    // Colaboradores declarados como package-private abaixo neste mesmo arquivo
    private final StudentConsoleHandler studentConsoleHandler;
    private final StudentProcessor studentProcessor;

    /**
     * Construtor do serviço de aplicação. Inicializa os colaboradores necessários.
     */
    public Progcob15() {
        // O Scanner é a fonte de entrada, análogo ao ACCEPT do COBOL.
        Scanner scanner = new Scanner(System.in);
        this.studentConsoleHandler = new StudentConsoleHandler(scanner);
        this.studentProcessor = new StudentProcessor();
    }

    /**
     * Orquestra o fluxo de alto nível, correspondendo ao parágrafo 100-MAIN-PROCEDURE.
     * Este método contém o loop principal do programa, mas delega as tarefas
     * de I/O e regras de negócio para outras classes.
     */
    public void run() {
        // Corresponde ao loop PERFORM UNTIL WS-EOF = 'Y'
        while (true) {
            Optional<StudentData> studentDataOpt = studentConsoleHandler.promptAndReadStudent();

            if (studentDataOpt.isEmpty()) {
                // O usuário digitou "FIM", que corresponde a mover 'Y' para WS-EOF e parar o loop.
                break;
            }

            // Processa os dados brutos para criar uma entidade Student com média e status calculados.
            Student student = studentProcessor.processStudent(studentDataOpt.get());

            // Exibe o resultado final.
            studentConsoleHandler.displayResult(student);
        }
        studentConsoleHandler.close();
        System.out.println("Programa finalizado.");
    }

    /**
     * Ponto de entrada da aplicação Java.
     * Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos de linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Progcob15().run();
    }
}

// ── Value Object para dados de entrada ── SEM "public" (package-private) ──
/**
 * Representa os dados brutos de um aluno lidos do console.
 * É um Value Object, pois serve como um contêiner de dados imutável sem identidade própria.
 * Corresponde à estrutura WS-STUDENT-RECORD antes dos cálculos.
 */
class StudentData {
    private final String id;
    private final String name;
    private final List<BigDecimal> grades;

    StudentData(String id, String name, List<BigDecimal> grades) {
        this.id = id;
        this.name = name;
        this.grades = List.copyOf(grades); // Garante imutabilidade
    }

    String getId() { return id; }
    String getName() { return name; }
    List<BigDecimal> getGrades() { return grades; }
}

// ── Entidade de domínio ── SEM "public" (package-private) ──────────────────
/**
 * Entidade que representa um Aluno após o processamento.
 * Contém não apenas os dados de identificação, mas também os resultados calculados
 * (média e status), representando um conceito de negócio completo.
 */
class Student {
    private final String id;
    private final String name;
    private final BigDecimal average;
    private final String status;

    Student(String id, String name, BigDecimal average, String status) {
        this.id = id;
        this.name = name;
        this.average = average;
        this.status = status;
    }

    String getId() { return id; }
    String getName() { return name; }
    BigDecimal getAverage() { return average; }
    String getStatus() { return status; }
}

// ── Serviço de domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula as regras de negócio para processar os dados de um aluno.
 * Isola a lógica de cálculo da orquestração e do I/O.
 */
class StudentProcessor {

    private static final BigDecimal PASSING_GRADE = new BigDecimal("7.0");

    /**
     * Transforma os dados brutos de um aluno em uma entidade Student completa,
     * aplicando as regras de negócio de cálculo de média e status.
     * @param data O Value Object com os dados de entrada.
     * @return A entidade Student processada.
     */
    Student processStudent(StudentData data) {
        BigDecimal average = calculateAverage(data.getGrades());
        String status = determineStatus(average);
        return new Student(data.getId(), data.getName(), average, status);
    }

    /**
     * Calcula a média das notas de um aluno.
     * Corresponde à lógica do parágrafo 300-CALCULATE-AVERAGE.
     * @param grades A lista de notas.
     * @return A média calculada com duas casas decimais.
     */
    private BigDecimal calculateAverage(List<BigDecimal> grades) {
        if (grades == null || grades.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = grades.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        // Corresponde a: COMPUTE WS-AVERAGE = (WS-GRADE-1 + WS-GRADE-2 + WS-GRADE-3) / 3.
        return sum.divide(new BigDecimal(grades.size()), 2, RoundingMode.HALF_UP);
    }

    /**
     * Determina o status do aluno (APROVADO/REPROVADO) com base na média.
     * Corresponde à lógica do parágrafo 400-DETERMINE-STATUS.
     * @param average A média do aluno.
     * @return A string "APROVADO" ou "REPROVADO".
     */
    private String determineStatus(BigDecimal average) {
        // Corresponde a: IF WS-AVERAGE >= 7...
        if (average.compareTo(PASSING_GRADE) >= 0) {
            return "APROVADO";
        } else {
            return "REPROVADO";
        }
    }
}

// ── Manipulador de I/O ── SEM "public" (package-private) ───────────────────
/**
 * Responsável por toda a interação com o console (entrada e saída).
 * Isola os detalhes de I/O (ACCEPT e DISPLAY do COBOL) do resto da aplicação.
 */
class StudentConsoleHandler {
    private final Scanner scanner;

    StudentConsoleHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Solicita e lê os dados do aluno do console.
     * Corresponde aos comandos ACCEPT do parágrafo 200-PROCESS-STUDENT.
     * @return Um Optional com os dados do aluno, ou Optional.empty() se o usuário digitar "FIM".
     */
    Optional<StudentData> promptAndReadStudent() {
        System.out.println("----------------------------------------");
        System.out.print("Digite a matricula do aluno (ou 'FIM' para sair): ");
        String id = scanner.nextLine();

        // Corresponde a: IF WS-STUDENT-ID = "FIM"
        if ("FIM".equalsIgnoreCase(id.trim())) {
            return Optional.empty();
        }

        System.out.print("Digite o nome do aluno: ");
        String name = scanner.nextLine();

        List<BigDecimal> grades = new ArrayList<>();
        // Corresponde a: ACCEPT WS-GRADE-1, ACCEPT WS-GRADE-2, ACCEPT WS-GRADE-3
        for (int i = 1; i <= 3; i++) {
            grades.add(readGrade(i));
        }

        return Optional.of(new StudentData(id, name, grades));
    }

    /**
     * Exibe o relatório final com os dados processados do aluno.
     * Corresponde à lógica do parágrafo 500-DISPLAY-RESULT.
     * @param student A entidade Student com os dados a serem exibidos.
     */
    void displayResult(Student student) {
        System.out.println("\n--- Relatorio do Aluno ---");
        System.out.println("Matricula: " + student.getId());
        System.out.println("Nome     : " + student.getName());
        System.out.println("Media    : " + student.getAverage().toPlainString());
        System.out.println("Status   : " + student.getStatus());
        System.out.println("--------------------------\n");
    }

    /**
     * Libera o recurso do Scanner ao final do programa.
     */
    void close() {
        scanner.close();
    }

    /**
     * Método auxiliar para ler uma única nota, com tratamento de erro.
     * @param gradeNumber O número da nota a ser solicitada (1, 2 ou 3).
     * @return A nota lida como um BigDecimal.
     */
    private BigDecimal readGrade(int gradeNumber) {
        while (true) {
            try {
                System.out.print("Digite a nota " + gradeNumber + ": ");
                String input = scanner.nextLine().replace(',', '.');
                return new BigDecimal(input);
            } catch (NumberFormatException e) {
                System.out.println("Erro: Por favor, digite um numero valido.");
            }
        }
    }
}