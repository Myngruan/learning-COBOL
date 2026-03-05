package com.converted.cobol;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Convertido do programa COBOL: INCLUINDOREGISTROS
 * OBJETIVO: INCLUINDO REGISTROS
 * AUTOR: LUCAS
 * @author auto-converted
 */
public class Incluindoregistros {

    // ── Inner classes para estruturas de dados (nível 01) ─────────────────

    /**
     * Representa o registro do arquivo CLIENTES (CLIENTS-REG).
     */
    static class ClientsReg {
        // 05 CLIENTES-CHAVE.
        //     10 CLIENTES-FONE PIC 9(09).
        int clientesFone = 0;
        // 05 CLIENTES-NOME     PIC X(30).
        String clientesNome = "";
        // 05 CLIENTES-EMAIL    PIC X(40).
        String clientesEmail = "";

        public static final int RECORD_LENGTH = 9 + 30 + 40; // 79 bytes

        /**
         * Serializa o objeto para um array de bytes de tamanho fixo.
         * @return O array de bytes representando o registro.
         */
        public byte[] toBytes() {
            StringBuilder sb = new StringBuilder(RECORD_LENGTH);
            sb.append(String.format("%09d", clientesFone));
            sb.append(String.format("%-30.30s", clientesNome));
            sb.append(String.format("%-40.40s", clientesEmail));
            return sb.toString().getBytes(StandardCharsets.ISO_8859_1);
        }

        /**
         * Deserializa um array de bytes para um objeto ClientsReg.
         * @param bytes O array de bytes lido do arquivo.
         * @return Um novo objeto ClientsReg.
         */
        public static ClientsReg fromBytes(byte[] bytes) {
            ClientsReg record = new ClientsReg();
            String recordString = new String(bytes, StandardCharsets.ISO_8859_1);
            record.clientesFone = Integer.parseInt(recordString.substring(0, 9).trim());
            record.clientesNome = recordString.substring(9, 39).trim();
            record.clientesEmail = recordString.substring(39, 79).trim();
            return record;
        }
    }

    // ── Gerenciador de Arquivo Indexado (Simulação) ───────────────────────
    /**
     * Simula um arquivo indexado COBOL usando RandomAccessFile e um índice em memória.
     */
    static class IndexedFileManager {
        private final Path filePath;
        private RandomAccessFile file;
        private final Map<Integer, Long> index = new HashMap<>();
        public static final int STATUS_OK = 0;
        public static final int STATUS_FILE_NOT_FOUND = 35;
        public static final int STATUS_ERROR = 99;

        public IndexedFileManager(String path) {
            // TODO: O caminho do arquivo deve ser configurável, não hard-coded.
            this.filePath = Paths.get(path);
        }

        /**
         * Abre o arquivo em modo I-O, criando-o se não existir.
         * @return O status da operação (FILE STATUS).
         */
        public int open_IO() {
            if (!Files.exists(filePath)) {
                return STATUS_FILE_NOT_FOUND;
            }
            try {
                file = new RandomAccessFile(filePath.toFile(), "rw");
                buildIndex();
                return STATUS_OK;
            } catch (IOException e) {
                System.err.println("Erro ao abrir arquivo I-O: " + e.getMessage());
                return STATUS_ERROR;
            }
        }

        /**
         * Cria um novo arquivo vazio.
         * @return O status da operação.
         */
        public int open_Output() {
            try {
                File f = filePath.toFile();
                if (f.exists()) f.delete();
                f.createNewFile();
                return STATUS_OK;
            } catch (IOException e) {
                System.err.println("Erro ao criar arquivo: " + e.getMessage());
                return STATUS_ERROR;
            }
        }

        /**
         * Fecha o arquivo.
         */
        public void close() {
            try {
                if (file != null) {
                    file.close();
                }
            } catch (IOException e) {
                System.err.println("Erro ao fechar arquivo: " + e.getMessage());
            }
        }

