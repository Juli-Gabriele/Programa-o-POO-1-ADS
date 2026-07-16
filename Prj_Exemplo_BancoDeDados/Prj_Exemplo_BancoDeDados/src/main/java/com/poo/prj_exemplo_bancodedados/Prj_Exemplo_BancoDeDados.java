/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.prj_exemplo_bancodedados;

import com.poo.prj_exemplo_bancodedados.bo.PessoaBO;
import com.poo.prj_exemplo_bancodedados.dao.PessoaDAO;
import com.poo.prj_exemplo_bancodedados.models.Pessoa;

/**
 *
 * @author user
 */
public class Prj_Exemplo_BancoDeDados {

    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        
        p.setNome("Teste 2");
        p.setCpf("00011122555");
        p.setIdade(30);
        
        PessoaBO pBO = new PessoaBO();        
        pBO.salvar(p);
        
        System.out.println("*******************************************");
        for (Pessoa pessoa : pBO.getPessoas()) {
            System.out.println("ID: "+ pessoa.getId_pessoa());
            System.out.println("Nome: "+ pessoa.getNome());
            System.out.println("Cpf: "+ pessoa.getCpf());
            System.out.println("Idade: "+ pessoa.getIdade());
        }
        System.out.println("*******************************************");
    }
}
