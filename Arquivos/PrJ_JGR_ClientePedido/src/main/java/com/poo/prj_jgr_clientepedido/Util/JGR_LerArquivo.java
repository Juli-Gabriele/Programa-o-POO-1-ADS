package com.poo.prj_jgr_clientepedido.Util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JGR_LerArquivo {

    // era: retornava BufferedReader aberto — agora retorna as linhas já lidas
    public List<String> lerTudo(String caminhoArquivo) {
        List<String> linhas = new ArrayList<>();
        File f = new File(caminhoArquivo);
        if (!f.exists()) return linhas;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linhas.add(linha);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return linhas;
    }
}