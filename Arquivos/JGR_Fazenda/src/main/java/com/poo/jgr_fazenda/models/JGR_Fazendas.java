/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_fazenda.models;

import com.poo.jgr_fazenda.models.JGR_Atividade;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Fazendas {
    
    
    private  String cnpj;
    private String nome;
    private List <JGR_Atividade> atv = new LinkedList<>();
            

    public JGR_Fazendas(String cnpj, String nome) {
      
        this.cnpj = cnpj;
        this.nome = nome;
    }
    
    public JGR_Fazendas() {
       
    }

     public String toString(){
          StringBuilder sb = new StringBuilder();
        sb.append(cnpj).append(";").append(nome);
        for (JGR_Atividade a : atv) {
            sb.append(";").append(a.toString());
           
        }
        return sb.toString();
    }

    public List<JGR_Atividade> getAtv() {
        return atv;
    }

    public void setAtv(List<JGR_Atividade> atv) {
        this.atv = atv;
    }
    
    
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    
    
}
