/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjexemploheranca.modelos;
import com.poo.prjexemploheranca.modelos.Carro;
import java.util.List;
/**
 *
 * @author julig
 */
public class Pessoa {
    
    private String nome;
    List<Carro>lstCarro;

    public List<Carro> getLstCarro() {
        return lstCarro;
    }

    public void setLstCarro(List<Carro> lstCarro) {
        this.lstCarro = lstCarro;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    
    
}
