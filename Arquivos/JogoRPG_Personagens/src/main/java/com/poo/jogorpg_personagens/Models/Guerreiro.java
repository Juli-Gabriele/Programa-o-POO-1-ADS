/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jogorpg_personagens.Models;


import com.poo.jogorpg_personagens.Interface.CombateCorpoACorpo;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class Guerreiro extends Personagem implements CombateCorpoACorpo {

    private int Dano = 25;

    public Guerreiro(String nome, int pontoVida) {
        super(nome, pontoVida);
    }

    @Override
    public void ataque() {
        usarArma();
    }

    @Override
    public void usarArma() {

        System.out.println(nome + " Ataque com a Espada!");
    }

    @Override
    public int getDano() {
        return Dano;
    }

   
    

}
