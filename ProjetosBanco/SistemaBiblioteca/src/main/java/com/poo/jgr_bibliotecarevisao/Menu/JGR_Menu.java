/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_bibliotecarevisao.Menu;

import com.poo.jgr_bibliotecarevisao.BO.JGR_bibliotecaBO;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Emprestimo;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_Menu {

    JGR_bibliotecaBO bo = new JGR_bibliotecaBO();

    public void iniciar() {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = -1;

            while (opcao != 0) {
                System.out.println("\n--- Biblioteca ---");
                System.out.println("1. Listar Emprestimo Pelo Email");
                System.out.println("2 Deletar Aluno Inativo");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opcao: ");

                try {
                    opcao = Integer.parseInt(scanner.nextLine());

                    if (opcao == 1) {
                        executarFluxo(scanner);
                    } else if (opcao == 2){
                        
                       DeletarAluno(); 
                    }else if (opcao != 0) {
                        System.out.println("Opcao invalida.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Digite um numero valido.");
                }
            }
            System.out.println("Sistema encerrado.");
        }
    }

    private void executarFluxo(Scanner scanner) {
        try {
            System.out.print("Informe o email do Aluno : ");
            String email = scanner.nextLine();
            List<JGR_Emprestimo> emprestimo = bo.listarEmprestimoPeloID(bo.ListarAluno(email).getId());
            emprestimo.forEach(e -> System.out.println(e.getId() + "|" + e.getStatus() + "|"));
            System.out.println("DESEJA EFETUAR EMPRESTIMO [s/n]");
            String ler = scanner.nextLine();

            if (ler.equals("s")) {
                
                System.out.println("Digite o status do EmpresTimo:");
                String status = scanner.nextLine();
                System.out.println("Informe o Id do livro");
                int id = scanner.nextInt();
                System.out.println("Informe a quantidade desejada");
                int qts = scanner.nextInt();
                scanner.nextLine();
                bo.registrarEmprestimo(email,status, id, qts);
                System.out.println("Inserido com sucesso");
            } else {
                return;

            }
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
    }
        
        public void DeletarAluno () { 
              try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Deseja Deletar um Aluno: [s/n]");
            String opcao = scanner.nextLine();
            if (opcao.equals("s")) {
                System.out.println("Digite o email  do Aluno");
                String email = scanner.nextLine();
                bo.DeletarAlunoInativo(email);

            } else {
                return;

            }
              } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        


    }
}
