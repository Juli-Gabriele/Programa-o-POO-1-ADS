/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.Menu;

import com.poo.jgr_sistemadeacademia.BO.JGR_AcademiaBO;
import com.poo.jgr_sistemadeacademia.Models.JGR_Academia;
import com.poo.jgr_sistemadeacademia.Models.JGR_AcademiaOn;
import com.poo.jgr_sistemadeacademia.Models.JGR_AcademiaPr;
import com.poo.jgr_sistemadeacademia.Models.JGR_Modalidade;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_AcademiaMenu {
    
    private Scanner leitor = new Scanner(System.in);
    private JGR_AcademiaBO bo = new  JGR_AcademiaBO();

    public void exibir() {
        bo.carregar();
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE Bibliotecas =====");
            System.out.println("1. Editar");
            ///System.out.println("2. Listar");
           // System.out.println("3. Excluir");
            System.out.println("0. Sair");
            
            System.out.print("Escolha: ");
            try {
                opcao = Integer.parseInt(leitor.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
                continue;
            }
            switch (opcao) {
                case 1 -> menuEditar();
                //case 2 -> listarTodos();
              //  case 3 -> excluir();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida!");
            }
        }
    }

    private void menuEditar() {
         System.out.print("CODIGO DA ACADEMIA: ");
        String cod = leitor.nextLine();

        JGR_Academia academia = bo.buscar(cod);
        if (academia == null) {
            System.out.println("Academia nao encontrada.");
            return;
        }

        // Editar nome da academia
        System.out.println("Aacdemia atual: " + academia.getNome());
        System.out.print("Novo nome (Enter para manter): ");
        String novoNome = leitor.nextLine();
        if (!novoNome.isEmpty()) {
            academia.setNome(novoNome);
        }
         if (!academia.getModa().isEmpty()) {
            for (int i = 0; i < academia.getModa().size(); i++) {
           JGR_Modalidade modalidadeAtual = academia.getModa().get(i);
            System.out.println("\nLivro " + (i + 1) + ": " + modalidadeAtual.toString());
            System.out.print("Deseja editar este Modalidade? (S/N): ");

            if (leitor.nextLine().equalsIgnoreCase("S")) {
                System.out.print("Novo nome: ");
                String nome = leitor.nextLine();
                System.out.print("Novo  instrutor: ");
                String instrutor = leitor.nextLine();
                System.out.print("Tipo (1-Presencial / 2-Online): ");
                int tipo = Integer.parseInt(leitor.nextLine());

               JGR_Modalidade novaModalidade;
                if (tipo == 1) {
                    System.out.print("Sala: ");
                    String sala = leitor.nextLine();
                    novaModalidade = new JGR_AcademiaPr(nome, instrutor, sala);
                } else {
                    System.out.print("Plataforma: ");
                    String plataforma = leitor.nextLine();
                    novaModalidade = new JGR_AcademiaOn(nome, instrutor, plataforma);
                }

                academia.getModa().set(i, novaModalidade);            }
          }
        } else {
            System.out.println("Nenhum modalidade cadastrado nessa academia.");
        }

        bo.editar(academia);
        System.out.println("Academia atualizada com sucesso!");
    }
    }
    

