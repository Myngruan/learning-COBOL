package com.converted.cobol;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Serviço de aplicação principal para o programa COBOL SUBMENU.
 * Orquestra a interação do usuário com um menu de calculadora simples.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Submenu.java
 */
public class Submenu {

    private final UserInterfaceService uiService;
    private final CalculatorService calculatorService;

    /**
     * Constrói o serviço de aplicação, inicializando seus colaboradores.
     */
    public Submenu() {
        // Os serviços são instanciados aqui, mantendo o acoplamento controlado.
        this.uiService = new UserInterfaceService();
        this.calculatorService = new CalculatorService();
    }

    /**
     * Orquestra o fluxo de alto nível, correspondendo ao MAIN-PROCEDURE do COBOL.
     * Este método contém o loop principal do programa e delega as tarefas
     * para os serviços apropriados.
     */
    public void run() {
        try {
            int userOption;
            // Corresponde a: PERFORM P100-INICIALIZAR UNTIL WS-OPCAO = 5.
            do {
                // Corresponde a: PERFORM P200-TELA.
                uiService.displayMenu();
                // Corresponde a: PERFORM P300-ENTRADA-DADOS.
                userOption = uiService.getMenuOption();

                // Corresponde a: EVALUATE WS-OPCAO
                if (userOption == 1) {
                    handleCalculation("SOMA", "--- SOMA ---");
                } else if (userOption == 2) {
                    handleCalculation("SUBTRACAO", "--- SUBTRACAO ---");
                } else if (userOption == 3) {
                    handleCalculation("MULTIPLICACAO", "--- MULTIPLICACAO ---");
                } else if (userOption == 4) {
                    handleCalculation("DIVISAO", "--- DIVISAO ---");
                } else if (userOption == 5) {
                    // WHEN 5
                    uiService.displayMessage("Saindo do sistema...");
                } else {
                    // WHEN OTHER
                    uiService.displayMessage("Opcao invalida!");
                }
            } while (userOption != 5);

            // Corresponde a: PERFORM P900-FINALIZAR.
            uiService.displayGoodbyeMessage();
        } finally {
            uiService.close();
        }
    }

    /**
     * Lida com o fluxo de uma operação de cálculo (obter entradas, calcular, mostrar resultado).
     * @param operationType O tipo de operação (e.g., "SOMA").
     * @param header O cabeçalho a ser exibido para a operação.
     */
    private void handleCalculation(String operationType, String header) {
        uiService.displayMessage(header);
        // Corresponde a: PERFORM P800-ENTRADA-CALCULO.
        CalculationInput input = uiService.getCalculationInputs();

        try {
            CalculationResult result = null;
            // A lógica de negócio real é delegada ao serviço de domínio.
            if ("SOMA".equals(operationType)) {
                // Corresponde a: PERFORM P400-SOMA.
                result = calculatorService.add(input);
            } else if ("SUBTRACAO".equals(operationType)) {
                // Corresponde a: PERFORM P500-SUBTRACAO.
                result = calculatorService.subtract(input);
            } else if ("MULTIPLICACAO".equals(operationType)) {
                // Corresponde a: PERFORM P600-MULTIPLICACAO.
                result = calculatorService.multiply(input);
            } else if ("DIVISAO".equals(operationType)) {
                // Corresponde a: PERFORM P700-DIVISAO.
                result = calculatorService.divide(input);
            }

            if (result != null) {
                // Corresponde a: PERFORM P850-MOSTRA-RESULTADO.
                uiService.displayResult(result);
            }
        } catch (ArithmeticException e) {
            // Corresponde a: IF WS-NUM-2 = ZERO...
            uiService.displayMessage("ERRO: Divisao por zero nao permitida.");
        }
    }

    /**
     * Ponto de entrada da aplicação Java.
     * Apenas instancia e executa o serviço de aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Submenu().run();
    }
}

// ── Serviço de Domínio ── SEM "public" (package-private) ───────────────────
/**
 * Encapsula as regras de negócio de cálculo, correspondendo aos parágrafos
 * de computação (P400 a P700) da PROCEDURE DIVISION.
 * Este serviço é stateless.
 */
class CalculatorService {

    /**
     * Realiza a operação de soma.
     * @param input Os números a serem somados.
     * @return O resultado da soma.
     */
    CalculationResult add(CalculationInput input) {
        // Corresponde a: COMPUTE WS-RESULTADO = WS-NUM-1 + WS-NUM-2.
        int result = input.num1() + input.num2();
        // Corresponde a: MOVE 'SOMA' TO WS-OPERACAO.
        return new CalculationResult("SOMA", result);
    }

