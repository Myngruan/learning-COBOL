package com.converted.cobol;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Convertido do programa COBOL: MENU01
 * <p>
 * OBJETIVO: Apresentar uma tela com fundo colorido e aguardar uma entrada.
 * @author auto-converted
 */
public class Menu01 {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    
    /**
     * COBOL: 77 WRK-OPCAO PIC X(1).
     */
    private String wrkOpcao = "";

    // ── Constantes para controle de terminal (simulando SCREEN SECTION) ───
    
    /**
     * Código ANSI para resetar todas as formatações do terminal.
     */
    private static final String ANSI_RESET = "\u001B[0m";
    
    /**
     * Código ANSI para limpar a tela e posicionar o cursor em (1,1).
     * Simula 'BLANK SCREEN'.
     */
    private static final String ANSI_CLS = "\u001B[H\u001B[2J";
    
    /**
     * Código ANSI para definir a cor de fundo como azul.
     * Simula 'BACKGROUND-COLOR 1'.
     */
    private static final String ANSI_BG_BLUE = "\u001B[44m";

    // ── Ponto de entrada ─────────────────────────────────────────────────
    
    /**
     * Executa a lógica principal do programa, análoga à PROCEDURE DIVISION.
     */
    public void run() {
        try {
            // COBOL: DISPLAY TELA.
            displayTela();
            
            // COBOL: ACCEPT WRK-OPCAO.
            acceptWrkOpcao();
            
            // COBOL: STOP RUN.
            // A execução termina ao final deste método.
        } catch (IOException e) {
            System.err.println("Erro de I/O ao ler a entrada do console: " + e.getMessage());
        } finally {
            // Garante que o terminal seja restaurado ao estado normal.
            termination();
        }
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────

    /**
     * Simula a operação 'DISPLAY TELA' da SCREEN SECTION.
     * <p>
     * Configura a cor de fundo para azul e limpa a tela, preparando-a para
     * a entrada do usuário.
     */
    private void displayTela() {
        // A SCREEN SECTION define uma tela com fundo azul que é limpa.
        // Usamos códigos de escape ANSI para replicar este comportamento em um terminal moderno.
        System.out.print(ANSI_BG_BLUE + ANSI_CLS);
        System.out.flush();
    }

    /**
     * Simula a operação 'ACCEPT WRK-OPCAO'.
     * <p>
     * Lê uma linha da entrada padrão e armazena o primeiro caractere na variável
     * de trabalho 'wrkOpcao'.
     * @throws IOException se ocorrer um erro de I/O.
     */
    private void acceptWrkOpcao() throws IOException {
        // Não fechamos o BufferedReader que envolve System.in para evitar fechar a entrada padrão.
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line = reader.readLine();
        
        if (line != null && !line.isEmpty()) {
            this.wrkOpcao = line.substring(0, 1);
        } else {
            // Comportamento padrão do COBOL para entrada vazia é preencher com espaços.
            this.wrkOpcao = " ";
        }
    }

    /**
     * Executa rotinas de finalização.
     * <p>
     * Neste caso, restaura a cor padrão do terminal para não afetar o console
     * do usuário após a execução do programa.
     */
    private void termination() {
        System.out.print(ANSI_RESET);
        System.out.flush();
    }

    // ── main ─────────────────────────────────────────────────────────────
    
    /**
     * Ponto de entrada principal para a aplicação Java.
     * @param args Argumentos da linha de comando (não utilizados).
     * @throws Exception Propaga exceções para conformidade com o template.
     */
    public static void main(String[] args) throws Exception {
        new Menu01().run();
    }
}