        /**
         * Lê o arquivo inteiro para construir o índice em memória.
         */
        private void buildIndex() throws IOException {
            index.clear();
            long position = 0;
            file.seek(0);
            byte[] buffer = new byte[ClientsReg.RECORD_LENGTH];
            while (file.read(buffer) != -1) {
                ClientsReg record = ClientsReg.fromBytes(buffer);
                index.put(record.clientesFone, position);
                position += ClientsReg.RECORD_LENGTH;
            }
        }
    }

    // ── Utilitário de Console (Simulação de SCREEN SECTION) ───────────────
    static class Console {
        // ANSI escape codes para manipulação de tela
        private static final String ESC = "\u001B[";
        public static final String CLS = ESC + "2J" + ESC + "H";
        public static final String ERASE_EOL = ESC + "K";

        // Cores de fundo (BACKGROUND-COLOR)
        private static final String[] BG_COLORS = {
            "",         // 0 - N/A
            ESC + "44m", // 1 - Blue
            ESC + "42m", // 2 - Green
            ESC + "46m", // 3 - Cyan
            ESC + "41m", // 4 - Red
            ESC + "45m", // 5 - Magenta
            ESC + "43m", // 6 - Yellow
            ESC + "47m"  // 7 - White
        };

        // Cores de fonte (FOREGROUND-COLOR)
        private static final String[] FG_COLORS = {
            ESC + "30m", // 0 - Black
            ESC + "34m", // 1 - Blue
            ESC + "32m", // 2 - Green
            ESC + "36m", // 3 - Cyan
            ESC + "31m", // 4 - Red
            ESC + "35m", // 5 - Magenta
            ESC + "33m", // 6 - Yellow
            ESC + "37m"  // 7 - White
        };
        
        private static final String RESET_COLOR = ESC + "0m";

        public static void printAt(int line, int col, String text, int fg, int bg) {
            System.out.print(ESC + line + ";" + col + "H"); // Posiciona o cursor
            if (bg > 0 && bg < BG_COLORS.length) System.out.print(BG_COLORS[bg]);
            if (fg >= 0 && fg < FG_COLORS.length) System.out.print(FG_COLORS[fg]);
            System.out.print(text);
            System.out.print(RESET_COLOR);
        }
        
        public static void printAt(int line, int col, String text) {
             System.out.print(ESC + line + ";" + col + "H");
             System.out.print(text);
        }
    }

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    private String wrkOpcao = "";
    private String wrkModulo = "";
    private String wrkTecla = "";
    private int clientesStatus = 0;

    // ── Handlers de arquivo (FILE SECTION) ────────────────────────────────
    private IndexedFileManager clientesFile = new IndexedFileManager("C:\\Users\\Lucas\\Desktop\\Workspace\\learning-COBOL\\cobol\\CLIENTES.DAT");
    private Scanner scanner = new Scanner(System.in);

    // ── Ponto de entrada ─────────────────────────────────────────────────
    public void run() {
        principal();
    }

    /**
     * Parágrafo principal que orquestra a execução.
     * COBOL: 0001-PRINCIPAL SECTION.
     */
    private void principal() {
        iniciar();
        processar();
        finalizar();
    }

    /**
     * Inicialização do programa.
     * COBOL: 1000-INICIAR.
     */
    private void iniciar() {
        // OPEN I-O CLIENTES
        clientesStatus = clientesFile.open_IO();
        
        // IF CLIENTES-STATUS = 35 THEN
        if (clientesStatus == IndexedFileManager.STATUS_FILE_NOT_FOUND) {
            // OPEN OUTPUT CLIENTES
            clientesStatus = clientesFile.open_Output();
            // CLOSE CLIENTES
            clientesFile.close();
            // OPEN I-O CLIENTES
            clientesStatus = clientesFile.open_IO();
        }
        
        if (clientesStatus != IndexedFileManager.STATUS_OK) {
            System.err.println("Falha crítica ao inicializar o arquivo de clientes. Status: " + clientesStatus);
            System.exit(1);
        }

        displayTela();
        acceptMenu();
    }

