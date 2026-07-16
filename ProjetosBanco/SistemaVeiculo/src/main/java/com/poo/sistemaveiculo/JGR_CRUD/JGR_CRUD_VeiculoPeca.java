/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.JGR_CRUD;

import com.poo.sistemaveiculo.BO.JGR_VeiculoBO;
import com.poo.sistemaveiculo.BO.JGR_VeiculoPecaBO;
import com.poo.sistemaveiculo.Models.JGR_Peca;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUD_VeiculoPeca {
   

    public static void executar(Scanner scanner) {
        JGR_VeiculoPecaBO bo = new JGR_VeiculoPecaBO(); 

        int opcao;
        do {
            System.out.println("=== MENU VEICULO/PEÇA ===");
            System.out.println("1 - Vincular Peca a Veiculo");
            System.out.println("2 - Listar Pecas por Veiculo");
            System.out.println("3 - Desvincular Peca de Veiculo");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> {
                        System.out.print("ID do veiculo: ");
                        int idV = scanner.nextInt();
                        System.out.print("ID da peca: ");
                        int idP = scanner.nextInt();
                        scanner.nextLine();

                        boolean ok = bo.Vincular(idV, idP);
                        if (ok) System.out.println("Vinculado com sucesso!");
                        else    System.out.println("ID do veiculo ou peca nao encontrado.");
                    }
                    case 2 -> {
                        System.out.print("Informe a placa do veiculo: ");
                        String placa = scanner.nextLine();

                        List<JGR_Peca> pecas = bo.listarPecasPorVeiculo(placa);

                        if (pecas.isEmpty()) {
                            System.out.println("Nenhuma peca encontrada para esse veiculo.");
                        } else {
                            System.out.println("=== Pecas do Veiculo ===");
                            pecas.forEach(p -> System.out.println(
                                p.getId_peca() + " | " + p.getNome() +
                                " | " + p.getFabricante() +
                                " | R$ " + p.getValor()));
                        }
                    }
                    case 3 -> {
                        System.out.print("ID do veiculo: ");
                        int idV = scanner.nextInt();
                        System.out.print("ID da peca a desvincular: ");
                        int idP = scanner.nextInt();
                        scanner.nextLine();

                        boolean ok = bo.Desvincular(idV, idP);
                        if (ok) System.out.println("Desvinculado com sucesso!");
                        else    System.out.println("Vinculo nao encontrado.");
                    }
                    case 0 -> System.out.println("Voltando ao menu principal...");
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