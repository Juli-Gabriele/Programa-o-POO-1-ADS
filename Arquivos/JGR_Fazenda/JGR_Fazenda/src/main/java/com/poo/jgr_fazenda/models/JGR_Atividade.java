/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_fazenda.models;

/**
 *
 * @author julig
 */
public class JGR_Atividade {
    
    private String nome;
    private String custo;
    private String cicloMeses;

    public JGR_Atividade(String nome, String Custo, String CicloMeses) {
        this.nome = nome;
        this.custo = Custo;
        this.cicloMeses = CicloMeses;
    }
    
     public JGR_Atividade() {
       
    }
     
     
      public String toString(){
        
       
        return  nome + ";" + custo  + ";" + cicloMeses;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCusto() {
        return custo;
    }

    public void setCusto(String custo) {
        this.custo = custo;
    }

    public String getCicloMeses() {
        return cicloMeses;
    }

    public void setCicloMeses(String cicloMeses) {
        this.cicloMeses = cicloMeses;
    }


  
     
     
     
     
}
