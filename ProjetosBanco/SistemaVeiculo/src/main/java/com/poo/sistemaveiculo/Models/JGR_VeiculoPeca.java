/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.Models;

/**
 *
 * @author julig
 */
public class JGR_VeiculoPeca {
  
    private int id_veiculo;
    private int id_peca;

    public JGR_VeiculoPeca() {}

    public JGR_VeiculoPeca(int id_veiculo, int id_peca) {
        this.id_veiculo = id_veiculo;
        this.id_peca = id_peca;
    }

    public int getId_veiculo() { return id_veiculo; }
    public void setId_veiculo(int id_veiculo) { this.id_veiculo = id_veiculo; }

    public int getId_peca() { return id_peca; }
    public void setId_peca(int id_peca) { this.id_peca = id_peca; }
}
    
    

