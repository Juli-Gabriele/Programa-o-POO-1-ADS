/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemadepedidos.Util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author julig
 */
public class EscreverArquivo {
    
    public void escrever(String Arquivo, String texto, boolean manter){
    
        try{
            
            File f = new File (Arquivo);
            
            FileWriter fw = new FileWriter(f,manter);
            PrintWriter pw = new PrintWriter(fw);
            pw.print(texto);
            pw.close();
            
            
        }
        catch(IOException ex){
            
            ex.printStackTrace();
            
            
        }
        
        
    
            
            
    }
    
}
