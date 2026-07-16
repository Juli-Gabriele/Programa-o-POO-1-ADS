/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.models;

import java.util.ArrayList;
import java.util.List;


public class Time {
    
    private  String nome;
    private  String identificador;
    private List<Jogador> listaJogador;
    
    
    public Time(String nome, String identificador){
        this.nome = nome;
        this.identificador = identificador;
        this.listaJogador = new ArrayList<>();
    }

    public Time() {
         
    }
    

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public List<Jogador> getListaJogador() {
        return listaJogador;
    }

    public void setListaJogador(List<Jogador> listaJogador) {
        this.listaJogador = listaJogador;
    }
    
    
    
}
