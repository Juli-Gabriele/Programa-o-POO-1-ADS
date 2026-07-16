/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.Models;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Categoria {
    private  int id_categoria;
    private String nome;
    private String descricao;
    private List<JGR_Produtos> produtos;
    
    public JGR_Categoria(){
        
        
    }

    public JGR_Categoria(int id_categoria, String nome, String descricao) {
        this.id_categoria = id_categoria;
        this.nome = nome;
        this.descricao = descricao;
    }

    public int getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(int id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<JGR_Produtos> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<JGR_Produtos> produtos) {
        this.produtos = produtos;
    }
    
}
    
    
    
    

