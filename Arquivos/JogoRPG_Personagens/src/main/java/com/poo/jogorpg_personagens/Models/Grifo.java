/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jogorpg_personagens.Models;


import com.poo.jogorpg_personagens.Interface.CombateCorpoACorpo;
import com.poo.jogorpg_personagens.Interface.Voar;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class Grifo extends Personagem implements CombateCorpoACorpo, Voar {

    private int Dano = 35 ;

    public Grifo(String nome, int pontoVida) {
        super(nome, pontoVida);
    }

    @Override
    public void ataque() {
        usarArma();
        voar();

    }

    @Override
    public void voar() {
        System.out.println(nome + " Abrindo Voo  e atacando com as garras!");
    }

    @Override
    public void usarArma() {
     
        System.out.println(nome + " Ataque com as garras !");

    }

    @Override
    public int getDano() {
        return Dano;
    }
    
    
}
