package com.converted.cobol;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Convertido do programa COBOL: EXCLUINDOREGISTROS
 * OBJETIVO: EXCLUINDO REGISTROS
 * @author LRM (auto-converted)
 */
public class Excluindoregistros {

    // ── Constantes e Handlers ───────────────────────────────────────────────
    private static final String CLIENTES_FILE_PATH = "CLIENTES.DAT";
    private Scanner scanner = new Scanner(System.in);

    // ── Estrutura de dados para o arquivo (FILE SECTION) ──────────────────
    /**
     * Representa o registro do arquivo CLIENTES.DAT (01 CLIENTES-REG).
     */
    static class ClientesReg implements Serializable {
        private static final long serialVersionUID = 1L;

        // 05 CLIENTES-CHAVE -> 10 CLIENTES-FONE PIC 9(09).
        int clientesFone;
        // 05 CLIENTES-NOME PIC X(30).
        String clientesNome = "";
        // 05 CLIENTES-EMAIL PIC X(40).
        String clientesEmail = "";

        @Override
        public String toString() {
            return String.format("Telefone: %09d\nNome....: %s\nEmail...: %s",
                clientesFone, clientesNome, clientesEmail);
        }
    }

    // ── Simulação do arquivo indexado ───────────────────────────────────────
    private Map<Integer, ClientesReg> clientesFile;

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private String wrkOpcao = "";
    private String wrkModulo = "";
    private String wrkTecla = "";
    private int clientesStatus = 0;
    private String wrkMsgerro = "";

    // ── Ponto de entrada ───────────────────────────────────────────────────
    public static void main(String[] args) {
        new Excluindoregistros().run();
    }

    /**
     * Lógica principal, convertida de 0001-PRINCIPAL SECTION.
     */
    public void run() {
        iniciar();
        // O PERFORM UNTIL original continha uma falha lógica (o menu não era
        // re-exibido). A lógica foi corrigida para um loop interativo padrão.
        do {
            montatela();
            processar();
        } while (!wrkOpcao.equalsIgnoreCase("X"));
        finalizar();
    }

    // ── Parágrafos convertidos em métodos ───────────────────────────────────

    /**
     * Lógica de inicialização, convertida de 1000-INICIAR.
     * Abre o arquivo de clientes ou o cria se não existir.
     */
    @SuppressWarnings("unchecked")
    private void iniciar() {
        // OPEN I-O CLIENTES
        try (InputStream fileIn = new FileInputStream(CLIENTES_FILE_PATH);
             ObjectInputStream objIn = new ObjectInputStream(fileIn)) {
            clientesFile = (Map<Integer, ClientesReg>) objIn.readObject();
            clientesStatus = 0; // Sucesso
        } catch (FileNotFoundException e) {
            // IF CLIENTES-STATUS = 35 THEN ... (File not found)
            // Cria um novo mapa vazio, que será salvo ao finalizar.
            clientesFile = new LinkedHashMap<>();
            clientesStatus = 0; // Consideramos sucesso após a "criação" em memória
            System.out.println("Info: Arquivo " + CLIENTES_FILE_PATH + " não encontrado. Um novo será criado.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro crítico ao ler o arquivo de dados: " + e.getMessage());
            clientesStatus = 99; // Erro grave
            System.exit(1);
        }
    }

    /**
     * Monta a tela e o menu, convertida de 1100-MONTATELA.
     */
    private void montatela() {
        displayTela();
        displayMenu();
        wrkOpcao = scanner.nextLine().trim().toUpperCase();
        if (wrkOpcao.isEmpty()) {
            wrkOpcao = " "; // Evita NullPointerException e trata entrada vazia
        }
    }

    /**
     * Processa a opção do usuário, convertida de 2000-PROCESSAR.
     */
    private void processar() {
        // MOVE SPACES TO ...
        wrkMsgerro = "";

        // EVALUATE WRK-OPCAO
        switch (wrkOpcao) {
            case "1" -> {
                wrkModulo = "INCLUIR CLIENTES";
                incluir();
            }
            case "2" -> {
                wrkModulo = "CONSULTAR CLIENTES";
                consultar();
            }
            case "3" -> {
                // CONTINUE
                wrkModulo = "ALTERAR CLIENTES";
                wrkMsgerro = "Função não implementada.";
                displayMostraErro();
            }
            case "4" -> {
                wrkModulo = "EXCLUIR CLIENTES";
                excluir();
            }
            case "5" -> {
                // CONTINUE
                wrkModulo = "RELATÓRIO DE CLIENTES";
                wrkMsgerro = "Função não implementada.";
                displayMostraErro();
            }
            case "X" -> {
                // Saída do loop
            }
            default -> {
                // IF WRK-OPCAO NOT EQUAL 'X'
                wrkMsgerro = "ENTRE COM OPCAO CORRETA";
                displayMostraErro();
            }
        }
    }

    /**
     * Lógica de finalização, convertida de 3000-FINALIZAR (parágrafo implícito).
     * Salva os dados no arquivo.
     */
    private void finalizar() {
        try (OutputStream fileOut = new FileOutputStream(CLIENTES_FILE_PATH);
             ObjectOutputStream objOut = new ObjectOutputStream(fileOut)) {
            objOut.writeObject(clientesFile);
            clientesStatus = 0; // Sucesso
            System.out.println("\nDados salvos com sucesso. Programa finalizado.");
        } catch (IOException e) {
            System.err.println("Erro crítico ao salvar o arquivo de dados: " + e.getMessage());
            clientesStatus = 99; // Erro grave
        }
    }

