/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.Models;

/**
 *
 * @author julig
 */
public class JGR_AcademiaPr  extends JGR_Modalidade{
    
    private String sala;

    public JGR_AcademiaPr(String nome, String instrutor, String sala) {
        super(nome, instrutor);
        this.sala = sala;
    }

    public JGR_AcademiaPr() {
    }

    
    public String toString(){
        
         return "PRE," + super.toString() + "," + sala;
    }
    
    
    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }
    
    
    
    
}
