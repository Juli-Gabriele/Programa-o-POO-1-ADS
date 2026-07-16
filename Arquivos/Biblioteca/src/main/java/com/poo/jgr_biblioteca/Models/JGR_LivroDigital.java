/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_biblioteca.Models;

/**
 *
 * @author julig
 */
public class JGR_LivroDigital extends JGR_Livro {
    
    private String formato;

    public JGR_LivroDigital(String nome, String autor, String formato) {
        super(nome, autor);
        this.formato = formato;
    }

    public JGR_LivroDigital() {
    }

    
    public  String toString(){
        
          return "DIG," + super.toString() + "," + formato;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }
    
    
    
    
    
   
    
  
    
    
    
    
}
