/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_biblioteca.Models;

/**
 *
 * @author julig
 */
public class JGR_Livro {
    
   private String  nome;
   private String autor;

    public JGR_Livro(String nome, String autor) {
        this.nome = nome;
        this.autor = autor;
    }
    
     public JGR_Livro() {
        
    }
    
     
     public String toString(){
           
         
      return  nome + "," +  autor;
    }
         
     
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
   
   
   
    
}
