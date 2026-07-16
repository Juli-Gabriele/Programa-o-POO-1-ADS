/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_restaurante;

/**
 *
 * @author julig
 */
public class JGR_Quente  extends JGR_Prato{
    private int temperatura;

    public JGR_Quente(String nome, String chef,int temperatura) {
        super(nome, chef);
        this.temperatura = temperatura;
    }

    public JGR_Quente() {
    }

    
     public String toString(){
        
          return "QUE," + super.toString() + "," + temperatura;
        
    }
    
    
    
    
    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
    
    
    
}
