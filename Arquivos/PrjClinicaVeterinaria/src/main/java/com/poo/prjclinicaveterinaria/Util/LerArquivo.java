package com.poo.prjclinicaveterinaria.Util;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LerArquivo {


        public BufferedReader Ler(String arquivo) {
            BufferedReader br = null;
            try {
                File f = new File(arquivo);
                if (f.exists()) {
                    br = new BufferedReader(new FileReader(f));
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            return br;
        }
    }

