/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjexemploheranca.menus;

import com.poo.prjexemploheranca.gerenciar_Dados.ManterArquivoCarro;
import java.util.Scanner;
import com.poo.prjexemploheranca.gerenciar_Dados.ManterArquivo;
import com.poo.prjexemploheranca.modelos.Pessoa;
import com.poo.prjexemploheranca.modelos.Carro;
import com.poo.prjexemploheranca.modelos.Carro;
import com.poo.prjexemploheranca.modelos.Pessoa;
import com.poo.prjexemploheranca.modelos.PessoaFisica;
import com.poo.prjexemploheranca.modelos.PessoaFisica;
import com.poo.prjexemploheranca.modelos.PessoaJuridica;
import com.poo.prjexemploheranca.modelos.PessoaJuridica;
import java.util.List;

/**
 *
 * @author julig
 */
public class Menu {
    
    
    ManterArquivo ma = new ManterArquivo();
    ManterArquivoCarro mc= new ManterArquivoCarro ();
    private Scanner sc = new Scanner(System.in);
    int opcao = 0;
    
    public void Menu (){
        
        do{
            
          System.out.println("\n ============= SISTEMA DE GESTAO DE VEICULOS ==========");
          System.out.println("1.Cadastrar Pessoa Fisica(PF)");
          System.out.println("2.Cadastrar Pessoa Juridica(Pj)");
          System.out.println("3. Adicionar um novo carro a uma pessoa existente : ");
          System.out.println("4. Consultar Carros por CPF/CNPJ : ");
          System.out.println("5.Sair ");
          System.out.println("Escolha uma opcao: "); 
           
         
        try{
            opcao = Integer.parseInt(sc.nextLine());
            
        } 
        
        catch(NumberFormatException e){
            System.out.println("Erro: Digite numero valido:");
            continue;
        }
        
        
        switch(opcao){
            
            case 1:
              cadastrarPf();
              break;
              
            case 2:
              cadastrarPJ();
              break;
              
            case 3: 
                adicionarCarropessoaExistente();
                break;    
                
            case 4:
                consultarCarros(); 
                break;
            case 5 :
                System.out.println("Ecerrando");
                break;
                
            default :
                System.out.println("Opcao Invalida");
        }
      } while(opcao != 5);
        
        sc.close();
        
        
  
}

    private void cadastrarPf() {
        
        System.out.println("\n --- CADASTRO DE PESSOA FISICA --");
        PessoaFisica pf = new PessoaFisica();
        
        System.out.println("NOME :");
        pf.setNome(sc.nextLine());
        System.out.println("RG :");
        pf.setRg(sc.nextLine());
        System.out.println("CPF :");
        pf.setCpf(sc.nextLine());
        
        ma.escreverArquivo(pf);
        System.out.println("Pessoa Cadastrada com sucesso!");
        cadastrarCarros(pf);
    }
    


    private void cadastrarPJ() {
     
       System.out.println("\n --- CADASTRO DE PESSOA FISICA --");
 
       PessoaJuridica pj =  new PessoaJuridica();
       
       System.out.println("NOME :");
       pj.setNome(sc.nextLine());
       System.out.println("CNPJ:");
       pj.setCnpj(sc.nextLine());
       System.out.println("INCRESTADUAL :");
       pj.setInscEstadual(sc.nextLine());
       ma.escreverArquivo(pj);
        System.out.println("Pessoa Cadastrada com sucesso!");
        cadastrarCarros(pj);
    }

        private void cadastrarCarros(Pessoa proprietario) {
        String resposta;
        do {
            System.out.print("\nDESEJA CADASTRAR UM CARRO PARA ESTE PROPRIETARIO? (S/N): ");
            resposta = sc.nextLine().toUpperCase();
            if (resposta.equals("S")) {
                Carro c = new Carro();
                System.out.print("Nome do Carro: ");
                c.setNome(sc.nextLine());
                System.out.print("Marca: ");
                c.setMarca(sc.nextLine());
                System.out.print("Modelo: ");
                c.setModelo(sc.nextLine());
                System.out.print("Placa: ");
                c.setPlaca(sc.nextLine());
                System.out.print("Ano: ");
                c.setAno(sc.nextInt());
                
                c.setPessoa(proprietario); 
                mc.escreverArquivo(c);    
                System.out.println("Carro vinculado com sucesso!");
            }
        } while (!resposta.equals("N"));
    }
            
          
        
       

    private void adicionarCarropessoaExistente() {
            
        System.out.print("\nDigite o CPF ou CNPJ do proprietario: ");
        String documento = sc.nextLine();
         List<Pessoa> todasPessoas = ma.lerArquivo();
            Pessoa PessoaEncontrada = null;
            
            for(Pessoa p : todasPessoas){
               
                if(p instanceof PessoaFisica pf && pf.getCpf().equals(documento)){
                   
                } else if(p instanceof PessoaJuridica pj && pj.getCnpj().equals(documento)){
                 break;
                }
                
            }
            
            if(PessoaEncontrada != null){
                
                System.out.println("Proprietário encontrado" + PessoaEncontrada.getNome());
            } else{
                System.out.println("Nenhum proprietário encontrado");
            }
    }
    private void consultarCarros() {
        
        System.out.print("\nDigite o CPF ou CNPJ para consultar os carros: ");
        String doc = sc.nextLine();
        List<Carro> carros = mc.buscarCarrosPorPessoa(doc);
        
        if (carros.isEmpty()) {
            System.out.println("Nenhum carro encontrado para este documento.");
        } else {
            System.out.println("--- LISTA DE VEICULOS ---" + carros.size());
            for (Carro c : carros) {
                System.out.println("Carro: " + c.getNome() + " | Placa: " + c.getPlaca() + " | Modelo: " + c.getModelo());
            }
        }
    }
        
   
}