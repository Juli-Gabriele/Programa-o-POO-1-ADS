/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.CRUD;

import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUDFinal {
        JGR_CRUDarea  cArea=  new JGR_CRUDarea();
        JGR_CrudDEp  cDepto =  new JGR_CrudDEp();
        JGR_CrudFun cfun = new JGR_CrudFun();

        public  void executar(Scanner scanner) {
        int opcao;
       
        do {
            System.out.println("=== SISTEMA DE MANUTENCAO DE FUNCIONARIOS ===");
            System.out.println("1 - Gerenciar AREAS");
            System.out.println("2 - Gerenciar DEPARTAMENTOS");
            System.out.println("3 - Gerenciar FUNCIONARIOS");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> cArea.executar(scanner);
                    case 2 -> cDepto.executar(scanner);
                    case 3 -> cfun.executar(scanner);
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
