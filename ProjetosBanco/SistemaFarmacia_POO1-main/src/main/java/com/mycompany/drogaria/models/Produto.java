/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.drogaria.models;

/**
 *
 * @author GHOST
 */
public abstract class Produto {
    private String nome;
    private double preco;
    private int codigo;
    private String dataValidade;

    public Produto(String nome, double preco, int codigo, String dataValidade) {
        this.nome = nome;
        this.preco = preco;
        this.codigo = codigo;
        this.dataValidade = dataValidade;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getCodigo() { return codigo; }

    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String toString() {
        return "Nome: " + nome + ", Preço: " + preco + ", Código: " + codigo +", DataValidade: "+dataValidade;
    }
}