    /**
     * Realiza a operação de subtração.
     * @param input Os números para a subtração.
     * @return O resultado da subtração.
     */
    CalculationResult subtract(CalculationInput input) {
        int result = input.num1() - input.num2();
        return new CalculationResult("SUBTRACAO", result);
    }

    /**
     * Realiza a operação de multiplicação.
     * @param input Os números a serem multiplicados.
     * @return O resultado da multiplicação.
     */
    CalculationResult multiply(CalculationInput input) {
        int result = input.num1() * input.num2();
        return new CalculationResult("MULTIPLICACAO", result);
    }

    /**
     * Realiza a operação de divisão.
     * @param input O dividendo e o divisor.
     * @return O resultado da divisão.
     * @throws ArithmeticException se o divisor for zero.
     */
    CalculationResult divide(CalculationInput input) {
        // Corresponde a: IF WS-NUM-2 = ZERO
        if (input.num2() == 0) {
            throw new ArithmeticException("Division by zero");
        }
        int result = input.num1() / input.num2();
        return new CalculationResult("DIVISAO", result);
    }
}

// ── Serviço de Interface ── SEM "public" (package-private) ────────────────
/**
 * Responsável por toda a interação com o console (entrada e saída de dados).
 * Isola a lógica de negócio dos detalhes de I/O do sistema.
 */
class UserInterfaceService {
    private final Scanner scanner;

    UserInterfaceService() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Exibe o menu principal de opções.
     * Corresponde ao parágrafo P200-TELA.
     */
    void displayMenu() {
        System.out.println("\n**********************************");
        System.out.println("*           SUBMENU              *");
        System.out.println("**********************************");
        System.out.println("*   1 - SOMA                     *");
        System.out.println("*   2 - SUBTRACAO                *");
        System.out.println("*   3 - MULTIPLICACAO            *");
        System.out.println("*   4 - DIVISAO                  *");
        System.out.println("*   5 - SAIR                     *");
        System.out.println("**********************************");
    }

    /**
     * Lê a opção do menu digitada pelo usuário.
     * Corresponde ao parágrafo P300-ENTRADA-DADOS.
     * @return O número da opção escolhida.
     */
    int getMenuOption() {
        System.out.print("Escolha uma opcao: ");
        return readIntegerInput();
    }

    /**
     * Lê os dois números para uma operação de cálculo.
     * Corresponde ao parágrafo P800-ENTRADA-CALCULO.
     * @return Um objeto CalculationInput contendo os dois números.
     */
    CalculationInput getCalculationInputs() {
        System.out.print("Digite o primeiro numero: ");
        int num1 = readIntegerInput();
        System.out.print("Digite o segundo numero: ");
        int num2 = readIntegerInput();
        return new CalculationInput(num1, num2);
    }

    /**
     * Exibe o resultado de uma operação.
     * Corresponde ao parágrafo P850-MOSTRA-RESULTADO.
     * @param result O objeto contendo o nome da operação e o valor do resultado.
     */
    void displayResult(CalculationResult result) {
        System.out.printf("O RESULTADO DA %s E: %d%n", result.operationName(), result.value());
    }

    /**
     * Exibe a mensagem final do programa.
     * Corresponde ao parágrafo P900-FINALIZAR.
     */
    void displayGoodbyeMessage() {
        System.out.println("FIM DO PROCESSAMENTO");
    }

    /**
     * Exibe uma mensagem genérica no console.
     * @param message A mensagem a ser exibida.
     */
    void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Fecha o recurso Scanner para evitar vazamentos de recursos.
     */
    void close() {
        scanner.close();
    }

    /**
     * Método auxiliar robusto para ler um inteiro do console,
     * tratando entradas inválidas.
     * @return O inteiro lido.
     */
    private int readIntegerInput() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Entrada invalida. Por favor, digite um numero inteiro: ");
                scanner.next(); // Limpa o buffer do scanner
            }
        }
    }
}

// ── Value Object ── SEM "public" (package-private) ─────────────────────────
/**
 * Um Value Object (usando record) para agrupar os dados de entrada para um cálculo.
 * Corresponde a WS-NUM-1 e WS-NUM-2.
 * @param num1 O primeiro número.
 * @param num2 O segundo número.
 */
record CalculationInput(int num1, int num2) {}

// ── Value Object ── SEM "public" (package-private) ─────────────────────────
/**
 * Um Value Object (usando record) para agrupar os dados de resultado de um cálculo.
 * Corresponde a WS-OPERACAO e WS-RESULTADO.
 * @param operationName O nome da operação realizada.
 * @param value O valor numérico do resultado.
 */
record CalculationResult(String operationName, int value) {}