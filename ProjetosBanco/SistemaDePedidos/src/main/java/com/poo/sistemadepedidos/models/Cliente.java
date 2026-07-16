/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemadepedidos.models;

import java.util.ArrayList;

/**
 *
 * @author julig
 */
public class Cliente extends Pessoa {
    
    private String email;
    private ArrayList<Pedido> ListPedidos = new ArrayList<Pedido>();
    
 public Cliente (String cpf, String nome,String email){
    
     super(cpf,nome);    
     this.email = email;
     
 }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Pedido> getListPedidos() {
        return ListPedidos;
    }

    public void setListPedidos(ArrayList<Pedido> ListPedidos) {
        this.ListPedidos = ListPedidos;
    }
 
 
    
}
