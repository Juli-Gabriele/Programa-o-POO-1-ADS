/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.CRUD;

import com.poo.jgr_sistemacliente.BO.JGR_ClienteBO;
import com.poo.jgr_sistemacliente.Models.JGR_Cliente;
import com.poo.jgr_sistemacliente.Models.JGR_Endereco;
import com.poo.jgr_sistemacliente.Models.JGR_Telefone;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUDCliente {

    JGR_ClienteBO bo = new JGR_ClienteBO();

    public void executar(Scanner scanner) {

        int opcao;

        do {
            System.out.println("=== MENU CLIENTE ===");
            System.out.println("1 - Listar Todos os Cliente e seus Dados");
            System.out.println("2 - Listar Cliente pelo ID");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {

                    List<JGR_Cliente> clientes = bo.listarTudoCompleto();

                    for (JGR_Cliente c : clientes) {

                        System.out.println("ID: " + c.getId_cliente());
                        System.out.println("Nome: " + c.getNome());
                        System.out.println("CPF: " + c.getCpf());
                        System.out.println("Email: " + c.getEmail());

                        System.out.println("\nEndereços:");

                        for (JGR_Endereco e : c.getEndereco()) {
                            System.out.println(
                                    e.getLogradouro() + " - "
                                    + e.getCidade() + "/"
                                    + e.getEstado()
                            );
                        }

                        System.out.println("\nTelefones:");

                        for (JGR_Telefone t : c.getTelefone()) {
                            System.out.println(
                                    t.getNumero() + " ("
                                    + t.getOperadora() + ")"
                            );
                        }

                    }

                }

                case 2 -> {
                    System.out.print("Digite o ID do cliente: ");
                    int id = scanner.nextInt();

                    JGR_Cliente cliente = bo.ListarCliente(id);

                    if (cliente != null) {

                        System.out.println("Nome: " + cliente.getNome());
                        System.out.println("CPF: " + cliente.getCpf());
                        System.out.println("Email: " + cliente.getEmail());

                        System.out.println("\nEndereços:");

                        for (JGR_Endereco e : cliente.getEndereco()) {
                            System.out.println(e.getLogradouro());
                        }

                        System.out.println("\nTelefones:");

                        for (JGR_Telefone t : cliente.getTelefone()) {
                            System.out.println(t.getNumero());
                        }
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
