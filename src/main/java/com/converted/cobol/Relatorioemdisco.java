package com.converted.cobol;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Classe convertida do programa COBOL: RELATORIOEMDISCO
 * 
 * Arquivo original: RELATORIOEMDISCO.cbl
 * 
 * ⚠️ Conversão via regras - revisar manualmente
 *
 * @generated Conversão automática COBOL → Java 21
 * @since 2026-03-05
 */
public class Relatorioemdisco {

    // ========== Campos ==========

    /** Origem COBOL: WRK-OPCAO
    PIC: X(1) */
    private String wrkOpcao;
    /** Origem COBOL: WRK-MODULO
    PIC: X(25) */
    private String wrkModulo;
    /** Origem COBOL: WRK-TECLA
    PIC: X(1) */
    private String wrkTecla;
    /** Origem COBOL: CLIENTES-STATUS
    PIC: 9(02) */
    private int clientesStatus;
    /** Origem COBOL: WRK-MSGERRO
    PIC: X(30) */
    private String wrkMsgerro;
    /** Origem COBOL: WRK-CONTALINHA
    PIC: 9(03) */
    private int wrkContalinha;
    /** Origem COBOL: WRK-QTREGISTROS
    PIC: 9(05) */
    private int wrkQtregistros;
    /** Origem COBOL: TELA */
    private Object tela;
    /** Origem COBOL: LIMPA-TELA */
    private Object limpaTela;
    /** Origem COBOL: BLANK */
    private Object blank;
    /** Origem COBOL: LINE
    PIC: X(20) */
    private String line;
    /** Origem COBOL: LINE
    PIC: X(20) */
    private String line;
    /** Origem COBOL: LINE
    PIC: X(25) */
    private String line;
    /** Origem COBOL: MENU */
    private Object menu;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: TELA-REGISTRO */
    private Object telaRegistro;
    /** Origem COBOL: CHAVE */
    private Object chave;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: COLUMN
    PIC: 9(09) */
    private int column;
    /** Origem COBOL: SS-DADOS */
    private Object ssDados;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: COLUMN
    PIC: X(30) */
    private String column;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: COLUMN
    PIC: X(40) */
    private String column;
    /** Origem COBOL: MOSTRA-ERRO */
    private Object mostraErro;
    /** Origem COBOL: MSG-ERRO */
    private Object msgErro;
    /** Origem COBOL: LINE */
    private Object line;
    /** Origem COBOL: LINE
    PIC: X(30) */
    private String line;
    /** Origem COBOL: COLUMN
    PIC: X(01) */
    private String column;

    // ========== Construtor ==========

    public Relatorioemdisco() {
        // Inicialização padrão
        this.wrkQtregistros = 0;
        this.line = 1;
        this.line = 2;
        this.line = 3;
        this.line = 4;
        this.line = 5;
        this.line = 6;
        this.line = X;
        this.line = OPCAO;
        this.line = TELEFONE;
        this.line = NOME;
        this.line = EMAIL;
    }

