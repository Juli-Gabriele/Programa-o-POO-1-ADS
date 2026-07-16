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
public class JGR_Agricultura extends JGR_Atividade {
    
    private String hectares;

    public JGR_Agricultura(String nome, String Custo, String CicloMeses, String hectares) {
        super(nome, Custo, CicloMeses);
        this.hectares = hectares;
    }

    public JGR_Agricultura() {
    }

    
  
      public String toString(){
        
          return "AGRICULTURA;" + super.toString() + ";" + hectares;
        
    }
    
 
    
    public String getHectares() {
        return hectares;
    }

    public void setHectares(String hectares) {
        this.hectares = hectares;
    }
    
    
    
    
    
}
