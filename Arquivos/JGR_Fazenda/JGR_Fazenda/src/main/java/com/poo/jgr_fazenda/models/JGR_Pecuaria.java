/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_fazenda.models;

import com.poo.jgr_fazenda.models.JGR_Atividade;

/**
 *
 * @author julig
 */
public class JGR_Pecuaria extends JGR_Atividade{
    
    private String quantAnimais;

    public JGR_Pecuaria(String nome, String Custo, String CicloMeses, String quantAnimais) {
        super(nome, Custo, CicloMeses);
        this.quantAnimais = quantAnimais;
    }

    public JGR_Pecuaria() {
    }
     public String toString(){
        
          return "PECUARIA;" + super.toString() + ";" + quantAnimais;
        
    }

    public String getQuantAnimais() {
        return quantAnimais;
    }

    public void setQuantAnimais(String quantAnimais) {
        this.quantAnimais = quantAnimais;
    }
    
    
}
