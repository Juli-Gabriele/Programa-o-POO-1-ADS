/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.prj_exemplo_bancodedados;

import com.poo.prj_exemplo_bancodedados.BO.PessoaBO;
import com.poo.prj_exemplo_bancodedados.Dao.PessoaDao;
import com.poo.prj_exemplo_bancodedados.models.Pessoa;

/**
 *
 * @author julig
 */
public class Prj_Exemplo_BancoDeDados {

    
   public static void main(String[] args) {
        Pessoa p = new Pessoa();
        
        p.setNome("Teste 10 ");
        p.setCpf("00011122555");
        p.setIdade(35);
        
        PessoaBO pBO = new PessoaBO();        
        pBO.salvar(p);
        
        System.out.println("*******************************************");
        for (Pessoa pessoa : pBO.getPessoas()) {
            System.out.println("ID: "+ pessoa.getId_Pessoa());
            System.out.println("Nome: "+ pessoa.getNome());
            System.out.println("Cpf: "+ pessoa.getCpf());
            System.out.println("Idade: "+ pessoa.getIdade());
        }
        System.out.println("*******************************************");
    }
}
    
    

