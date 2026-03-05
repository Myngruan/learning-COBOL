# Learning Cobol

Projeto Java 21 convertido automaticamente de código COBOL legado.

## Descrição

Convertido do programa COBOL: YOUR-PROGRAM-NAME

## Funcionalidades

- Cálculos com precisão decimal (monetários)
- Processamento de tabelas/arrays de dados

## Origem COBOL

| Item | Valor |
|------|-------|
| **Arquivos COBOL convertidos** | PROGCOBHELLOCOBOL.cob, PROGCOB01.cob, CLIENTES.cbl, BOOK.cob, PROGCOB10.cbl, PROGCOBTEMPODECASAESTRUTURADO.cbl, PROGCOB03.cob, PROGCOB05.cob, EXCLUINDOREGISTROS.cbl, PROGCOB08.cbl, PROGCOB11.cbl, PROGCOB12.cob, PROGCOB16.cob, MENU02.cbl, VALIDANDOESCOLHAMENU.cbl, PROGCOBAUMENTOSALARIAL.cob, PROGCOB13.cob, PGM.cbl, PROGCOB04.cob, SUBMENU.cbl, PROGCOB15.cob, MENU01.cbl, PROGCOB09.cob, PROGCOB14.cob, PROGCOBSTRING.cob, PROGCOB17.cob, CRIANDOCAMPOSFORMULARIOHTML.cob, PROGCOB06.cbl, PROGCOB02.cob, INCLUINDOREGISTRO.cbl, PROGCOB07.cbl, PROGCOBINVESTIMENTOFINANCEIRO.cob, INCLUSAODADOS.cbl, PROGCOBDESAFIODANTE.cbl, PROGCOBCPF.cob, ENCERRANDOMENU.cbl, ABERTURAARQUIVOS.cbl, RELATORIOEMDISCO.cbl, GERANDORELATORIO.cbl, GERANDORELATORIOS.cbl, RELATORIOEMTELA01.cob, RELATORIOEMTELA02.cob |
| **Data da conversão** | 2026-03-05 13:36:14 |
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
mvn exec:java -Dexec.mainClass="com.converted.cobol.YourProgramName"

# Ou via Java diretamente
java -cp target/classes com.converted.cobol.YourProgramName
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
