/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.Util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LerArquivo {


        public BufferedReader Ler(String ARQUIVO) {
            BufferedReader br = null;
            try {
                File f = new File(ARQUIVO);
                if (f.exists()) {
                    br = new BufferedReader(new FileReader(f));
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            return br;
        }
    }
