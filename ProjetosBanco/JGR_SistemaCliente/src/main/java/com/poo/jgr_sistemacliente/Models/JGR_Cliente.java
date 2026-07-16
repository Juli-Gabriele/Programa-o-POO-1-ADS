/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.Models;

import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Cliente {
    
    
    private int id_cliente;
    private String nome;
    private String cpf;
    private String email;
    private List<JGR_Telefone> telefone;
    private List<JGR_Endereco> endereco;

    
    public JGR_Cliente(int id_cliente, String nome, String cpf, String email) {
        this.id_cliente = id_cliente;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }
    
    
    public JGR_Cliente() {
      
    }

    
    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<JGR_Telefone> getTelefone() {
        return telefone;
    }

    public void setTelefone(List<JGR_Telefone> telefone) {
        this.telefone = telefone;
    }

    public List<JGR_Endereco> getEndereco() {
        return endereco;
    }

    public void setEndereco(List<JGR_Endereco> endereco) {
        this.endereco = endereco;
    }

    
    
    
}
