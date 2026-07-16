/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemadepedidos.Util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author julig
 */
public class LerArquivo {

    public BufferedReader ler(String Arquivo) {

        BufferedReader br = null;

        try {

            File f = new File(Arquivo);

            if (f.exists()) {

                FileReader fr = new FileReader(f);

                br = new BufferedReader(fr);
            }

        } catch (IOException ex) {

            ex.printStackTrace();

        }
        return br;
    }
}
