package com.converted.cobol;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

/**
 * Convertido do programa COBOL: INCLUSAODADOS
 * OBJETIVO: INCLUSAO DE DADOS
 * AUTHOR: LUCAS
 * @author auto-converted
 */
public class Inclusaodados {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Representa o registro do arquivo CLIENTES (CLIENTES-REG).
     */
    static class ClientesReg {
        private static final int FONE_LEN = 9;
        private static final int NOME_LEN = 30;
        private static final int EMAIL_LEN = 40;
        public static final int RECORD_LENGTH = FONE_LEN + NOME_LEN + EMAIL_LEN;

        int clientesFone; // PIC 9(09)
        String clientesNome = ""; // PIC X(30)
        String clientesEmail = ""; // PIC X(40)

        /**
         * Serializa o objeto para um array de bytes de tamanho fixo.
         * @return O registro como um array de bytes.
         */
        public byte[] toBytes() {
            StringBuilder sb = new StringBuilder(RECORD_LENGTH);
            sb.append(String.format("%0" + FONE_LEN + "d", clientesFone));
            sb.append(padRight(clientesNome, NOME_LEN));
            sb.append(padRight(clientesEmail, EMAIL_LEN));
            return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
        }

        /**
         * Preenche o objeto a partir de um array de bytes.
         * @param data O array de bytes lido do arquivo.
         */
        public void fromBytes(byte[] data) {
            String recordString = new String(data, StandardCharsets.ISO_8859_1);
            try {
                this.clientesFone = Integer.parseInt(recordString.substring(0, FONE_LEN).trim());
            } catch (NumberFormatException e) {
                this.clientesFone = 0;
            }
            this.clientesNome = recordString.substring(FONE_LEN, FONE_LEN + NOME_LEN).trim();
            this.clientesEmail = recordString.substring(FONE_LEN + NOME_LEN, RECORD_LENGTH).trim();
        }
    }

    /**
     * Simula um arquivo indexado COBOL usando RandomAccessFile e um índice em memória.
     */
    static class IndexedFileHandler implements AutoCloseable {
        private final String filePath;
        private RandomAccessFile file;
        private final Map<Integer, Long> index = new TreeMap<>();
        private boolean isOpen = false;

        public IndexedFileHandler(String filePath) {
            this.filePath = filePath;
        }

        /**
         * Abre o arquivo. Se não existir, retorna status 35.
         * Se existir, constrói o índice em memória.
         * @return Status da operação (0 para sucesso, 35 para não encontrado).
         */
        public int open() throws IOException {
            File f = new File(filePath);
            if (!f.exists()) {
                return 35; // File not found status
            }
            this.file = new RandomAccessFile(f, "rw");
            buildIndex();
            this.isOpen = true;
            return 0;
        }

        /**
         * Cria um novo arquivo e o abre.
         * @return Status da operação (0 para sucesso).
         */
        public int createAndOpen() throws IOException {
            this.file = new RandomAccessFile(filePath, "rw");
            this.file.setLength(0); // Garante que o arquivo está vazio
            this.isOpen = true;
            return 0;
        }

        /**
         * Lê o arquivo inteiro para construir um índice de chaves para posições de arquivo.
         */
        private void buildIndex() throws IOException {
            index.clear();
            long position = 0;
            byte[] buffer = new byte[ClientesReg.RECORD_LENGTH];
            file.seek(0);
            while (file.read(buffer) != -1) {
                ClientesReg tempReg = new ClientesReg();
                tempReg.fromBytes(buffer);
                index.put(tempReg.clientesFone, position);
                position += ClientesReg.RECORD_LENGTH;
            }
        }

        /**
         * Escreve um novo registro no final do arquivo.
         * @param record O registro a ser escrito.
         * @return Status da operação (0 para sucesso, 22 para chave duplicada).
         */
        public int write(ClientesReg record) throws IOException {
            if (index.containsKey(record.clientesFone)) {
                return 22; // Duplicate key status
            }
            long position = file.length();
            file.seek(position);
            file.write(record.toBytes());
            index.put(record.clientesFone, position);
            return 0;
        }

        @Override
        public void close() throws IOException {
            if (file != null) {
                file.close();
                isOpen = false;
            }
        }
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private String wrkOpcao = "";
    private String wrkModulo = "";
    // private String wrkTecla = ""; // Não utilizado no código fornecido
    private int clientesStatus = 0;

    // ── Handlers de arquivo e console ─────────────────────────────────────
    private IndexedFileHandler clientesFile;
    private final Scanner consoleScanner = new Scanner(System.in);
    private final ClientesReg clientesReg = new ClientesReg();

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public static void main(String[] args) {
        new Inclusaodados().run();
    }

