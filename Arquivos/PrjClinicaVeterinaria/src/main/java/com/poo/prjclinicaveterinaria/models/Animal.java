/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjclinicaveterinaria.models;
import com.poo.prjclinicaveterinaria.models.Cliente;
/**
 *
 * @author julig
 */
public class Animal {
    
    private String nome;
    private String especie;
    private int idade;
    private Cliente dono;
    private Veterinario veterinario;

    public Animal(String nome, String especie, int idade, Veterinario veterinario){
        this.nome = nome;
        this.especie =especie;
        this.dono = dono;
        this.idade = idade;
        this.veterinario= veterinario;

    }

    public Cliente getDono() {
        return dono;
    }

    public void setDono(Cliente dono) {
        this.dono = dono;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(Veterinario veterinario) {
        this.veterinario = veterinario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }


 
    
    
    
    
}
 
    
    
    
    

