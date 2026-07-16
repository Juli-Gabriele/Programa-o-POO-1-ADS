package com.poo.prj_jgr_clientepedido.Util;

import java.io.*;
import java.util.List;

public class JGR_EscreverArquivo {          

    // era: escrevia só uma String — agora escreve uma List<String> inteira
    public void escreverTudo(String arquivo, List<String> linhas, boolean manter) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(new File(arquivo), manter))) {
            for (String linha : linhas) {
                pw.println(linha);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}