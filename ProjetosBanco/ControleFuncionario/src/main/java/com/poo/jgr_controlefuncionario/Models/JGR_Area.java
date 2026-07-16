/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.Models;

import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_Area {
    private  int id_area;
    private String nome;
    private String responsavel;
    private List<JGR_Departamento> depto;

    public List<JGR_Departamento> getDepto() {
        return depto;
    }

    public void setDepto(List<JGR_Departamento> depto) {
        this.depto = depto;
    }

    
    public JGR_Area() {
        
    }
    public JGR_Area(int id_area, String nome, String responsavel) {
        this.id_area = id_area;
        this.nome = nome;
        this.responsavel = responsavel;
    }

    public int getId_area() {
        return id_area;
    }

    public void setId_area(int id_area) {
        this.id_area = id_area;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
    
    
}
