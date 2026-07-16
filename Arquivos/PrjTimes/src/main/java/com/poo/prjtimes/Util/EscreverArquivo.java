/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.Util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author julig
 */
public class EscreverArquivo {
  


    public void escrever(String arquivo, String texto, boolean manter) {
        try {
            FileWriter fw = new FileWriter(new File(arquivo), manter);
            PrintWriter pw = new PrintWriter(fw);
            pw.println(texto);
            fw.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }  
}
