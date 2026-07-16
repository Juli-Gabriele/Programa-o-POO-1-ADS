/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.models;

/**
 *
 * @author julig
 */
public class Atacante  extends Jogador{
    private int nro_gols ;
    
    public Atacante ( String nome, String data_nasci, int nro_gols){
        
        super(nome, data_nasci);
        this.nro_gols = nro_gols;
    }
    public Atacante(){
        
    }

    public int getNro_gols() {
        return nro_gols;
    }

    public void setNro_gols(int nro_gols) {
        this.nro_gols = nro_gols;
    }

   
    
    
    
}