    /**
     * Processamento principal baseado na opção do usuário.
     * COBOL: 2000-PROCESSAR.
     */
    private void processar() {
        // EVALUATE WRK-OPCAO
        switch (wrkOpcao.toUpperCase()) {
            case "1" -> incluir();
            case "2" -> {
                // CONTINUE
                // TODO: Implementar lógica de CONSULTA
            }
            case "3" -> {
                // CONTINUE
                // TODO: Implementar lógica de ALTERAÇÃO
            }
            case "4" -> {
                // CONTINUE
                // TODO: Implementar lógica de EXCLUSÃO
            }
            case "5" -> {
                // CONTINUE
                // TODO: Implementar lógica de RELATÓRIO
            }
            default -> {
                // IF WRK-OPCAO NOT EQUAL 'X'
                if (!"X".equalsIgnoreCase(wrkOpcao)) {
                    Console.printAt(16, 15, "ENTRE COM A OPCAO CORRETA");
                    scanner.nextLine(); // Pausa
                }
            }
        }
    }

    /**
     * Finalização do programa.
     * COBOL: 3000-FINALIZAR.
     */
    private void finalizar() {
        // CLOSE CLIENTES
        clientesFile.close();
        scanner.close();
        System.out.println("Sistema finalizado.");
    }

    /**
     * Módulo de inclusão de registros.
     * COBOL: 5000-INCLUIR.
     */
    private void incluir() {
        // MOVE 'MODULO - INCLUSAO ' TO WRK-MODULO.
        wrkModulo = "MODULO - INCLUSAO        "; // 25 caracteres
        
        // DISPLAY TELA.
        displayTela();
        
        // TODO: A lógica de inclusão real (pedir dados e gravar) não está no COBOL original.
        // Seria implementada aqui.
        
        // ACCEPT WRK-TECLA AT 1620.
        Console.printAt(16, 1, "Pressione Enter para continuar...");
        wrkTecla = scanner.nextLine();
    }

    /**
     * Desenha a tela principal.
     * COBOL: SCREEN SECTION - 01 TELA.
     */
    private void displayTela() {
        // 10 BLANK SCREEN.
        System.out.print(Console.CLS);
        
        // 10 LINE 01 COLUMN 01 PIC X(20) ERASE EOL BACKGROUND-COLOR 3.
        Console.printAt(1, 1, " ".repeat(80), -1, 3); // Limpa a linha com a cor de fundo
        
        // 10 LINE 01 COLUMN 25 PIC X(20) BACKGROUND-COLOR 3 FOREGROUND-COLOR 0 FROM 'SISTEMA DE CLIENTES'.
        Console.printAt(1, 25, "SISTEMA DE CLIENTES", 0, 3);
        
        // 10 LINE 02 COLUMN 01 PIC X(25) ERASE EOL BACKGROUND-COLOR 1 FROM WRK-MODULO.
        Console.printAt(2, 1, " ".repeat(80), -1, 1); // Limpa a linha com a cor de fundo
        Console.printAt(2, 1, wrkModulo, 7, 1); // Foreground White (7)
    }

    /**
     * Desenha o menu e aceita a opção do usuário.
     * COBOL: SCREEN SECTION - 01 MENU.
     */
    private void acceptMenu() {
        Console.printAt(7, 15, "1 - INCLUIR");
        Console.printAt(8, 15, "2 - CONSULTAR");
        Console.printAt(9, 15, "3 - ALTERAR");
        Console.printAt(10, 15, "4 - EXCLUIR");
        Console.printAt(11, 15, "5 - RELATORIO");
        Console.printAt(12, 15, "X - SAIDA");
        Console.printAt(14, 15, "OPCAO: ");
        
        // Posiciona o cursor para a entrada do usuário
        System.out.print(Console.ESC + "14;23H");
        
        if (scanner.hasNextLine()) {
            wrkOpcao = scanner.nextLine();
            if (wrkOpcao.length() > 1) {
                wrkOpcao = wrkOpcao.substring(0, 1);
            }
        } else {
            wrkOpcao = "X"; // Default to exit on EOF
        }
    }

    // ── main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new Incluindoregistros().run();
    }
}