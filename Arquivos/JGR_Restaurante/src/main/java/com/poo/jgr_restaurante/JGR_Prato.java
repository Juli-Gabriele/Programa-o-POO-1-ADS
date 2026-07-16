/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_restaurante;

/**
 *
 * @author julig
 */
public class JGR_Prato {

    private String nome;
    private String chef;

    public JGR_Prato(String nome, String chef) {
        this.nome = nome;
        this.chef = chef;
    }

    public JGR_Prato() {

    }

    public String toString() {

        return nome + "," + chef;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getChef() {
        return chef;
    }

    public void setChef(String chef) {
        this.chef = chef;
    }

}
