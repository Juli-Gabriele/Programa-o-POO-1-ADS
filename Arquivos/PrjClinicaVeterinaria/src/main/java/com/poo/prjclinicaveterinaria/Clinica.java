/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjclinicaveterinaria;

import com.poo.prjclinicaveterinaria.models.Veterinario;
import  com.poo.prjclinicaveterinaria.models.Cliente;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class Clinica {
    private String nome;
    private ArrayList<Cliente> clientes = new ArrayList<Cliente> ();
    private ArrayList<Veterinario> veterinario = new ArrayList<Veterinario> ();

    public Clinica (){

        veterinario.add(new Veterinario("Dra.Maria", "12345678910", "Rua B","123","Cirugias."));
        veterinario.add(new Veterinario("Dra. Paula", "55566677788", "Av. Central, 126", "67890","Dermatologia."));
        veterinario.add(new Veterinario("Dra. Joao", "1234568911","Av. Brasil, 520", "123456", "Clínico Geral."));
    }

    public  void adicionarCliente (Cliente cliente){
        clientes.add(cliente);

    }
    public Cliente buscarClientePorCpf(String cpf) {
        for (Cliente c : clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null; // Retorna null se não achar
    }


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Cliente> getCliente() {
        return clientes;
    }

    public void setCliente(ArrayList<Cliente> cliente) {
        this.clientes = cliente;
    }

    public ArrayList<Veterinario> getVeterinario() {
        return veterinario;
    }

    public void setVeterinario(ArrayList<Veterinario> veterinario) {
        this.veterinario = veterinario;
    }
}