    /**
     * COBOL: 0001-PRINCIPAL SECTION
     */
    public void run() {
        try {
            iniciar();
            processar();
        } catch (Exception e) {
            System.err.println("Erro inesperado no sistema: " + e.getMessage());
            e.printStackTrace();
        } finally {
            finalizar();
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * COBOL: 1000-INICIAR
     */
    private void iniciar() throws IOException {
        clientesFile = new IndexedFileHandler("E:\\COBOL\\CLIENTES.DAT");
        clientesStatus = clientesFile.open();

        if (clientesStatus == 35) {
            // Simula OPEN OUTPUT, CLOSE, OPEN I-O para criar o arquivo
            clientesStatus = clientesFile.createAndOpen();
        }

        if (clientesStatus != 0) {
            throw new IOException("Falha ao abrir ou criar o arquivo de clientes. Status: " + clientesStatus);
        }

        displayTela();
        acceptMenu();
    }

    /**
     * COBOL: 2000-PROCESSAR
     */
    private void processar() throws IOException {
        // O EVALUATE é mapeado para um switch expression do Java 21
        switch (wrkOpcao.toUpperCase()) {
            case "1" -> incluir();
            case "2" -> { /* CONTINUE */ }
            case "3" -> { /* CONTINUE */ }
            case "4" -> { /* CONTINUE */ }
            case "5" -> { /* CONTINUE */ }
            case "X" -> { /* Sai do programa */ }
            default -> System.out.println("ENTRE COM OPCAO CORRETA");
        }
    }

    /**
     * COBOL: 3000-FINALIZAR
     */
    private void finalizar() {
        try {
            if (clientesFile != null) {
                clientesFile.close();
            }
            consoleScanner.close();
            System.out.println("Sistema finalizado.");
        } catch (IOException e) {
            System.err.println("Erro ao fechar o arquivo: " + e.getMessage());
        }
    }

    /**
     * COBOL: 5000-INCLUIR
     */
    private void incluir() throws IOException {
        wrkModulo = "MODULO - INCLUSAO";
        displayTela();
        acceptTelaRegistro();
        
        clientesStatus = clientesFile.write(clientesReg);
        
        // Feedback para o usuário
        if (clientesStatus == 0) {
            System.out.println("\nCliente incluído com sucesso!");
        } else if (clientesStatus == 22) {
            System.out.println("\nErro: Telefone (chave) já existe no cadastro.");
        } else {
            System.out.println("\nErro ao gravar o registro. Status: " + clientesStatus);
        }

        // O código COBOL original faz um ACCEPT MENU aqui, mas o programa termina
        // em seguida. Para simular uma pausa, pedimos para o usuário pressionar Enter.
        System.out.println("\nPressione Enter para continuar...");
        consoleScanner.nextLine();

        // Limpa a tela e volta ao menu para a próxima operação (se o programa estivesse em loop)
        // Como não está, apenas limpamos antes de sair.
        displayTela();
        // acceptMenu(); // Esta chamada no COBOL não tem efeito prático pois o programa termina.
    }

    // ── Simulação da SCREEN SECTION ───────────────────────────────────────

    /**
     * COBOL: 01 TELA
     */
    private void displayTela() {
        // Simula BLANK SCREEN
        for (int i = 0; i < 25; i++) {
            System.out.println();
        }
        // Simula as linhas de cabeçalho
        System.out.println("******************************************************************");
        System.out.println("*                  SISTEMA DE CLIENTES                           *");
        System.out.println("******************************************************************");
        System.out.printf("* %-62s *\n", wrkModulo);
        System.out.println("******************************************************************");
        System.out.println();
    }

    /**
     * COBOL: 01 MENU
     */
    private void acceptMenu() {
        System.out.println("        1 - INCLUIR");
        System.out.println("        2 - CONSULTAR");
        System.out.println("        3 - ALTERAR");
        System.out.println("        4 - EXCLUIR");
        System.out.println("        5 - RELATORIO");
        System.out.println("        X - SAIDA");
        System.out.println();
        System.out.print("        OPCAO......: ");
        wrkOpcao = consoleScanner.nextLine();
    }

    /**
     * COBOL: 01 TELA-REGISTRO
     */
    private void acceptTelaRegistro() {
        // Limpa o objeto de registro antes de preencher
        clientesReg.clientesFone = 0;
        clientesReg.clientesNome = "";
        clientesReg.clientesEmail = "";

        // Leitura do Telefone (Chave)
        while (true) {
            System.out.print("          TELEFONE : ");
            String input = consoleScanner.nextLine();
            if (input.isBlank()) {
                clientesReg.clientesFone = 0;
                break;
            }
            try {
                clientesReg.clientesFone = Integer.parseInt(input);
                if (input.length() > ClientesReg.FONE_LEN) {
                    System.out.println("          ERRO: Telefone não pode ter mais que " + ClientesReg.FONE_LEN + " dígitos.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("          ERRO: Telefone deve ser um número.");
            }
        }

        // Leitura do Nome
        System.out.print("          NOME.... : ");
        clientesReg.clientesNome = consoleScanner.nextLine();

        // Leitura do Email
        System.out.print("          EMAIL... : ");
        clientesReg.clientesEmail = consoleScanner.nextLine();
    }

    // ── Métodos utilitários ───────────────────────────────────────────────

    /**
     * Preenche uma string à direita com espaços até o comprimento desejado.
     * Trunca a string se for maior.
     */
    private static String padRight(String s, int n) {
        if (s == null) {
            s = "";
        }
        if (s.length() > n) {
            return s.substring(0, n);
        }
        return String.format("%-" + n + "s", s);
    }
}