/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjclinicaveterinaria.models;

import com.poo.prjclinicaveterinaria.models.Pessoa;

/**
 *
 * @author julig
 */
public class Veterinario extends Pessoa {
    
    private String crmv;
    private String especialidade;
    
    
    public Veterinario(String nome, String cpf, String endereco, String crmv, String especialidade){
        super(nome,cpf,endereco);
        this.crmv = crmv;
        this.especialidade = especialidade;
    }


    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv ) {
        this.crmv = crmv;
    }
    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
    
}
