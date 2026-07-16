/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_biblioteca.Models;

/**
 *
 * @author julig
 */
public class JGR_LivroFisico extends JGR_Livro{
    private String corredor;

    
    
    public JGR_LivroFisico(String nome, String autor, String corredor) {
        super(nome, autor);
        this.corredor = corredor;
    }

    public JGR_LivroFisico() {
    }

     public  String toString(){
        
          return "FIS," + super.toString() + "," +corredor;
    }

    public String getCorredor() {
        return corredor;
    }

    public void setCorredor(String corredor) {
        this.corredor = corredor;
    }
    
   
    
    
    
}