    // ========== Métodos ==========

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 1100-MONTATELA
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                wrkQtregistros = var0;
                System.out.println(tela);
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: ACCEPT MENU
                // Tipo: accept
                throw new UnsupportedOperationException("Conversão manual necessária: accept");
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 2000-PROCESSAR
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                clientesNome = "";
        clientesEmail = "";
        wrkMsgerro = "";
                switch (wrkOpcao) {
                case 1:
                var5000Incluir();
                case 2:
                var6000Consultar();
                case 3:
                var7000Alterar();
                case 4:
                var8000Excluir();
                case 5:
                var9000Relatoriotela();
                case 6:
                var9100Relatoriodisco();
                default:
                if (wrkOpcao !== 'x') {
                System.out.println('ENTRE COM OPCAO CORRETA' END-IF);
    }

    /**
     * Origem COBOL: END-EVALUATE
     */
    public void endEvaluate() {
        // Convertido via LLM (comandos não suportados: 4)
        {
            // O parágrafo COBOL parece ser uma coleção de rotinas que seriam
            // chamadas por um comando EVALUATE (switch) anterior.
            // A estrutura Java a seguir reflete essa suposição, usando a variável
            // wrkOpcao como o seletor.
        
            // PERFORM 1100-MONTATELA.
            // TODO: Implementar o método montaTela() que prepara a interface do usuário.
            montaTela();
        
            // A lógica a seguir simula a seleção de rotinas baseada em uma opção.
            // Os nomes das rotinas (3000-FINALIZAR, 5000-INCLUIR) sugerem casos de uso distintos.
            switch (wrkOpcao) {
                case "FINALIZAR": // TODO: Confirmar o valor real da opção para finalizar.
                    // 3000-FINALIZAR.
                    //      CLOSE CLIENTES.
                    try {
                        // TODO: Implementar a lógica de fechamento do recurso "CLIENTES"
                        // (ex: um arquivo, uma conexão com o banco de dados, etc.).
                        // Exemplo: if (clientesConnection != null) clientesConnection.close();
                    } catch (Exception e) {
                        // TODO: Tratar exceções que possam ocorrer ao fechar o recurso.
                        this.wrkMsgerro = "ERRO AO FINALIZAR RECURSO CLIENTES";
                    }
                    break;
        
                case "INCLUIR": // TODO: Confirmar o valor real da opção para incluir.
                    // 5000-INCLUIR.
                    //      MOVE 'MODULO - INCLUSAO ' TO WRK-MODULO.
                    this.wrkModulo = "MODULO - INCLUSAO ";
        
                    //      DISPLAY TELA.
                    // TODO: Implementar a lógica para exibir a tela de inclusão.
                    // Exemplo: tela.display();
        
                    //      ACCEPT TELA-REGISTRO.
                    // TODO: Implementar a lógica para capturar a entrada do usuário da tela.
                    // Isso provavelmente preencherá um objeto que representa o registro do cliente.
                    // Exemplo: Cliente novoCliente = tela.getRegistro();
        
                    try {
                        // WRITE CLIENTES-REG
                        // TODO: Implementar a lógica para gravar o novo registro do cliente.
                        // Exemplo: clientesRepository.save(novoCliente);
        
                    } catch (Exception e) { // INVALID KEY
                        // TODO: Substituir 'Exception' por uma exceção mais específica,
                        // como DuplicateKeyException ou uma SQLException específica.
                        
                        // MOVE 'JA EXISTE ' TO WRK-MSGERRO
                        this.wrkMsgerro = "JA EXISTE ";
        
                        // ACCEPT MOSTRA-ERRO
                        // TODO: Implementar a lógica para exibir a mensagem de erro na tela
                        // e aguardar a confirmação do usuário.
                        // Exemplo: tela.showError(this.wrkMsgerro);
                    }
                    break;
        
                default:
                    // TODO: Implementar um comportamento padrão caso a opção seja desconhecida.
                    this.wrkMsgerro = "OPCAO INVALIDA";
                    break;
            }
        }
    }

    /**
     * Origem COBOL: END-WRITE
     */
    public void endWrite() {
        // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 6000-CONSULTAR
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                wrkModulo = 'MODULO - CONSULTA ';
                System.out.println(tela);
                System.out.println(telaRegistro);
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: ACCEPT CHAVE
                // Tipo: accept
                throw new UnsupportedOperationException("Conversão manual necessária: accept");
                // READ CLIENTES
        try {
            String clientesRecordLine = clientesReader.readLine();
            if (clientesRecordLine == null) {
                clientesStatus = "10"; // End of file
                clientesEof = true;
            } else {
                clientesStatus = "00";
                clientesRecord = clientesRecordLine;
            }
        } catch (IOException e) {
            clientesStatus = "30";
            throw new RuntimeException("Erro ao ler arquivo: " + e.getMessage());
        }
                wrkMsgerro = 'NAO ENCONTRADO ';
        not = 'NAO ENCONTRADO ';
        invalid = 'NAO ENCONTRADO ';
        key = 'NAO ENCONTRADO ';
                wrkMsgerro = '-- ENCONTRADO --';
                System.out.println(ssDados);
    }

    /**
     * Origem COBOL: END-READ
     */
    public void endRead() {
        // Convertido via LLM (comandos não suportados: 7)
        // TODO: A lógica para "ACCEPT MOSTRA-ERRO" não está clara neste ponto.
        // Geralmente, exibe uma mensagem e aguarda a entrada do usuário.
        // Assumindo que uma mensagem de erro de uma operação anterior precisa ser exibida.
        screenHandler.displayMessage(wrkMsgerro);
        
        // Início da lógica do parágrafo 7000-ALTERAR
        wrkModulo = "MODULO - ALTERAR ";
        
        // TODO: Implementar a lógica de exibição para os objetos de tela.
        // A natureza exata de 'TELA' e 'TELA-REGISTRO' precisa ser definida.
        screenHandler.display(tela);
        screenHandler.display(telaRegistro); // TODO: O objeto para TELA-REGISTRO não foi listado, assumindo que exista.
        
        // TODO: Implementar a lógica para "ACCEPT CHAVE", que captura a chave de entrada do usuário.
        String chave = screenHandler.acceptKeyInput();
        
        // TODO: Implementar a lógica de leitura de dados para "READ CLIENTES".
        // Isso normalmente seria uma chamada de banco de dados ou acesso a um arquivo.
        // O resultado deve atualizar a variável 'clientesStatus'.
        // Ex: Cliente cliente = clienteRepository.findById(chave);
        // clientesStatus = (cliente != null) ? 0 : 23; // 0 para sucesso, 23 para não encontrado
        
        if (clientesStatus == 0) {
            // Registro encontrado
            // TODO: Implementar a lógica para "ACCEPT SS-DADOS".
            // Isso exibe os dados do registro e permite que o usuário os modifique.
            Cliente dadosAtualizados = screenHandler.acceptRecordData();
        
            // TODO: Implementar a lógica de reescrita para "REWRITE CLIENTES-REG".
            // Isso atualiza o registro na fonte de dados com os novos dados.
            // O resultado deve atualizar 'clientesStatus'.
            // boolean sucesso = clienteRepository.update(dadosAtualizados);
            // clientesStatus = sucesso ? 0 : 1; // 0 para sucesso, outro valor para falha
        
            if (clientesStatus == 0) {
                wrkMsgerro = "REGISTRO ALTERADO ";
                // TODO: Implementar a lógica para "ACCEPT MOSTRA-ERRO".
                screenHandler.displayMessage(wrkMsgerro);
            } else {
                wrkMsgerro = "REGISTRO NAO ALTERADO";
                // TODO: Implementar a lógica para "ACCEPT MOSTRA-ERRO".
                screenHandler.displayMessage(wrkMsgerro);
            }
        } else {
            // Registro não encontrado
            wrkMsgerro = "REGISTO NAO ENCONTRADO ";
            // TODO: Implementar a lógica para "ACCEPT MOSTRA-ERRO".
            screenHandler.displayMessage(wrkMsgerro);
        }
    }

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 8000-EXCLUIR
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                wrkModulo = 'MODULO - EXCLUSAO ';
                System.out.println(tela);
                System.out.println(telaRegistro);
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: ACCEPT CHAVE
                // Tipo: accept
                throw new UnsupportedOperationException("Conversão manual necessária: accept");
                // READ CLIENTES
        try {
            String clientesRecordLine = clientesReader.readLine();
            if (clientesRecordLine == null) {
                clientesStatus = "10"; // End of file
                clientesEof = true;
            } else {
                clientesStatus = "00";
                clientesRecord = clientesRecordLine;
            }
        } catch (IOException e) {
            clientesStatus = "30";
            throw new RuntimeException("Erro ao ler arquivo: " + e.getMessage());
        }
                wrkMsgerro = 'NAO ENCONTRADO ';
        not = 'NAO ENCONTRADO ';
        invalid = 'NAO ENCONTRADO ';
        key = 'NAO ENCONTRADO ';
                wrkMsgerro = ' ENCONTRADO (S/N) ? ';
                System.out.println(ssDados);
    }

