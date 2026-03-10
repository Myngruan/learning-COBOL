package com.converted.cobol;

import java.util.Scanner;

/**
 * Serviço de aplicação principal para o programa COBOL VALIDANDOESCOLHAMENU.
 * Orquestra a interação com o usuário e o processamento das opções do menu.
 * Esta é a ÚNICA classe public do arquivo. Nome do arquivo: Validandoescolhamenu.java
 */
public class Validandoescolhamenu {

    private final MenuInteractionService interactionService;
    private final MenuOptionService optionService;

    /**
     * Construtor que inicializa os serviços necessários.
     */
    public Validandoescolhamenu() {
        this.interactionService = new MenuInteractionService();
        this.optionService = new MenuOptionService();
    }

    /**
     * Orquestra o fluxo de alto nível, correspondendo à MAIN-PROCEDURE do COBOL.
     * Executa o ciclo de menu até que o usuário escolha a opção de sair.
     */
    public void run() {
        try {
            MenuOption userOption;
            do {
                // Corresponde ao início do parágrafo 1000-INICIALIZAR
                interactionService.displayMenu();
                userOption = interactionService.getUserOption();

                // Corresponde ao PERFORM 2000-PROCESSAR
                String resultMessage = optionService.processOption(userOption);
                interactionService.displayMessage(resultMessage);

            } while (!userOption.isExitOption()); // Corresponde ao UNTIL WS-OPCAO = '5'

            // Corresponde ao PERFORM 3000-FINALIZAR
            interactionService.displayTerminationMessage();

        } finally {
            interactionService.close();
        }
    }

    /**
     * Ponto de entrada da aplicação.
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        new Validandoescolhamenu().run();
    }
}

// ── Value Object ── SEM "public" (package-private) ──────────────────────────
/**
 * Representa a escolha do usuário no menu (WS-OPCAO).
 * Como um Value Object, ele não tem identidade, apenas valor.
 */
class MenuOption {
    private final String value;

    /**
     * Constrói uma opção de menu a partir da entrada do usuário.
     * @param value O valor digitado pelo usuário.
     */
    MenuOption(String value) {
        // Garante que o valor não seja nulo para evitar NullPointerException
        this.value = (value != null) ? value.trim() : "";
    }

    /**
     * Retorna o valor da opção.
     * @return O valor como String.
     */
    String getValue() {
        return value;
    }

    /**
     * Verifica se esta é a opção de sair do sistema.
     * Encapsula a lógica de 'WS-OPCAO = '5''.
     * @return true se for a opção de sair, false caso contrário.
     */
    boolean isExitOption() {
        return "5".equals(this.value);
    }
}

// ── Serviço de Infraestrutura (I/O) ── SEM "public" (package-private) ──────
/**
 * Responsável por toda a interação com o console (entrada e saída).
 * Isola as operações de I/O (ACCEPT e DISPLAY) do resto da lógica.
 */
class MenuInteractionService {
    private final Scanner scanner;

    MenuInteractionService() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Exibe o menu de opções, correspondendo aos DISPLAYs em 1000-INICIALIZAR.
     */
    void displayMenu() {
        System.out.println("-----------------------------------------");
        System.out.println("MENU DE OPCOES");
        System.out.println("-----------------------------------------");
        System.out.println("1 - OPCAO 1");
        System.out.println("2 - OPCAO 2");
        System.out.println("3 - OPCAO 3");
        System.out.println("4 - OPCAO 4");
        System.out.println("5 - SAIR");
        System.out.println("-----------------------------------------");
    }

    /**
     * Solicita e captura a entrada do usuário, correspondendo ao ACCEPT WS-OPCAO.
     * @return Um objeto MenuOption com a escolha do usuário.
     */
    MenuOption getUserOption() {
        System.out.print("DIGITE A OPCAO DESEJADA: ");
        String input = scanner.nextLine();
        return new MenuOption(input);
    }

    /**
     * Exibe uma mensagem genérica no console, correspondendo ao DISPLAY WS-MENSAGEM.
     * @param message A mensagem a ser exibida.
     */
    void displayMessage(String message) {
        System.out.println(message);
    }

    /**
     * Exibe a mensagem de finalização do programa, correspondendo a 3000-FINALIZAR.
     */
    void displayTerminationMessage() {
        System.out.println("FIM DO PROGRAMA");
    }

    /**
     * Fecha os recursos de I/O, como o Scanner.
     */
    void close() {
        scanner.close();
    }
}

// ── Serviço de Domínio ── SEM "public" (package-private) ────────────────────
/**
 * Encapsula a lógica de negócio para processar uma opção de menu.
 * Corresponde ao parágrafo 2000-PROCESSAR.
 */
class MenuOptionService {

    /**
     * Processa a opção de menu escolhida e retorna a mensagem correspondente.
     * Replica a lógica do EVALUATE do COBOL.
     * @param option A opção escolhida pelo usuário.
     * @return Uma String contendo a mensagem de resultado.
     */
    String processOption(MenuOption option) {
        // Mapeamento direto da lógica EVALUATE TRUE
        String choice = option.getValue();

        if ("1".equals(choice)) {
            // WHEN WS-OPCAO = '1' MOVE 'OPCAO 1 ESCOLHIDA' TO WS-MENSAGEM.
            return "OPCAO 1 ESCOLHIDA";
        } else if ("2".equals(choice)) {
            // WHEN WS-OPCAO = '2' MOVE 'OPCAO 2 ESCOLHIDA' TO WS-MENSAGEM.
            return "OPCAO 2 ESCOLHIDA";
        } else if ("3".equals(choice)) {
            // WHEN WS-OPCAO = '3' MOVE 'OPCAO 3 ESCOLHIDA' TO WS-MENSAGEM.
            return "OPCAO 3 ESCOLHIDA";
        } else if ("4".equals(choice)) {
            // WHEN WS-OPCAO = '4' MOVE 'OPCAO 4 ESCOLHIDA' TO WS-MENSAGEM.
            return "OPCAO 4 ESCOLHIDA";
        } else if ("5".equals(choice)) {
            // WHEN WS-OPCAO = '5' MOVE 'SAINDO DO SISTEMA' TO WS-MENSAGEM.
            return "SAINDO DO SISTEMA";
        } else {
            // WHEN OTHER MOVE 'OPCAO INVALIDA' TO WS-MENSAGEM.
            // Também cobre a condição 88 OPCAO-VALIDA implicitamente.
            return "OPCAO INVALIDA";
        }
    }
}