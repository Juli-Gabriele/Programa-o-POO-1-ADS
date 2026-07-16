/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_restaurante;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Restaurantes {
    
    private String id ;
    private String nome;
    private List<JGR_Prato> pratos = new ArrayList<>();

    public JGR_Restaurantes(String id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    public JGR_Restaurantes() {
       
    }
    
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(",").append(nome);
        for (JGR_Prato p : pratos) {
            sb.append(";").append(p.toString());
           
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

    public List<JGR_Prato> getPratos() {
        return pratos;
    }

    public void setPratos(List<JGR_Prato> pratos) {
        this.pratos = pratos;
    }
    
    
    
}