    /**
     * Origem COBOL: END-READ
     */
    public void endRead() {
        // Convertido via LLM (comandos não suportados: 2)
        {
            // TODO: Implementar a lógica equivalente a "ACCEPT MOSTRA-ERRO".
            // Isto provavelmente exibe uma tela ou mensagem de erro/confirmação para o usuário.
            // Exemplo: uiHandler.displayErrorScreen(this.wrkMsgerro);
        
            // IF WRK-TECLA = 'S' AND CLIENTES-STATUS = 0
            // Verifica se o usuário confirmou a exclusão ('S') e se o status do arquivo de clientes
            // indica que a última operação (leitura) foi bem-sucedida (status 0).
            if ("S".equalsIgnoreCase(this.wrkTecla) && this.clientesStatus == 0) {
                try {
                    // DELETE CLIENTES
                    // TODO: Implementar a lógica real de exclusão do registro 'clientes'.
                    // A implementação dependerá da camada de acesso a dados (ex: JPA, JDBC).
                    // Exemplo: clientesRepository.delete(currentCliente);
        
                } catch (Exception e) { // INVALID KEY
                    // TODO: Capturar uma exceção mais específica para a falha na exclusão,
                    // como uma InvalidKeyException customizada ou uma exceção de persistência.
        
                    // MOVE 'NAO EXCLUIDO ' TO WRK-MSGERRO
                    this.wrkMsgerro = "NAO EXCLUIDO ";
        
                    // ACCEPT MOSTRA-ERRO
                    // TODO: Implementar a lógica para exibir a mensagem de erro ao usuário.
                    // Exemplo: uiHandler.displayError(this.wrkMsgerro);
                }
            }
        }
    }

