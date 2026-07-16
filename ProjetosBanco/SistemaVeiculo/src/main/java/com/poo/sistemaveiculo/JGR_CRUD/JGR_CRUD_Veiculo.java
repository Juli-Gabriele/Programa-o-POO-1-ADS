/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.JGR_CRUD;

import com.poo.sistemaveiculo.BO.JGR_VeiculoBO;
import com.poo.sistemaveiculo.Models.JGR_Veiculo;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUD_Veiculo {

    public static void executar(Scanner scanner) {
        JGR_VeiculoBO bo = new JGR_VeiculoBO();

        int opcao;

        do {
            System.out.println("=== MENU VEICULO ===");
            System.out.println("1 - Cadastrar Veiculo:");
            System.out.println("2 - Listar Veiculos");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Buscar pela Placa");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    JGR_Veiculo v = new JGR_Veiculo();
                    System.out.print("Placa: ");
                    v.setPlaca(scanner.nextLine());
                    System.out.print("Marca: ");
                    v.setMarca(scanner.nextLine());
                    System.out.print("Modelo: ");
                    v.setModelo(scanner.nextLine()); // 
                    bo.salvar(v);
                    System.out.println("Veiculo cadastrado com sucesso!");
                }
                case 2 -> {
                    List<JGR_Veiculo> lista = bo.ListarVeiculos();
                    lista.forEach(v -> System.out.println(
                            v.getId_veiculo() + " | " + v.getPlaca()
                            + " | " + v.getMarca() + " | " + v.getModelo()));
                }

                case 3 -> {
                    bo.ListarVeiculos().forEach(v
                    -> System.out.println(v.getId_veiculo() + " | " + v.getPlaca()));
                    System.out.print("ID do veículo a atualizar: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    // 2. usuário digita os novos dados
                    JGR_Veiculo v = new JGR_Veiculo();
                    v.setId_veiculo(id);
                    System.out.print("Nova placa: ");
                    v.setPlaca(scanner.nextLine());
                    System.out.print("Nova marca: ");
                    v.setMarca(scanner.nextLine());
                    System.out.print("Novo modelo: ");
                    v.setModelo(scanner.nextLine());

                    boolean ok = bo.Atualizar(v);
                    if (ok) {
                        System.out.println("Atualizado com sucesso!");
                    } else {
                        System.out.println("ID não encontrado.");
                    }
                }
                case 4 -> {
                    System.out.print("Informe a Placa: ");
                    String placa = scanner.nextLine(); // já lê a placa, não precisa de outro nextLine

                    JGR_Veiculo v = bo.BuscarPlaca(placa);

                    if (v != null) {
                        System.out.println("=== Veiculo Encontrado ===");
                        System.out.println("ID: " + v.getId_veiculo());
                        System.out.println("Placa: " + v.getPlaca());
                        System.out.println("Marca: " + v.getMarca());
                        System.out.println("Modelo: " + v.getModelo());
                    } else {
                        System.out.println("Veiculo com placa " + placa + " não encontrado.");
                    }
                }

                case 0 ->
                    System.out.println("Voltando ao menu principal...");
                default ->
                    System.out.println("Opção invalida.");
            }

        } while (opcao != 0);
    }

}
