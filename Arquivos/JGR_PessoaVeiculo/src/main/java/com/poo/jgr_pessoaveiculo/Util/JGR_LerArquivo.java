/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_pessoaveiculo.Util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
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