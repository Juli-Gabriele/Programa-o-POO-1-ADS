/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.CRUD;

import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CrudFinal {
     public  void executar(Scanner scanner) {
        int opcao;
        JGR_CRUDcategoria crudc = new JGR_CRUDcategoria();
        JGR_CRUPproduto  crudp = new JGR_CRUPproduto();

        do {
            System.out.println("=== SISTEMA DE MANUTENCAO DE VEICULOS ===");
            System.out.println("1 - Gerenciar Categoria");
            System.out.println("2 - Gerenciar Produtos");
          
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> crudc.executar(scanner);
                    case 2 -> crudp.executar(scanner);
                  
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("Opcao invalida.");
                }

            } catch (Exception e) {
                System.out.println("Entrada invalida, tente novamente.");
                scanner.nextLine();
                opcao = -1;
            }

        } while (opcao != 0);
    }
}


