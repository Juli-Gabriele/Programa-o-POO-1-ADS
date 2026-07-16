/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjexemploheranca.relatorio;

import com.poo.prjexemploheranca.modelos.PessoaJuridica;
import com.poo.prjexemploheranca.modelos.PessoaFisica;
import com.poo.prjexemploheranca.modelos.Pessoa;
import com.poo.prjexemploheranca.modelos.Carro;
import java.util.List;

/**
 *
 * @author julig
 */
public class Mostrar3 {

    public void mostrarPessoa(Pessoa p) {
        System.out.println("Nome:" + p.getNome());

        if (p instanceof PessoaFisica pf) {

            System.out.println("CPF:" + pf.getCpf());
            System.out.println("RG:" + pf.getRg());

        } else {

            PessoaJuridica pj = (PessoaJuridica) p;
            System.out.println("CNPJ:" + pj.getCnpj());
            System.out.println("Inscri.Estadual:" + pj.getInscEstadual());
        }
        mostrarCarro(p.getLstCarro());

    }

    public void mostrarCarro(List<Carro> carros) {

        //for it 
        for (Carro carro : carros) {

            System.out.println("Nome" + carro.getNome());
            System.out.println("Marca" + carro.getMarca());
            System.out.println("Modelo" + carro.getModelo());
            System.out.println("Placa" + carro.getPlaca());
            System.out.println("Ano" + carro.getMarca());

        }

    }

    public void mostrarCarro(Carro c) {

        System.out.println("Nome" + c.getNome());
        System.out.println("Marca" + c.getMarca());
        System.out.println("Modelo" + c.getModelo());
        System.out.println("Placa" + c.getPlaca());
        System.out.println("Ano" + c.getMarca());

        System.out.println("************PROPRIETARIO********");
        
        
        
        Pessoa p = c.getPessoa();
        if(p != null){
            
            if(p.getNome() != null){
                System.out.println("Nome :" + p.getNome());
            } 
            if  (p instanceof PessoaFisica pf){
            System.out.println("CPF :" + ((PessoaFisica) p).getCpf());
            
        }else if (p instanceof PessoaJuridica pj){
                System.out.println ("CNPJ :" + pj.getCnpj());
            }
        }
      }
    
    
}
