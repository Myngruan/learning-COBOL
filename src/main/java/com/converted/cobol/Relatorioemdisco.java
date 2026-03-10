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
 * @since 2026-03-10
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
        // O código COBOL fornecido contém múltiplos parágrafos que normalmente seriam
        // executados seletivamente por uma instrução EVALUATE (switch em Java).
        // Esta conversão assume que a variável 'wrkOpcao' determina qual bloco é executado.
        // A lógica de 'PERFORM 1100-MONTATELA' foi mapeada para o caso padrão (default).
        
        switch (wrkOpcao) {
            case "1": // Lógica do parágrafo 5000-INCLUIR
                wrkModulo = "MODULO - INCLUSAO ";
                // TODO: Implementar a lógica de UI para exibir a tela. O objeto 'tela' é um placeholder.
                tela.display();
                // TODO: Implementar a lógica de UI para capturar a entrada do usuário.
                tela.acceptRegistro();
        
                try {
                    // TODO: Implementar a lógica de persistência para escrever o registro do cliente.
                    // O objeto 'clientesReg' deve ser populado com os dados da tela.
                    clientes.write(clientesReg);
                } catch (Exception e) { // TODO: Substituir por uma exceção específica de chave duplicada (InvalidKeyException).
                    wrkMsgerro = "JA EXISTE ";
                    // TODO: Implementar a lógica de UI para exibir a mensagem de erro.
                    tela.mostraErro(wrkMsgerro);
                }
                break;
        
            case "9": // Lógica do parágrafo 3000-FINALIZAR
                try {
                    // TODO: Implementar o fechamento do recurso 'clientes' (arquivo, conexão de banco, etc.).
                    // Recomenda-se o uso de try-with-resources para o gerenciamento automático.
                    if (clientes != null) {
                        clientes.close();
                    }
                } catch (Exception e) {
                    // TODO: Adicionar tratamento de erro adequado para a falha no fechamento do recurso.
                    System.err.println("Erro ao fechar o recurso 'clientes': " + e.getMessage());
                }
                break;
        
            default: // Lógica do PERFORM 1100-MONTATELA
                // TODO: Implementar a lógica para montar e exibir a tela principal do menu.
                montaTela();
                break;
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
        {
            // TODO: Implementar a lógica para a tela "MOSTRA-ERRO".
            // Em COBOL, "ACCEPT" em um item de tela geralmente exibe a tela e aguarda uma entrada do usuário.
            // Isso pode ser um método que exibe this.wrkMsgerro em uma caixa de diálogo e aguarda um "OK".
            displayMessageScreen();
        
            // Início da lógica do parágrafo 7000-ALTERAR
            this.wrkModulo = "MODULO - ALTERAR ";
        
            // TODO: Implementar a lógica para exibir as telas "TELA" e "TELA-REGISTRO".
            // Isso pode envolver a renderização de componentes de UI (por exemplo, em Swing, JavaFX ou uma página web).
            displayScreen(this.tela);
            displayRecordScreen(); // Assumindo que TELA-REGISTRO é um componente/tela específico.
        
            // TODO: Implementar a lógica para "ACCEPT CHAVE".
            // Isso deve capturar a chave de entrada do usuário (por exemplo, o ID do cliente) para a pesquisa.
            String chave = acceptKeyInput();
        
            // TODO: Implementar a lógica de leitura de dados para "READ CLIENTES".
            // Isso deve buscar um registro de cliente usando a 'chave' de uma fonte de dados (arquivo, banco de dados).
            // O resultado da operação (sucesso/falha) deve atualizar this.clientesStatus.
            // 0 geralmente significa sucesso.
            Cliente cliente = clienteRepository.findById(chave);
            this.clientesStatus = (cliente != null) ? 0 : 1; // Exemplo de atualização de status
        
            if (this.clientesStatus == 0) {
                // Registro encontrado, agora aceita os dados para alteração.
                // TODO: Implementar a lógica para "ACCEPT SS-DADOS".
                // Isso deve exibir os dados do 'cliente' encontrado e permitir que o usuário os edite.
                // O método deve retornar os dados atualizados.
                Cliente dadosAtualizados = acceptDataInput(cliente);
        
                // TODO: Implementar a lógica para "REWRITE CLIENTES-REG".
                // Isso deve salvar/atualizar o registro do cliente na fonte de dados.
                // O resultado da operação deve atualizar this.clientesStatus.
                boolean sucessoNaGravacao = clienteRepository.update(dadosAtualizados);
                this.clientesStatus = sucessoNaGravacao ? 0 : 1; // Exemplo de atualização de status
        
                if (this.clientesStatus == 0) {
                    this.wrkMsgerro = "REGISTRO ALTERADO ";
                    displayMessageScreen();
                } else {
                    this.wrkMsgerro = "REGISTRO NAO ALTERADO";
                    displayMessageScreen();
                }
            } else {
                // Registro não encontrado.
                this.wrkMsgerro = "REGISTO NAO ENCONTRADO "; // Mantendo o erro de digitação do original
                displayMessageScreen();
            }
        }
        
        // TODO: Os seguintes métodos são placeholders e precisam ser implementados
        // de acordo com a estrutura da sua aplicação (UI, acesso a dados, etc.).
        /*
        private void displayMessageScreen() { ... }
        private void displayScreen(Object screenObject) { ... }
        private void displayRecordScreen() { ... }
        private String acceptKeyInput() { ... }
        private Cliente acceptDataInput(Cliente cliente) { ... }
        
        // Exemplo de uma classe de repositório e entidade
        class ClienteRepository {
            public Cliente findById(String id) { ... }
            public boolean update(Cliente cliente) { ... }
        }
        class Cliente { ... }
        */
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
        // TODO: A chamada "ACCEPT MOSTRA-ERRO" em COBOL normalmente exibe uma tela
        // e aguarda a entrada do usuário. A implementação exata dependerá do framework de UI.
        // Assumindo que existe um método para exibir uma tela/mensagem de erro.
        tela.display("MOSTRA-ERRO");
        
        if ("S".equalsIgnoreCase(this.wrkTecla) && this.clientesStatus == 0) {
            try {
                // TODO: A instrução "DELETE CLIENTES" depende da implementação do acesso
                // a dados (ex: JDBC, JPA, etc.). Isto é uma representação da intenção.
                // O método deleteClientes() deve ser implementado para excluir o registro atual.
                this.deleteClientes();
            } catch (InvalidKeyException e) { // TODO: Substituir "InvalidKeyException" pela exceção real lançada quando a chave é inválida (ex: RecordNotFoundException).
                this.wrkMsgerro = "NAO EXCLUIDO ";
                
                // TODO: Reexibir a tela de erro após a falha na exclusão.
                tela.display("MOSTRA-ERRO");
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
        {
            // MOVE 'REGISTROS LIDOS ' TO WRK-MSGERRO.
            // MOVE WRK-QTREGISTROS TO WRK-MSGERRO(17:05).
            // Em Java, é mais comum construir a string em uma única operação.
            // TODO: Confirmar a formatação exata de wrkQtregistros (ex: preenchimento com zeros ou espaços),
            // pois a notação COBOL (17:05) indica um campo de 5 posições.
            wrkMsgerro = "REGISTROS LIDOS " + wrkQtregistros;
        
            // ACCEPT MOSTRA-ERRO.
            // TODO: Implementar a lógica de UI para "ACCEPT MOSTRA-ERRO".
            // Isso geralmente significa exibir a mensagem contida em wrkMsgerro e aguardar a entrada do usuário.
            // A implementação real dependerá do objeto 'tela'.
            tela.mostraErro(); // Assumindo que o método 'mostraErro' usa o estado da classe (a variável wrkMsgerro).
        }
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