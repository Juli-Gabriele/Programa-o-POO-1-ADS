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
public class JGR_Departamento {
    private  int id_depto;
    private String nome;
    private  int andar;
    private JGR_Area area;
    private List<JGR_funcionario> funcionario;

    public List<JGR_funcionario> getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(List<JGR_funcionario> funcionario) {
        this.funcionario = funcionario;
    }

    public JGR_Departamento(int id_depto, String nome, int andar) {
        this.id_depto = id_depto;
        this.nome = nome;
        this.andar = andar;
        this.area = area;
    }
    public JGR_Departamento() {
       
    }

    public int getId_depto() {
        return id_depto;
    }

    public void setId_depto(int id_depto) {
        this.id_depto = id_depto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAndar() {
        return andar;
    }

    public void setAndar(int andar) {
        this.andar = andar;
    }

    public JGR_Area getArea() {
        return area;
    }

    public void setArea(JGR_Area area) {
        this.area = area;
    }
    
    
    
}
