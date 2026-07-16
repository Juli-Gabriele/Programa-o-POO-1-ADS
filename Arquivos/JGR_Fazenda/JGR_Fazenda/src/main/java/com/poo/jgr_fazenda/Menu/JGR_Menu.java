/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_fazenda.Menu;

import com.poo.jgr_fazenda.BO.JGR_FazendaBo;
import com.poo.jgr_fazenda.models.JGR_Fazendas;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_Menu {
  
     private Scanner leitor = new Scanner(System.in);
    private JGR_FazendaBo bo = new JGR_FazendaBo();

    public void exibir() {
        bo.carregar();
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== SISTEMA FAZENDA =====");
         
            System.out.println("1. Excluir");
            System.out.println("0. Sair");
            
            System.out.print("Escolha: ");
            try {
                opcao = Integer.parseInt(leitor.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
                continue;
            }
            switch (opcao) {
                case 1 -> excluir();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida!");
            }
        }
    }

    private void excluir() {
      System.out.print("Codigo do Fazenda: ");
    String codigo = leitor.nextLine();
    try {
        JGR_Fazendas f = bo.buscar(codigo);
        bo.excluir(codigo);
        System.out.println("Excluindo Fazenda" + f.getNome() + " Do Cnpj " + f.getCnpj() );
    } catch (IllegalArgumentException e) {
        System.out.println("Erro: " + e.getMessage());
    }
}
    }
    
