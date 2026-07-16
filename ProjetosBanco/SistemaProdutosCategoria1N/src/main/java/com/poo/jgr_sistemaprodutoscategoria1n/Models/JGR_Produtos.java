/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.Models;

/**
 *
 * @author julig
 */
public class JGR_Produtos {
    private  int id_produto;
    private String nome;
    private  double preco;
    private  int estoque;
    private JGR_Categoria categoria;

    public JGR_Produtos(){
        
    }
    
    
    public JGR_Produtos(int id_produto, String nome, double preco, int estoque) {
        this.id_produto = id_produto;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public int getId_produto() {
        return id_produto;
    }

    public void setId_produto(int id_produto) {
        this.id_produto = id_produto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public JGR_Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(JGR_Categoria categoria) {
        this.categoria = categoria;
    }
    
    
    
}
