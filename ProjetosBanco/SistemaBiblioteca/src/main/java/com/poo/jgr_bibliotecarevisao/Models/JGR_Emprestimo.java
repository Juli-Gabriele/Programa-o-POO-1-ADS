/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_bibliotecarevisao.Models;

/**
 *
 * @author julig
 */
public class JGR_Emprestimo {
 private int id;

 private String status;
 private Double multa_aculmulada;
 private JGR_Aluno aluno;

    public JGR_Emprestimo() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

  
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getMulta_aculmulada() {
        return multa_aculmulada;
    }

    public void setMulta_aculmulada(Double multa_aculmulada) {
        this.multa_aculmulada = multa_aculmulada;
    }

    public JGR_Aluno getAluno() {
        return aluno;
    }

    public void setAluno(JGR_Aluno aluno) {
        this.aluno = aluno;
    }

    

    
 
 
 
}
