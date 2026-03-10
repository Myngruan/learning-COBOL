# Learning Cobol

Projeto Java 21 convertido automaticamente de código COBOL legado.

## Descrição

Convertido do programa COBOL: PROGCOB01

## Funcionalidades

- Processamento de tabelas/arrays de dados

## Origem COBOL

| Item | Valor |
|------|-------|
| **Arquivos COBOL convertidos** | PROGCOB01.cob, PROGCOBHELLOCOBOL.cob, BOOK.cob, CLIENTES.cbl, PROGCOB12.cob, PROGCOB10.cbl, PROGCOBAUMENTOSALARIAL.cob, PROGCOB11.cbl, PROGCOB08.cbl, PROGCOB03.cob, MENU02.cbl, PROGCOB04.cob, PROGCOB05.cob, PROGCOB15.cob, PROGCOB06.cbl, INCLUINDOREGISTRO.cbl, VALIDANDOESCOLHAMENU.cbl, ABERTURAARQUIVOS.cbl, PROGCOBTEMPODECASAESTRUTURADO.cbl, PROGCOB13.cob, PROGCOB14.cob, PROGCOB07.cbl, PROGCOBSTRING.cob, PROGCOB17.cob, PROGCOB16.cob, PGM.cbl, MENU01.cbl, PROGCOB02.cob, PROGCOB09.cob, CRIANDOCAMPOSFORMULARIOHTML.cob, PROGCOBINVESTIMENTOFINANCEIRO.cob, SUBMENU.cbl, PROGCOBCPF.cob, PROGCOBDESAFIODANTE.cbl, INCLUSAODADOS.cbl, EXCLUINDOREGISTROS.cbl, GERANDORELATORIOS.cbl, GERANDORELATORIO.cbl, ENCERRANDOMENU.cbl, RELATORIOEMTELA01.cob, RELATORIOEMDISCO.cbl, RELATORIOEMTELA02.cob |
| **Data da conversão** | 2026-03-10 12:22:56 |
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
mvn exec:java -Dexec.mainClass="com.converted.cobol.Progcob01"

# Ou via Java diretamente
java -cp target/classes com.converted.cobol.Progcob01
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
