/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_provarevisao.Models;

/**
 *
 * @author julig
 */
public class JGR_Carga {
    private int id;
    private Double  peso_toneladas;
    private String data_registro;
    private JGR_Silo silo;

    public JGR_Carga() {
    }

    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Double getPeso_toneladas() {
        return peso_toneladas;
    }

    public void setPeso_toneladas(Double peso_toneladas) {
        this.peso_toneladas = peso_toneladas;
    }

    public String getData_registro() {
        return data_registro;
    }

    public void setData_registro(String data_registro) {
        this.data_registro = data_registro;
    }

    public JGR_Silo getSilo() {
        return silo;
    }

    public void setSilo(JGR_Silo silo) {
        this.silo = silo;
    }
    
    
    
    
    
    
    
}
