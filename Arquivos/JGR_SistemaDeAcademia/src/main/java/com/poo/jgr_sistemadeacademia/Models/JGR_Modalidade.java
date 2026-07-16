/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.Models;

/**
 *
 * @author julig
 */
public class JGR_Modalidade {
    
    private String nome ;
    private String instrutor;

    public JGR_Modalidade(String nome, String instrutor) {
        this.nome = nome;
        this.instrutor = instrutor;
    }
    
    
    public JGR_Modalidade(){
        
    }
    
    
    
    public String toString(){
        
       
        return  nome + "," + instrutor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getInstrutor() {
        return instrutor;
    }

    public void setInstrutor(String instrutor) {
        this.instrutor = instrutor;
    }
    
    
    
}