    /**
     * Origem COBOL: END-IF
     */
    public void endIf() {
        // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 9000-RELATORIOTELA
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                wrkModulo = 'MODULO - RELATORIO ';
                System.out.println(tela);
                clientesFone = var12345;
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: START CLIENTES KEY EQUAL CLIENTES-FONE
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                // READ CLIENTES
        try {
            String clientesRecordLine = clientesReader.readLine();
            if (clientesRecordLine == null) {
                clientesStatus = "10"; // End of file
                clientesEof = true;
            } else {
                clientesStatus = "00";
                clientesRecord = clientesRecordLine;
            }
        } catch (IOException e) {
            clientesStatus = "30";
            throw new RuntimeException("Erro ao ler arquivo: " + e.getMessage());
        }
                wrkMsgerro = 'NENHUM REGISTRO ENCONTRADO';
        not = 'NENHUM REGISTRO ENCONTRADO';
        invalid = 'NENHUM REGISTRO ENCONTRADO';
        key = 'NENHUM REGISTRO ENCONTRADO';
                System.out.println(' RELATORIO DE CLIENTES ');
                System.out.println('----------------------');
                until();
                wrkQtregistros = wrkQtregistros + var1; // ou wrkQtregistros.add(var1) para BigDecimal
                System.out.println(clientesFone ' ' clientesNome ' ' clientesEmail);
                // READ CLIENTES
        try {
            String clientesRecordLine = clientesReader.readLine();
            if (clientesRecordLine == null) {
                clientesStatus = "10"; // End of file
                clientesEof = true;
            } else {
                clientesStatus = "00";
                clientesRecord = clientesRecordLine;
            }
        } catch (IOException e) {
            clientesStatus = "30";
            throw new RuntimeException("Erro ao ler arquivo: " + e.getMessage());
        }
                wrkContalinha = wrkContalinha + var1; // ou wrkContalinha.add(var1) para BigDecimal
                if (wrkContalinha == var5) {
                wrkMsgerro = 'PRESSIONE ALGUMA TECLA ';
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: ACCEPT MOSTRA-ERRO
                // Tipo: accept
                throw new UnsupportedOperationException("Conversão manual necessária: accept");
                wrkModulo = 'MODULO - RELATORIO ';
                System.out.println(tela);
                System.out.println(' RELATORIO DE CLIENTES ');
                System.out.println('----------------------');
                wrkContalinha = var0;
                }
    }

