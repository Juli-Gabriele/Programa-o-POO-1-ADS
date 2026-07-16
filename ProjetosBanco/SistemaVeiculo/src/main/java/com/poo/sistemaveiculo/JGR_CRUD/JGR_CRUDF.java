/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.JGR_CRUD;

import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUDF {
    
    
    public static void executar(Scanner scanner) {
        int opcao;

        do {
            System.out.println("=== SISTEMA DE MANUTENCAO DE VEICULOS ===");
            System.out.println("1 - Gerenciar VeIculos");
            System.out.println("2 - Gerenciar Pecas");
            System.out.println("3 - Vincular/Desvincular Pecas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> JGR_CRUD_Veiculo.executar(scanner);
                    case 2 -> JGR_CRUD_Peca.executar(scanner);
                    case 3 -> JGR_CRUD_VeiculoPeca.executar(scanner);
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

