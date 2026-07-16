/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.CRUD;

import com.poo.jgr_sistemaprodutoscategoria1n.BO.JGR_CategoriaBO;
import com.poo.jgr_sistemaprodutoscategoria1n.BO.JGR_ProdutoBo;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Categoria;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUPproduto {
    
       JGR_ProdutoBo bo = new  JGR_ProdutoBo();
    
      public void executar(Scanner scanner) {
     
    
       
        int opcao;

        do {
            System.out.println("=== MENU VEICULO ===");
            System.out.println("1 - Listar Produto:");       
            System.out.println("2 -  Atualizar Produto ");
            System.out.println("3 - Listar Produtos por Categoria");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            
        switch(opcao) {
   
            
               case 1 -> {
                    List<JGR_Produtos> lista =  bo.getJGR_Produtos();
                    lista.forEach(p -> System.out.println(
                            p.getId_produto()+ " | " + p.getNome()
                            + " | " + p.getEstoque()));
                }
               
               case 2 ->{
                   System.out.println("Informe o id do Produto");
                   int id = scanner.nextInt();
                   String nome = scanner.nextLine();
                   System.out.println("Informe o novo valor");
                   double valor = scanner.nextDouble();
                   boolean ok = bo.AtualizarProduto(valor, id);
                   
                   if(ok) System.out.println("Atualizado com sucesso");
                   else System.out.println("Id não encontrado");
                            
                   
               }
                  
                case 0 ->
                    System.out.println("Voltando ao menu principal...");
                default ->
                    System.out.println("Opção invalida.");
            
        }
        } while (opcao != 0);
    }
               
               
}
