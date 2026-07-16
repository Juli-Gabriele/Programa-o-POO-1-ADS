/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.Models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Veiculo {
    
    
    private  int id_veiculo;
    private  String placa;
    private String marca;
    private String modelo;
    private List<JGR_Peca> peca = new ArrayList<>();

    public JGR_Veiculo(int id_veiculo, String placa, String marca, String modelo) {
        this.id_veiculo = id_veiculo;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
    }  

    public List<JGR_Peca> getPeca() {
        return peca;
    }

    public void setPeca(List<JGR_Peca> peca) {
        this.peca = peca;
    }
    
    public JGR_Veiculo(){
        
    }
    
    public int getId_veiculo() {
        return id_veiculo;
    }

    public void setId_veiculo(int id_veiculo) {
        this.id_veiculo = id_veiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    
    
}
