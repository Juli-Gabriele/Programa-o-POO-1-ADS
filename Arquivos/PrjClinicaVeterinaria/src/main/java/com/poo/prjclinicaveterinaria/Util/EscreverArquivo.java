package com.poo.prjclinicaveterinaria.Util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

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