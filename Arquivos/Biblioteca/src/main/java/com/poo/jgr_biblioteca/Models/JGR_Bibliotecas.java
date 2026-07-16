/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_biblioteca.Models;

import com.poo.jgr_biblioteca.Models.JGR_Livro;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Bibliotecas {
    
    private String id;     
    private String nome;
    private List<JGR_Livro> livros = new ArrayList<>();      

    public JGR_Bibliotecas(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    
    
    public JGR_Bibliotecas() {
       
    }
    
     public String toString(){
          StringBuilder sb = new StringBuilder();
        sb.append(nome).append(",").append(id);
        for (JGR_Livro l : livros) {
            sb.append(";").append(l.toString());
        }
        return sb.toString();
    }

    
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<JGR_Livro> getLivro() {
        return livros;
    }

    public void setLivro(List<JGR_Livro> livro) {
        this.livros = livro;
    }

  
   
}
