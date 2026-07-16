/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.Util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 *
 * @author julig
 */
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
