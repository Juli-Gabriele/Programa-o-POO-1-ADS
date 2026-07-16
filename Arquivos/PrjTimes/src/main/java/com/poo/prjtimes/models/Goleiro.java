/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.models;

/**
 *
 * @author julig
 */
public class Goleiro  extends Jogador{
    private  int nro_def;
    
    public Goleiro(String nome, String data_nasci,int nro_def){
        super(nome,data_nasci);
        this.nro_def = nro_def;       
        
    }
    
     public Goleiro(){
          
        
    }

    public int getNro_def() {
        return nro_def;
    }

    public void setNro_def(int nro_def) {
        this.nro_def = nro_def;
    }
     
     
}
