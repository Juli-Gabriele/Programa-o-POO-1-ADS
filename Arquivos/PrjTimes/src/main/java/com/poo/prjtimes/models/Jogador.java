/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.models;

/**
 *
 * @author julig
 */
public class Jogador {
    
    private String nome;
    private String data_nasci;
    private Time time;
    
    public Jogador(String nome, String data_nasci){
        this.nome = nome;
        this.data_nasci = data_nasci;
        this.time = time;
       
    }
    
    public Jogador(){
        
 
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getData_nasci() {
        return data_nasci;
    }

    public void setData_nasci(String data_nasci) {
        this.data_nasci = data_nasci;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }
    
    
}
