package com.converted.cobol;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: INCLUINDOREGISTROS
 * OBJETIVO: INCLUINDO REGISTROS
 * AUTOR: LUCAS
 * @author auto-converted
 */
public class Incluindoregistros {

    // ── Constantes ────────────────────────────────────────────────────────
    private static final String CLIENTES_FILE_PATH = "C:\\Users\\Lucas\\Desktop\\Workspace\\learning-COBOL\\cobol\\CLIENTES.DAT";
    private static final int CLIENTES_RECORD_LENGTH = 79; // 9 (FONE) + 30 (NOME) + 40 (EMAIL)

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────
    /**
     * Representa o registro do arquivo CLIENTES (CLIENTS-REG).
     */
    static class ClientsReg {
        // 05 CLIENTES-CHAVE.
        //    10 CLIENTES-FONE PIC 9(09).
        int clientesFone = 0;

        // 05 CLIENTES-NOME     PIC X(30).
        String clientesNome = "";

        // 05 CLIENTES-EMAIL    PIC X(40).
        String clientesEmail = "";

        /**
         * Formata o registro para uma string de tamanho fixo para gravação no arquivo.
         * @return Uma string representando o registro.
         */
        public String formatForFile() {
            StringBuilder sb = new StringBuilder(CLIENTES_RECORD_LENGTH);
            // Formata o telefone com zeros à esquerda
            sb.append(String.format("%09d", clientesFone));
            // Formata o nome com espaços à direita
            sb.append(String.format("%-30.30s", clientesNome));
            // Formata o email com espaços à direita
            sb.append(String.format("%-40.40s", clientesEmail));
            return sb.toString();
        }

        /**
         * Popula o registro a partir de uma string de tamanho fixo lida do arquivo.
         * @param recordString A string lida do arquivo.
         */
        public void parseFromFile(String recordString) {
            if (recordString != null && recordString.length() >= CLIENTES_RECORD_LENGTH) {
                this.clientesFone = Integer.parseInt(recordString.substring(0, 9).trim());
                this.clientesNome = recordString.substring(9, 39).trim();
                this.clientesEmail = recordString.substring(39, 79).trim();
            }
        }
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // 77 WRK-OPCAO    PIC X(1).
    private String wrkOpcao = "";
    // 77 WRK-MODULO   PIC X(25).
    private String wrkModulo = "";
    // 77 WRK-TECLA    PIC X(1).
    private String wrkTecla = "";
    // 77 CLIENTES-STATUS   PIC 9(02).
    private int clientesStatus = 0;

    // ── Handlers de arquivo (FILE SECTION) ────────────────────────────────
    // SELECT CLIENTES ASSIGN TO '...' ORGANIZATION IS INDEXED ACCESS MODE IS RANDOM
    // A conversão para Java usa RandomAccessFile como uma aproximação.
    // Uma migração real para um arquivo indexado exigiria um banco de dados (H2, SQLite)
    // ou uma biblioteca de armazenamento chave-valor.
    private RandomAccessFile clientesFile;

    // ── Utilitários de Console ────────────────────────────────────────────
    private final Scanner consoleScanner = new Scanner(System.in);

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        principal();
    }

