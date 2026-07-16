/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.poo.prjexemploheranca;

/**
 *
 * @author julig
 */
import com.poo.prjexemploheranca.relatorio.MostrarDados;
import com.poo.prjexemploheranca.modelos.PessoaJuridica;
import com.poo.prjexemploheranca.modelos.PessoaFisica;
import com.poo.prjexemploheranca.menus.Menu;
import java.util.List;
import java.util.ArrayList;

public class PrjExemploHeranca {

    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica();
        pf.setNome("teste PF ");
        pf.setRg("012345678");
        pf.setCpf("000.111.222-33");

       PessoaJuridica pj =  new PessoaJuridica();
       pj.setNome("Teste Pj");
       pj.setCnpj("012345678912345");
       pj.setInscEstadual("123456789874");
       
       
       
       MostrarDados md = new MostrarDados();
       
       //md.mostrar(pf);
       //md.mostrar(pj);
       //MostrarDados2 md2 = new MostrarDados2();
      // md2.mostrar(pf);
      
     /*arro c1 = new Carro();
      c1.setNome("Gol");
      c1.setMarca("Vw");
      c1.setModelo("G6");
      c1.setAno("2020");
      c1.setPessoa(pf);
      
      Carro c2 = new Carro();
      c2.setNome("Palio");
      c2.setMarca("Fiat");
      c2.setModelo("Ex");
      c2.setPlaca("A3B111111");
      c2.setAno("2018");
      c2.setPessoa(pj);
      
      Carro c3 = new Carro();
      c3.setNome("Fiesta");
      c3.setMarca("For");
      c3.setModelo("EXL");
      c3.setPlaca("AZ3333333");
      c3.setAno("2017");
      c3.setPessoa(pf);
      
      
     List<Carro> lstCarroPf = new ArrayList<>();
     lstCarroPf.add(c1);
     lstCarroPf.add(c3);
     pf.setLstCarro(lstCarroPf);

     List<Carro> lstCarroPj = new ArrayList<>();
     lstCarroPj.add(c2);
     pf.setLstCarro(lstCarroPj);
     
     Mostrar3  md3 = new Mostrar3();
     md3.mostrarPessoa(pf);
     
     md3.mostrarCarro(c3);*/
        
      Menu mu=  new Menu ();
      mu.Menu();
      
        //List<Pessoa> lstP = ma.lerArquivo();
        //for (Pessoa pessoa : lstP) {
           // md3.mostrarPessoa(pessoa);
           // System.out.println("*************************");
        //}

    }

}
