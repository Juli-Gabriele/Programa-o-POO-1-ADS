/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.JGR_CRUD;

import com.poo.sistemaveiculo.BO.JGR_BO_Peca;
import com.poo.sistemaveiculo.Models.JGR_Peca;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUD_Peca {
     public static void executar(Scanner scanner) {
        JGR_BO_Peca bo = new JGR_BO_Peca();

        int opcao;

        do {
            System.out.println("=== MENU PECA ===");
            System.out.println("1 - Cadastrar Peca");
            System.out.println("2 - Listar Pecas");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Deletar");      
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    JGR_Peca p = new JGR_Peca();
                    System.out.print("Nome: ");
                    p.setNome(scanner.nextLine());
                    System.out.print("Fabricante: ");
                    p.setFabricante(scanner.nextLine());
                    System.out.print("Valor: ");
                    p.setValor(scanner.nextDouble()); 
                    bo.salvar(p);
                    System.out.println("Peca cadastrada com sucesso!");
                }
                case 2 -> {
                    List<JGR_Peca> lista = bo.ListarPeca();
                    lista.forEach(p -> System.out.println(
                            p.getId_peca()+ " | " + p.getNome()
                            + " | " + p.getFabricante() + " | " + p.getValor()));
                }

                case 3 -> {
                      bo.ListarPeca().forEach(p -> System.out.println(p.getId_peca()+ " | " + p.getNome()));
                    System.out.print("ID da peca a atualizar: ");
                    int id = scanner.nextInt(); 
                    scanner.nextLine();
                    System.out.print("Novo Valor: ");
                    double valor = scanner.nextDouble(); 
                    
                    JGR_Peca p = new JGR_Peca();
                    p.setId_peca(id);
                    p.setValor(valor);
                    

                    boolean ok = bo.atualizarPreco(id, valor);
                    if (ok) {
                        System.out.println("Preco atualizado com sucesso!");
                    } else {
                        System.out.println("ID nao encontrado.");
                    }
                }
                case 4 -> {
                    System.out.print("Informe o Id da Peca: ");
                     int id = scanner.nextInt(); 
                      boolean ok = bo.DeletePeca(id);
                      if(ok) System.out.println("Peca deletada com sucesso");
                      else System.out.println("Id não encontrado");
               
                   
                }
                case 0 ->
                    System.out.println("Voltando ao menu principal...");
                default ->
                    System.out.println("Opcao invalida.");
            }

        } while (opcao != 0);
    }

}
