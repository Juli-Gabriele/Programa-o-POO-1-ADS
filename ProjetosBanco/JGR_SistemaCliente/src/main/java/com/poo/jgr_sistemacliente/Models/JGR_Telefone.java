/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.Models;

/**
 *
 * @author julig
 */
public class JGR_Telefone {
    private int id_telefone;
    private String numero;
    private String operadora;
    private String tipo;
    private JGR_Cliente cliente;

    public JGR_Telefone(int id_telefone, String numero, String operadora, String tipo) {
        this.id_telefone = id_telefone;
        this.numero = numero;
        this.operadora = operadora;
        this.tipo = tipo;
    }
    public JGR_Telefone() {
       
    }
    

    public int getId_telefone() {
        return id_telefone;
    }

    public void setId_telefone(int id_telefone) {
        this.id_telefone = id_telefone;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getOperadora() {
        return operadora;
    }

    public void setOperadora(String operadora) {
        this.operadora = operadora;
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
