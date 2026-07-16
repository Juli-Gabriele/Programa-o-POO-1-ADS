/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.Models;

/**
 *
 * @author julig
 */
public class JGR_Peca {
    private int id_peca;
    private String nome;
    private String  fabricante;
    private double valor;
    private JGR_Veiculo veiculo;

    public JGR_Peca() {
        
    }
    
    

    public JGR_Peca(int id_peca, String nome, String fabricante, double valor) {
        this.id_peca = id_peca;
        this.nome = nome;
        this.fabricante = fabricante;
        this.valor = valor;
    }

    public int getId_peca() {
        return id_peca;
    }

    public void setId_peca(int id_peca) {
        this.id_peca = id_peca;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
    
    
    
}
