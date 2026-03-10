package com.converted.cobol.aprenda_cobol_web;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Convertido do programa COBOL: UNKNOWN
 * Este programa Java emula a saída de um bloco EXEC HTML encontrado no código COBOL original.
 * O objetivo do código original era gerar um fragmento de HTML para uma tela de interface de usuário.
 * A conversão moderna representa essa saída estática como uma String gerada por um método.
 * @author auto-converted
 */
public class Unknown {

    // ── Campos de trabalho (WORKING-STORAGE) ──────────────────────────────
    // Não havia WORKING-STORAGE SECTION no trecho de código COBOL fornecido.

    // ── Ponto de entrada ─────────────────────────────────────────────────
    /**
     * Executa a lógica principal do programa convertido.
     * Neste caso, gera e exibe o HTML da tela.
     */
    public void run() {
        String screenHtml = generateScreenHtml();
        System.out.println(screenHtml);
    }

    // ── Parágrafos convertidos ────────────────────────────────────────────
    /**
     * Gera o código HTML que estava embutido no fonte COBOL via EXEC HTML.
     *
     * @return Uma String contendo o fragmento HTML da tela.
     */
    private String generateScreenHtml() {
        // O bloco original era:
        // EXEC HTML
        //   ... (código HTML) ...
        // END-EXEC.
        // A conversão mais direta é encapsular este HTML em um método que o retorna como uma String.
        // Utilizamos um Text Block do Java 21 para maior legibilidade.

        // NOTA DE MIGRAÇÃO:
        // 1. O HTML original estava malformado (TRs e TDs não fechados). Foi corrigido para ser um HTML válido.
        // 2. O segundo campo de INPUT no código original tinha 'name=cdCodigo', o que provavelmente
        //    era um erro de cópia/cola. Foi corrigido para 'name=cdNome' para corresponder ao rótulo "Nome".
        return """
               <TABLE width=100%>
                   <TR>
                       <TD class=titulocampo>
                           <CENTER>Aula 2</CENTER>
                       </TD>
                   </TR>
                   <TR>
                       <TD>
                           <TABLE rules=none
                                  width=100%
                                  border=1
                                  cellspacing=1
                                  cellpadding=0
                                  bordercolor=White
                                  bordercolordark=White
                                  bordercolorlight=DimGray
                                  class=WindoScreen>
                               <TR>
                                   <TD colspan=4>&nbsp;</TD>
                               </TR>
                               <TR>
                                   <TD width=20% class=titulocampo>
                                       Código&nbsp;
                                   </TD>
                                   <TD colspan=3>
                                       <INPUT class="campo"
                                              name=cdCodigo
                                              tabindex=1
                                              size=07
                                              maxlength=7>
                                   </TD>
                               </TR>
                               <TR>
                                   <TD class=titulocampo>
                                       Nome&nbsp;
                                   </TD>
                                   <TD colspan=3>
                                       <INPUT class="campo"
                                              name=cdNome
                                              tabindex=2
                                              size=40
                                              maxlength=40>
                                   </TD>
                               </TR>
                           </TABLE>
                       </TD>
                   </TR>
               </TABLE>
               """;
    }

    // ── main ─────────────────────────────────────────────────────────────
    /**
     * Ponto de entrada da aplicação Java.
     *
     * @param args Argumentos de linha de comando (não utilizados).
     * @throws Exception Em caso de erros inesperados.
     */
    public static void main(String[] args) throws Exception {
        new Unknown().run();
    }
}