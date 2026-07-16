/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.Models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Academia {
    
    private String nome;
    private String codigo;
    private List<JGR_Modalidade> moda = new ArrayList<>();

    public JGR_Academia(String nome, String codigo) {
        this.nome = nome;
        this.codigo = codigo;
    }
    public JGR_Academia(){
        
        
    }
    
    public String toString(){
          StringBuilder sb = new StringBuilder();
        sb.append(nome).append(",").append(codigo);
        for (JGR_Modalidade m : moda) {
            sb.append(";").append(m.toString());
           
        }
        return sb.toString();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public List<JGR_Modalidade> getModa() {
        return moda;
    }

    public void setModa(List<JGR_Modalidade> moda) {
        this.moda = moda;
    }
    
    
    
    

   
    
    
    
    
    
}
