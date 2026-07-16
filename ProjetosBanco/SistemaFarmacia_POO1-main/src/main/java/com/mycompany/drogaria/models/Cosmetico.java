/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.drogaria.models;

/**
 *
 * @author GHOST
 */
public class Cosmetico extends Produto {
    private String marca;
    private String tipo;
    private String categoria;

    public Cosmetico(String nome, double preco, int codigo, String dataValidade, String marca, String tipo, String categoria) {
        super(nome, preco, codigo, dataValidade);
        this.marca = marca;
        this.tipo = tipo;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Tipo: C,"+super.toString() +
               ", Marca: " + marca +
               ", Tipo: " + tipo+
               ", Categoria:" + categoria+";";
    }
}