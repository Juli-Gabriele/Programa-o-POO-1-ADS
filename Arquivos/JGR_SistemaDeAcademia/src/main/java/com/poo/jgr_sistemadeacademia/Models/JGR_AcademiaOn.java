/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.Models;

/**
 *
 * @author julig
 */
public class JGR_AcademiaOn extends JGR_Modalidade {
    private String plataforma;

    public JGR_AcademiaOn(String nome, String instrutor, String plataforma) {
        super(nome, instrutor);
        this.plataforma = plataforma;
    }

    public JGR_AcademiaOn() {
    }
    
    
    public String toString(){
        
          return "ONL," + super.toString() + "," + plataforma;
        
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
    
    
    
    
}
