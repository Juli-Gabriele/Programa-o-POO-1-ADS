/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemadepedidos.models;

/**
 *
 * @author julig
 */
public class Pedido {
    
    private int id;
    private String descricao;
    private double valor;
    private  Cliente c;
    
    
    public Pedido(int id, String descricao,double valor){
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.c = c;
        
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Cliente getCliente() {
        return c;
    }

    public void setCliente(Cliente cliente) {
        this.c = c;
    }
    
    
    
}
