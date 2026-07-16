/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.gerenciamentoveiculos.Menu;

import com.poo.gerenciamentoveiculos.BO.VeiculoBO;
import com.poo.gerenciamentoveiculos.models.Veiculo;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class Menu {
    
   
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        VeiculoBO bo = new VeiculoBO();
        int opcao;

        do {
            System.out.println("\n===== GERENCIAMENTO DE VEiCULOS =====");
            System.out.println("1 - Cadastrar Veiculo");
            System.out.println("2 - Listar Veiculos");
            System.out.println("3 - Buscar Veiculo por Placa");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    try {
                        Veiculo v = new Veiculo();

                        System.out.print("Placa (ex: ABC-1234 ou ABC1D23): ");
                        v.setPlaca(sc.nextLine().toUpperCase().trim());

                        System.out.print("Marca: ");
                        v.setMarca(sc.nextLine());

                        System.out.print("Modelo: ");
                        v.setModelo(sc.nextLine());

                        System.out.print("Ano: ");
                        v.setAno(sc.nextInt());
                        sc.nextLine();

                        bo.salvar(v);
                        System.out.println("✔ Veículo cadastrado com sucesso!");

                    } catch (IllegalArgumentException e) {
                        System.out.println("✘ Erro: " + e.getMessage());
                    }
                    break;

                case 2:
                    List<Veiculo> lista = bo.getVeiculos();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum veículo cadastrado.");
                    } else {
                        System.out.println("\n--- Veículos Cadastrados ---");
                        for (Veiculo veiculo : lista) {
                            System.out.println(
                                "Placa: "  + veiculo.getPlaca()  +
                                " | Marca: "  + veiculo.getMarca()  +
                                " | Modelo: " + veiculo.getModelo() +
                                " | Ano: "    + veiculo.getAno()
                            );
                        }
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Digite a placa: ");
                        String placa = sc.nextLine().toUpperCase().trim();

                        Veiculo encontrado = bo.buscarVeiculoPlaca(placa);
                        if (encontrado != null) {
                            System.out.println("\n--- Veículo Encontrado ---");
                            System.out.println(
                                "Placa: "  + encontrado.getPlaca()  +
                                " | Marca: "  + encontrado.getMarca()  +
                                " | Modelo: " + encontrado.getModelo() +
                                " | Ano: "    + encontrado.getAno()
                            );
                        } else {
                            System.out.println("Veículo não encontrado.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("✘ Erro: " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
    