    /**
     * Parágrafo principal que orquestra a execução do programa.
     * COBOL: 0001-PRINCIPAL SECTION.
     */
    private void principal() {
        try {
            iniciar();
            processar();
        } finally {
            finalizar();
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Inicializa o programa, abre arquivos e exibe a tela inicial.
     * COBOL: 1000-INICIAR.
     */
    private void iniciar() {
        // OPEN I-O CLIENTES
        // IF CLIENTES-STATUS = 35 THEN ...
        // O código COBOL tenta abrir o arquivo e, se não existir (status 35),
        // cria-o abrindo para OUTPUT e depois reabre para I-O.
        try {
            File file = new File(CLIENTES_FILE_PATH);
            if (!file.exists()) {
                // Simula OPEN OUTPUT para criar o arquivo
                new RandomAccessFile(file, "rw").close();
                clientesStatus = 0; // Arquivo criado com sucesso
                System.out.println("Arquivo CLIENTES.DAT não encontrado, um novo foi criado.");
            }
            clientesFile = new RandomAccessFile(file, "rw");
            clientesStatus = 0; // Sucesso
        } catch (IOException e) {
            System.err.println("Erro ao abrir o arquivo CLIENTES.DAT: " + e.getMessage());
            clientesStatus = 99; // Status de erro genérico
            System.exit(1); // Encerra se o arquivo não puder ser aberto
        }

        displayTela();
        displayMenuAndAccept();
    }

    /**
     * Processa a opção do usuário.
     * COBOL: 2000-PROCESSAR.
     */
    private void processar() {
        // EVALUATE WRK-OPCAO
        if ("1".equals(wrkOpcao)) {
            // WHEN 1 PERFORM 5000-INCLUIR
            incluir();
        } else if ("2".equals(wrkOpcao)) {
            // WHEN 2 CONTINUE
            // TODO: Implementar lógica de consulta
        } else if ("3".equals(wrkOpcao)) {
            // WHEN 3 CONTINUE
            // TODO: Implementar lógica de alteração
        } else if ("4".equals(wrkOpcao)) {
            // WHEN 4 CONTINUE
            // TODO: Implementar lógica de exclusão
        } else if ("5".equals(wrkOpcao)) {
            // WHEN 5 CONTINUE
            // TODO: Implementar lógica de relatório
        } else {
            // WHEN OTHER
            if (!"X".equalsIgnoreCase(wrkOpcao)) {
                System.out.println("ENTRE COM A OPCAO CORRETA");
            }
        }
    }

    /**
     * Finaliza o programa, fechando os arquivos.
     * COBOL: 3000-FINALIZAR.
     */
    private void finalizar() {
        // CLOSE CLIENTES
        try {
            if (clientesFile != null) {
                clientesFile.close();
            }
        } catch (IOException e) {
            System.err.println("Erro ao fechar o arquivo CLIENTES.DAT: " + e.getMessage());
        }
        consoleScanner.close();
        System.out.println("Programa finalizado.");
    }

    /**
     * Módulo de inclusão de registros.
     * COBOL: 5000-INCLUIR.
     */
    private void incluir() {
        // MOVE 'MODULO - INCLUSAO ' TO WRK-MODULO.
        wrkModulo = "MODULO - INCLUSAO";
        displayTela();

        // TODO: A lógica de inclusão real (ACCEPT dos campos e WRITE no arquivo)
        // não está presente no código COBOL original.
        // A implementação abaixo simula a espera por uma tecla.
        System.out.println("\n*** TELA DE INCLUSAO ***");
        System.out.println("Funcionalidade de inclusão a ser implementada.");
        System.out.println("Pressione Enter para voltar ao menu...");

        // ACCEPT WRK-TECLA AT 1620.
        wrkTecla = consoleScanner.nextLine();
    }

    // ── Rotinas de Tela (SCREEN SECTION) ──────────────────────────────────

    /**
     * Exibe o cabeçalho da tela.
     * COBOL: 01 TELA.
     */
    private void displayTela() {
        // 10 BLANK SCREEN.
        // Simula a limpeza da tela imprimindo várias linhas em branco.
        for (int i = 0; i < 25; i++) {
            System.out.println();
        }

        // 10 LINE 01 COLUMN 01 PIC X(20) ERASE EOL BACKGROUND-COLOR 3.
        // 10 LINE 01 COLUMN 25 PIC X(20) BACKGROUND-COLOR 3 FOREGROUND-COLOR 0 FROM 'SISTEMA DE CLIENTES'.
        System.out.println("================================================================================");
        System.out.println("                        SISTEMA DE CLIENTES");
        
        // 10 LINE 02 COLUMN 01 PIC X(25) ERASE EOL BACKGROUND-COLOR 1 FROM WRK-MODULO.
        System.out.println(String.format("%-79.79s", wrkModulo));
        System.out.println("================================================================================");
        System.out.println();
    }

    /**
     * Exibe o menu de opções e captura a entrada do usuário.
     * COBOL: 01 MENU.
     */
    private void displayMenuAndAccept() {
        System.out.println("           1 - INCLUIR");
        System.out.println("           2 - CONSULTAR");
        System.out.println("           3 - ALTERAR");
        System.out.println("           4 - EXCLUIR");
        System.out.println("           5 - RELATORIO");
        System.out.println("           X - SAIDA");
        System.out.println();
        System.out.print("           OPCAO: ");

        // 05 LINE 14 COLUMN 23 USING WRK-OPCAO.
        wrkOpcao = consoleScanner.nextLine().toUpperCase();
        if (wrkOpcao.isEmpty()) {
            wrkOpcao = " "; // Evita NullPointerException e simula entrada de um caractere
        } else {
            wrkOpcao = wrkOpcao.substring(0, 1);
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Incluindoregistros().run();
    }
}