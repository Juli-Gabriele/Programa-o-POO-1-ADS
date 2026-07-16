/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.drogaria.models;
/**
 *
 * @author GHOST
 */
import com.mycompany.drogaria.ControleDados.EscreverArquivo;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.UUID;

public class Farmacia {
    
    EscreverArquivo ea = new EscreverArquivo();
    
    private String nome;
    private String cnpj;
    private List<Produto> produtos = new ArrayList<>();
    
    public void setListProdutos(List<Produto> produtos){
        this.produtos = produtos;
    }
    
    public List<Produto> getListProdutos(){
        return produtos;
    }

    public Farmacia(String nome, String cnpj) {
        this.nome = nome;
        this.cnpj = cnpj;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void adicionarProduto(Produto p) {
        produtos.add(p);
    }

    public void listarProdutos() {
        for (Produto p : produtos) {
            System.out.println(p.toString());
        }
    }
    
    public String toString() {
        return "Nome: " + nome + ", CNPJ: "+cnpj+"; ";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
 
    
}