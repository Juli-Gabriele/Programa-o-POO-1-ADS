/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_pessoaveiculo.models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Proprietario {
    
    private  String id;
    private String nome;
    private List<JGR_Veiculos> veiculo = new ArrayList<>();

    public JGR_Proprietario(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    
    public JGR_Proprietario() {
        
    }

    
    public String gerarLinhaAquivo(){
        
       StringBuilder sb = new StringBuilder();
        sb.append(this.toString());
        for (JGR_Veiculos v : veiculo) {
            sb.append(";").append(v.toString());
        }
        return sb.toString();
    }
        
   

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<JGR_Veiculos> getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(List<JGR_Veiculos> veiculo) {
        this.veiculo = veiculo;
    }
    
    
    
    
}
