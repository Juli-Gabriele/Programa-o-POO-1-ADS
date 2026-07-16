/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jogorpg_personagens.Models;

import com.poo.jogorpg_personagens.Interface.Magia;
import java.util.Scanner;


/**
 *
 * @author julig
 */
public class Mago extends Personagem implements Magia{
    private  int Dano = 40;
    public Mago(String nome, int pontoVida) {
        super(nome, pontoVida);
    }

    @Override
    public void ataque() {
        lancarFeitico();
    }

    @Override
    public void lancarFeitico() {
      
        
      System.out.println( nome + " Lancando Feitico!");
    }

    @Override
    public int getDano() {
        return Dano;
    }
    
}
