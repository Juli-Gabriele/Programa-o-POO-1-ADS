/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_pessoaveiculo.models;

/**
 *
 * @author julig
 */
public class JGR_Fisica extends JGR_Proprietario {
    
    private String cpf;

    public JGR_Fisica(String id, String nome, String cpf) {
        super(id, nome);
        this.cpf = cpf;
    }

    public JGR_Fisica() {
    }

    
    public String toString(){
        
        
        // SE CASO ID ANTES DE PF
       // return super.getId() + ",PF," + super.getNome() + "," + this.cpf; // ID primeiro

        
        return "PF," + super.getId() + "," + super.getNome() + "," + this.cpf;
        
    }
    
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

   
    
    
}
