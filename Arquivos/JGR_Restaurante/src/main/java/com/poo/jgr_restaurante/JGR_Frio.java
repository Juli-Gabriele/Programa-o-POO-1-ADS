/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_restaurante;

/**
 *
 * @author julig
 */
public class JGR_Frio extends JGR_Prato{
    
    private String conservacao;

    public JGR_Frio(String nome, String chef, String conservacao) {
        super(nome, chef);
        this.conservacao = conservacao;
    }

    public JGR_Frio() {
    }
    
    
     public String toString(){
        
          return "FRI," + super.toString() + "," + conservacao;
        
    }

    public String getConservacao() {
        return conservacao;
    }

    public void setConservacao(String conservacao) {
        this.conservacao = conservacao;
    }
    
    
    
}