    /**
     * Implementação da lógica de inclusão (5000-INCLUIR).
     */
    private void incluir() {
        displayTela();
        System.out.println("--- Inclusão de Novo Cliente ---");
        try {
            System.out.print("TELEFONE (9 dígitos): ");
            int fone = Integer.parseInt(scanner.nextLine());

            if (clientesFile.containsKey(fone)) {
                wrkMsgerro = "ERRO: Cliente já cadastrado.";
                displayMostraErro();
                return;
            }

            ClientesReg novoReg = new ClientesReg();
            novoReg.clientesFone = fone;

            System.out.print("NOME....: ");
            novoReg.clientesNome = padRight(scanner.nextLine(), 30);

            System.out.print("EMAIL...: ");
            novoReg.clientesEmail = padRight(scanner.nextLine(), 40);

            clientesFile.put(fone, novoReg);
            wrkMsgerro = "Cliente incluído com sucesso!";
            displayMostraErro();

        } catch (NumberFormatException e) {
            wrkMsgerro = "ERRO: Telefone inválido.";
            displayMostraErro();
        }
    }

    /**
     * Implementação da lógica de consulta (6000-CONSULTAR).
     */
    private void consultar() {
        displayTela();
        System.out.println("--- Consulta de Cliente ---");
        try {
            System.out.print("Digite o TELEFONE a consultar: ");
            int fone = Integer.parseInt(scanner.nextLine());

            ClientesReg reg = clientesFile.get(fone);

            if (reg == null) {
                wrkMsgerro = "ERRO: Cliente não encontrado.";
                displayMostraErro();
            } else {
                displayTelaRegistro(reg);
                pause();
            }
        } catch (NumberFormatException e) {
            wrkMsgerro = "ERRO: Telefone inválido.";
            displayMostraErro();
        }
    }

    /**
     * Implementação da lógica de exclusão (8000-EXCLUIR).
     */
    private void excluir() {
        displayTela();
        System.out.println("--- Exclusão de Cliente ---");
        try {
            System.out.print("Digite o TELEFONE a excluir: ");
            int fone = Integer.parseInt(scanner.nextLine());

            ClientesReg reg = clientesFile.get(fone);

            if (reg == null) {
                wrkMsgerro = "ERRO: Cliente não encontrado.";
                displayMostraErro();
                return;
            }

            displayTelaRegistro(reg);
            System.out.print("\nConfirma a exclusão? (S/N): ");
            String confirmacao = scanner.nextLine().toUpperCase();

            if (confirmacao.equals("S")) {
                clientesFile.remove(fone);
                wrkMsgerro = "Cliente excluído com sucesso.";
            } else {
                wrkMsgerro = "Exclusão cancelada.";
            }
            displayMostraErro();

        } catch (NumberFormatException e) {
            wrkMsgerro = "ERRO: Telefone inválido.";
            displayMostraErro();
        }
    }

    // ── Métodos de UI (SCREEN SECTION) ──────────────────────────────────────

    /**
     * Exibe o cabeçalho da tela (01 TELA).
     */
    private void displayTela() {
        clearScreen();
        System.out.println("================================================================================");
        System.out.println("=                      SISTEMA DE CLIENTES                                     =");
        System.out.println("================================================================================");
        System.out.printf("MÓDULO: %-60s\n", wrkModulo);
        System.out.println("--------------------------------------------------------------------------------");
    }

    /**
     * Exibe o menu de opções (01 MENU).
     */
    private void displayMenu() {
        System.out.println("\n");
        System.out.println("           1 - INCLUIR");
        System.out.println("           2 - CONSULTAR");
        System.out.println("           3 - ALTERAR");
        System.out.println("           4 - EXCLUIR");
        System.out.println("           5 - RELATORIO");
        System.out.println("           X - SAIDA");
        System.out.print("           OPCAO......: ");
    }

    /**
     * Exibe os dados de um registro (01 TELA-REGISTRO).
     * @param reg O registro de cliente a ser exibido.
     */
    private void displayTelaRegistro(ClientesReg reg) {
        System.out.println("\n--- Dados do Cliente ---");
        System.out.printf("          TELEFONE : %09d\n", reg.clientesFone);
        System.out.printf("          NOME.... : %s\n", reg.clientesNome.trim());
        System.out.printf("          EMAIL... : %s\n", reg.clientesEmail.trim());
        System.out.println("------------------------");
    }

    /**
     * Exibe uma mensagem de erro ou status (01 MOSTRA-ERRO).
     */
    private void displayMostraErro() {
        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.println("MSG: " + wrkMsgerro);
        System.out.println("--------------------------------------------------------------------------------");
        pause();
    }

    // ── Métodos utilitários ─────────────────────────────────────────────────

    /**
     * Simula o BLANK SCREEN limpando o console.
     */
    private void clearScreen() {
        // Tenta limpar o console. Funciona na maioria dos terminais modernos.
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Se falhar, imprime 50 linhas em branco como fallback.
            for (int i = 0; i < 50; i++) System.out.println();
        }
    }

    /**
     * Pausa a execução e espera o usuário pressionar Enter.
     */
    private void pause() {
        System.out.print("\nPressione Enter para continuar...");
        scanner.nextLine();
    }

    /**
     * Garante que a string tenha um tamanho fixo, preenchendo com espaços.
     * @param s A string original.
     * @param length O tamanho desejado.
     * @return A string com padding.
     */
    private String padRight(String s, int length) {
        if (s == null) {
            s = "";
        }
        if (s.length() > length) {
            return s.substring(0, length);
        }
        return String.format("%-" + length + "s", s);
    }
}