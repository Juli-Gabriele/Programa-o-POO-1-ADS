/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.CRUD;

import com.poo.jgr_controlefuncionario.BO.JGR_FuncionarioBo;
import com.poo.jgr_controlefuncionario.Models.JGR_funcionario;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CrudFun {

    JGR_FuncionarioBo bo = new JGR_FuncionarioBo();

    public void executar(Scanner scanner) {
        int opcao;
        do {
            System.out.println("=== MENU FUNCIONARIO ===");
            System.out.println("1 - Atualizar Funcionario");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1 -> {
                    System.out.print("Informe o ID do Funcionario: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("Informe o novo nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Informe o novo cargo: ");
                    String cargo = scanner.nextLine();

                    System.out.print("Informe o novo salario: ");
                    double salario = Double.parseDouble(scanner.nextLine());

                    JGR_funcionario f = new JGR_funcionario();
                    f.setId_func(id);
                    f.setNome(nome);
                    f.setCargo(cargo);
                    f.setSalario(salario);

                    boolean ok = bo.AtualizarFuncionario(f);
                    if (ok) {
                        System.out.println("Funcionario atualizado com sucesso!");
                    } else {
                        System.out.println("Nenhum funcionario encontrado com esse ID.");
                    }
                }
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
}

