/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.CRUD;

import com.poo.jgr_sistemaprodutoscategoria1n.BO.JGR_CategoriaBO;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Categoria;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUDcategoria {

    public void executar(Scanner scanner) {
     
        JGR_CategoriaBO bo = new JGR_CategoriaBO();

        int opcao;

        do {
            System.out.println("=== MENU VEICULO ===");
            System.out.println("1 - Listar Categoria:");
            System.out.println("2 -  Atualizar Categoria");
            System.out.println("3 - Listar Produtos por Categoria");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1 -> {
                    List<JGR_Categoria> lista = bo.ListarCategorias();
                    lista.forEach(c -> System.out.println(
                            c.getId_categoria() + " | " + c.getNome()
                            + " | " + c.getDescricao()));
                }

                case 2 -> {
                    System.out.println("Informe o id da Categoria");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Informe o novo Nome");
                    String nome = scanner.nextLine();
                    boolean ok = bo.AtualizarProduto(nome, id);

                    if (ok) {
                        System.out.println("Atualizado com sucesso");
                    } else {
                        System.out.println("Id não encontrado");
                    }

                }
                case 3 -> {
                    System.out.println("Informe o Nome da Categoria:");
                    String nome = scanner.nextLine();

                    List<JGR_Categoria> resultado = bo.ListagemCategoriaProdutos(nome);

                    for (JGR_Categoria cat : resultado) {
                        System.out.println("Categoria: " + cat.getNome());
                        System.out.println("Produtos:");
                        for (JGR_Produtos p : cat.getProdutos()) {
                            System.out.println("  - " + p.getNome() + " | R$ " + p.getNome() + "|" + p.getPreco());
                        }
                        System.out.println("-----------------------------");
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
