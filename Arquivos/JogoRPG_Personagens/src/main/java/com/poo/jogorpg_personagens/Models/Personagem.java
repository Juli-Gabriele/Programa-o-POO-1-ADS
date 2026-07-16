/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jogorpg_personagens.Models;

/**
 *
 * @author julig
 */
public abstract  class Personagem {
    
    protected String nome;
    protected int pontoVida;    
    public Personagem (String nome, int pontoVida){
        
        this.nome = nome;
        this.pontoVida = pontoVida;       
        
    }
        
    public void receberDano(int Dano){
        pontoVida = pontoVida - Dano;
        System.out.println(nome + " recebeu " + Dano + " de dano! HP: " + pontoVida + "\n");

        
    }    
    public  abstract void ataque();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPontoVida() {
        return pontoVida;
    }

    public void setPontoVida(int pontoVida) {
        this.pontoVida = pontoVida;
    }

   public abstract int getDano(); 
    
    
        
        
    
    
}


