/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.drogaria.models;

/**
 *
 * @author GHOST
 */
public class Medicamento extends Produto {
    private boolean controlado;
    private String tarja;
    
    public Medicamento(String nome, double preco, int codigo, String dataValidade, boolean controlado, String tarja) {
        super(nome, preco, codigo, dataValidade);
        this.controlado = controlado;
        this.tarja = tarja;
    }

    @Override
    public String toString() {
        return "Tipo: M,"+super.toString() +", Controlado: " + controlado+", Tarja: "+ tarja+";";
    }
}