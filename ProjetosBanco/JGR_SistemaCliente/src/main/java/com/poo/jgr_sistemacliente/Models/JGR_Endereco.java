/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.Models;

/**
 *
 * @author julig
 */
public class JGR_Endereco {
    private int id_endereco;
    private String logradouro;
    private String cidade;
    private String estado;
    private String tipo;
    private JGR_Cliente cliente;

    public JGR_Endereco(int id_endereco, String logradouro, String cidade, String estado, String tipo) {
        this.id_endereco = id_endereco;
        this.logradouro = logradouro;
        this.cidade = cidade;
        this.estado = estado;
        this.tipo = tipo;
    }
     public JGR_Endereco() {
      
    }


    public int getId_endereco() {
        return id_endereco;
    }

    public void setId_endereco(int id_endereco) {
        this.id_endereco = id_endereco;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public JGR_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(JGR_Cliente cliente) {
        this.cliente = cliente;
    }
    
    
}
