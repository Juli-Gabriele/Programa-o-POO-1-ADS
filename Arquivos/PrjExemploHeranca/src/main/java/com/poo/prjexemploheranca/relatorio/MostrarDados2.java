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
public class MostrarDados2 {
    
    public  static void mostrar(Pessoa p){
        
        System.out.println("Nome:" + p.getNome());
         if(p instanceof PessoaFisica pf){
        
         System.out.println("CPF:"+ pf.getCpf());
         System.out.println("RG:"+ pf.getRg());
        
    }
         else 
         {
    
            PessoaJuridica pj = (PessoaJuridica)p;
            System.out.println("CNPJ:"+ pj.getCnpj());
            System.out.println("Inscri.Estadual:"+ pj.getInscEstadual());
         }    
    }
}