    /**
     * Origem COBOL: END-READ
     */
    public void endRead() {
        wrkMsgerro = 'REGISTROS LIDOS ';
                wrkMsgerro(17:05) = wrkQtregistros;
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: ACCEPT MOSTRA-ERRO
                // Tipo: accept
                throw new UnsupportedOperationException("Conversão manual necessária: accept");
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: 9100-RELATORIODISCO
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                wrkModulo = 'MODULO - RELATORIO ';
                System.out.println(tela);
                clientesFone = var12345;
                // TODO: [CONVERSÃO MANUAL NECESSÁRIA] Comando COBOL não suportado
                // Original: START CLIENTES KEY EQUAL CLIENTES-FONE
                // Tipo: unknown
                throw new UnsupportedOperationException("Conversão manual necessária: unknown");
                // READ CLIENTES
        try {
            String clientesRecordLine = clientesReader.readLine();
            if (clientesRecordLine == null) {
                clientesStatus = "10"; // End of file
                clientesEof = true;
            } else {
                clientesStatus = "00";
                clientesRecord = clientesRecordLine;
            }
        } catch (IOException e) {
            clientesStatus = "30";
            throw new RuntimeException("Erro ao ler arquivo: " + e.getMessage());
        }
                wrkMsgerro = 'NENHUM REGISTRO ENCONTRADO';
        not = 'NENHUM REGISTRO ENCONTRADO';
        invalid = 'NENHUM REGISTRO ENCONTRADO';
        key = 'NENHUM REGISTRO ENCONTRADO';
                // OPEN OUTPUT RELATO
        try {
            relatoWriter = new BufferedWriter(new FileWriter("relato.txt"));
            relatoStatus = "00";
        } catch (IOException e) {
            relatoStatus = "35";
            throw new RuntimeException("Erro ao criar arquivo: " + e.getMessage());
        }
                until();
                wrkQtregistros = wrkQtregistros + var1; // ou wrkQtregistros.add(var1) para BigDecimal
                relatoReg = clientesReg;
                // WRITE RELATO-REG
        try {
            relatoRegWriter.write(relatoReg.toString());
            relatoRegWriter.newLine();
            relatoRegStatus = "00";
        } catch (IOException e) {
            relatoRegStatus = "30";
            throw new RuntimeException("Erro ao escrever arquivo: " + e.getMessage());
        }
                // READ CLIENTES
        try {
            String clientesRecordLine = clientesReader.readLine();
            if (clientesRecordLine == null) {
                clientesStatus = "10"; // End of file
                clientesEof = true;
            } else {
                clientesStatus = "00";
                clientesRecord = clientesRecordLine;
            }
        } catch (IOException e) {
            clientesStatus = "30";
            throw new RuntimeException("Erro ao ler arquivo: " + e.getMessage());
        }
                relatoReg = 'REGISTROS LIDOS ';
                relatoReg(18:05) = wrkQtregistros;
                // WRITE RELATO-REG
        try {
            relatoRegWriter.write(relatoReg.toString());
            relatoRegWriter.newLine();
            relatoRegStatus = "00";
        } catch (IOException e) {
            relatoRegStatus = "30";
            throw new RuntimeException("Erro ao escrever arquivo: " + e.getMessage());
        }
                // CLOSE RELATO
        try {
            if (relatoReader != null) { relatoReader.close(); relatoReader = null; }
            if (relatoWriter != null) { relatoWriter.close(); relatoWriter = null; }
            relatoStatus = "00";
        } catch (IOException e) {
            relatoStatus = "30";
        }
    }

    /**
     * Origem COBOL: END-READ
     */
    public void endRead() {
        // Convertido via LLM (comandos não suportados: 1)
        // Constrói a mensagem de erro concatenando um texto fixo com a quantidade de registros.
        // Em COBOL, isso era feito em duas etapas, primeiro movendo o texto e depois
        // sobrescrevendo uma porção da string com o número. Em Java, uma simples
        // concatenação é mais idiomática e eficiente.
        wrkMsgerro = "REGISTROS LIDOS " + wrkQtregistros;
        
        // TODO: O comando "ACCEPT MOSTRA-ERRO" em COBOL normalmente exibe uma
        // seção de tela (SCREEN SECTION) e aguarda a entrada do usuário (ex: pressionar Enter).
        // A implementação exata dependerá da classe/framework de UI (representada aqui por 'tela').
        // A linha abaixo é uma suposição de como a mensagem em 'wrkMsgerro' seria exibida.
        // É necessário verificar qual método do objeto 'tela' realiza essa função.
        tela.exibirMensagem(wrkMsgerro);
    }

