/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.CRUD;

import com.poo.jgr_controlefuncionario.BO.JGR_DepartamentoBO;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CrudDEp {
    
JGR_DepartamentoBO bo = new JGR_DepartamentoBO();
     public void executar(Scanner scanner) {
   int opcao;


do {
            System.out.println("=== MENU VEICULO ===");
            System.out.println("1 - Atualizar Departamento Por Area:");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
             switch (opcao) {
            case 1 -> {
            System.out.println("Digite o nome dA AREA");
            scanner.nextLine();
            String nome = scanner.nextLine();
            bo.AtualizarDepArea(nome);
          
            
}
      
            case 0 ->
                    System.out.println("Voltando ao menu principal...");
                default ->
                    System.out.println("Opção invalida.");
            
             }
        } while (opcao != 0);
    
}
}

