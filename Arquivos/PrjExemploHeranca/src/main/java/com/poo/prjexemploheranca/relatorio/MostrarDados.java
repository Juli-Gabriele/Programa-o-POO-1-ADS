/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjexemploheranca.relatorio;

import com.poo.prjexemploheranca.modelos.PessoaJuridica;
import com.poo.prjexemploheranca.modelos.PessoaFisica;
import com.poo.prjexemploheranca.modelos.Pessoa;

/**
 *
 * @author julig
 */
public class MostrarDados {
    public void mostrar(Pessoa p){
    
        System.out.println("Nome :"+p.getNome());

    }
    
    public void mostrar(PessoaFisica pf){
    
        Pessoa  p = pf;
        mostrar(p);
        
        System.out.println("CPF :"+pf.getCpf());
        System.out.println("RG :"+pf.getRg());
      

    }
    
    public void mostrar(PessoaJuridica pj){
        Pessoa p = pj;
        mostrar(p);
        System.out.println("CNPJ :"+pj.getCnpj());
        System.out.println("Incricao Estadual :"+pj.getInscEstadual());
      

    }
    
}
