/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_pessoaveiculo.models;

/**
 *
 * @author julig
 */
public class JGR_Juridica extends JGR_Proprietario{
    private  String cnpj;

    public JGR_Juridica( String id, String nome,String cnpj) {
        super(id, nome);
        this.cnpj = cnpj;
    }

    public JGR_Juridica() {
     }

  
    public String toString(){
        // SE CASO ID ANTES DE PJ 
        //return super.getId() + ",PJ," + super.getNome() + "," + this.cnpj; // ID primeiro
        return "PJ," + super.getId() +  "," + super.getNome() + "," + this.cnpj;
        
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    
}