    /**
     * Ponto de entrada do programa
     */
    public static void main(String[] args) {
        new Relatorioemdisco().endIf();
    }

    // ========== Getters e Setters ==========

    public String getWrkOpcao() {
        return this.wrkOpcao;
    }
    
    public void setWrkOpcao(String wrkOpcao) {
        this.wrkOpcao = wrkOpcao;
    }

    public String getWrkModulo() {
        return this.wrkModulo;
    }
    
    public void setWrkModulo(String wrkModulo) {
        this.wrkModulo = wrkModulo;
    }

    public String getWrkTecla() {
        return this.wrkTecla;
    }
    
    public void setWrkTecla(String wrkTecla) {
        this.wrkTecla = wrkTecla;
    }

    public int getClientesStatus() {
        return this.clientesStatus;
    }
    
    public void setClientesStatus(int clientesStatus) {
        this.clientesStatus = clientesStatus;
    }

    public String getWrkMsgerro() {
        return this.wrkMsgerro;
    }
    
    public void setWrkMsgerro(String wrkMsgerro) {
        this.wrkMsgerro = wrkMsgerro;
    }

    public int getWrkContalinha() {
        return this.wrkContalinha;
    }
    
    public void setWrkContalinha(int wrkContalinha) {
        this.wrkContalinha = wrkContalinha;
    }

    public int getWrkQtregistros() {
        return this.wrkQtregistros;
    }
    
    public void setWrkQtregistros(int wrkQtregistros) {
        this.wrkQtregistros = wrkQtregistros;
    }

    public Object getTela() {
        return this.tela;
    }
    
    public void setTela(Object tela) {
        this.tela = tela;
    }

    public Object getLimpaTela() {
        return this.limpaTela;
    }
    
    public void setLimpaTela(Object limpaTela) {
        this.limpaTela = limpaTela;
    }

    public Object getBlank() {
        return this.blank;
    }
    
    public void setBlank(Object blank) {
        this.blank = blank;
    }

    public String getLine() {
        return this.line;
    }
    
    public void setLine(String line) {
        this.line = line;
    }

    public String getLine() {
        return this.line;
    }
    
    public void setLine(String line) {
        this.line = line;
    }

    public String getLine() {
        return this.line;
    }
    
    public void setLine(String line) {
        this.line = line;
    }

    public Object getMenu() {
        return this.menu;
    }
    
    public void setMenu(Object menu) {
        this.menu = menu;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public Object getTelaRegistro() {
        return this.telaRegistro;
    }
    
    public void setTelaRegistro(Object telaRegistro) {
        this.telaRegistro = telaRegistro;
    }

    public Object getChave() {
        return this.chave;
    }
    
    public void setChave(Object chave) {
        this.chave = chave;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public int getColumn() {
        return this.column;
    }
    
    public void setColumn(int column) {
        this.column = column;
    }

    public Object getSsDados() {
        return this.ssDados;
    }
    
    public void setSsDados(Object ssDados) {
        this.ssDados = ssDados;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public String getColumn() {
        return this.column;
    }
    
    public void setColumn(String column) {
        this.column = column;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public String getColumn() {
        return this.column;
    }
    
    public void setColumn(String column) {
        this.column = column;
    }

    public Object getMostraErro() {
        return this.mostraErro;
    }
    
    public void setMostraErro(Object mostraErro) {
        this.mostraErro = mostraErro;
    }

    public Object getMsgErro() {
        return this.msgErro;
    }
    
    public void setMsgErro(Object msgErro) {
        this.msgErro = msgErro;
    }

    public Object getLine() {
        return this.line;
    }
    
    public void setLine(Object line) {
        this.line = line;
    }

    public String getLine() {
        return this.line;
    }
    
    public void setLine(String line) {
        this.line = line;
    }

    public String getColumn() {
        return this.column;
    }
    
    public void setColumn(String column) {
        this.column = column;
    }

}