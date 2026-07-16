/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.Models;

/**
 *
 * @author julig
 */
public class JGR_funcionario {
    private  int id_func;
    private String nome;
    private  String cargo;
    private  double salario;
    private JGR_Departamento depto;

    public JGR_funcionario() {
       
    }

    public JGR_funcionario(int id_func, String nome, String cargo, double salario) {
        this.id_func = id_func;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    public int getId_func() {
        return id_func;
    }

    public void setId_func(int id_func) {
        this.id_func = id_func;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public JGR_Departamento getDepto() {
        return depto;
    }

    public void setDepto(JGR_Departamento depto) {
        this.depto = depto;
    }
    
    
    
    
}
