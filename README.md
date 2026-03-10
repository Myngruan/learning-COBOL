# Learning Cobol

Projeto Java 21 convertido automaticamente de código COBOL legado.

## Descrição

Serviço de aplicação principal para o programa COBOL SUBMENU.

## Funcionalidades

- Processamento de tabelas/arrays de dados
- Processamento em lote de registros

## Origem COBOL

| Item | Valor |
|------|-------|
| **Arquivos COBOL convertidos** | SUBMENU.cbl, PROGCOB10.cbl, PROGCOB15.cob, RELATORIOEMTELA02.cob, PROGCOB01.cob, INCLUINDOREGISTRO.cbl, VALIDANDOESCOLHAMENU.cbl, PROGCOB11.cbl, PROGCOBAUMENTOSALARIAL.cob, PROGCOB12.cob, PROGCOB08.cbl, BOOK.cob, PROGCOBTEMPODECASAESTRUTURADO.cbl, PROGCOB06.cbl, PROGCOB16.cob, MENU02.cbl, PROGCOB17.cob, PROGCOB04.cob, PROGCOBHELLOCOBOL.cob, PGM.cbl, ENCERRANDOMENU.cbl, ABERTURAARQUIVOS.cbl, CLIENTES.cbl, PROGCOB03.cob, PROGCOB09.cob, PROGCOBSTRING.cob, PROGCOBCPF.cob, PROGCOBINVESTIMENTOFINANCEIRO.cob, MENU01.cbl, EXCLUINDOREGISTROS.cbl, PROGCOB07.cbl, PROGCOBDESAFIODANTE.cbl, PROGCOB02.cob, PROGCOB05.cob, PROGCOB14.cob, INCLUSAODADOS.cbl, CRIANDOCAMPOSFORMULARIOHTML.cob, PROGCOB13.cob, GERANDORELATORIOS.cbl, RELATORIOEMTELA01.cob, GERANDORELATORIO.cbl, RELATORIOEMDISCO.cbl |
| **Data da conversão** | 2026-03-10 11:24:14 |
| **Ferramenta** | Agente de Conversão COBOL → Java 21 |
| **Método de conversão** | LLM (Gemini/GPT - código completo) |

## Como Executar

### Pré-requisitos

- Java 21 ou superior
- Maven 3.8 ou superior

### Compilação

```bash
mvn clean compile
```

### Execução

```bash
# Via Maven
mvn exec:java -Dexec.mainClass="com.converted.cobol.Submenu"

# Ou via Java diretamente
java -cp target/classes com.converted.cobol.Submenu
```



## Estrutura do Projeto

```
learning-cobol/
├── pom.xml                    # Configuração Maven
├── README.md                  # Este arquivo
├── conversion-report.json     # Relatório de conversão
└── src/
    └── main/
        └── java/
            └── com/converted/cobol/
                └── *.java     # Classes Java geradas
```



## Notas de Conversão

- Conversão automática via Agente de Conversão COBOL → Java 21
- Código gerado via LLM (Gemini/GPT) para máxima qualidade
- Estrutura do programa COBOL preservada fielmente
- Features Java 21 aplicadas (records, pattern matching, etc.)
- BigDecimal usado para valores monetários (precisão garantida)
- Nomenclatura convertida de COBOL-STYLE para camelCase

## TODOs e Revisão Manual

Nenhum TODO encontrado. O código foi convertido completamente pela LLM.

---

*Gerado automaticamente pelo Agente de Conversão COBOL → Java 21*
