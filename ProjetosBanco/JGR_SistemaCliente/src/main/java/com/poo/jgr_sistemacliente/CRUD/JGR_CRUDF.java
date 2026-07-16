/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.CRUD;

import com.poo.jgr_sistemacliente.BO.JGR_ClienteBO;
import com.poo.jgr_sistemacliente.DAO.JGR_TelefoneDao;
import com.poo.jgr_sistemacliente.Models.JGR_Cliente;
import com.poo.jgr_sistemacliente.Models.JGR_Endereco;
import com.poo.jgr_sistemacliente.Models.JGR_Telefone;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUDF {
    
    JGR_CRUDCliente cCliente = new JGR_CRUDCliente();
    JGR_ClienteBO bo = new JGR_ClienteBO();
    
    JGR_TelefoneDao tDao = new JGR_TelefoneDao();
    Scanner scanner = new Scanner(System.in);
    
    public void executar(Scanner scanner) {
        
        int opcao;
        
        do {
            System.out.println("=== SISTEMA DE Clientes ===");
            System.out.println("1 - Gerenciar Clientes");
            System.out.println("2 - Ataulizar Telefone e Listagem ");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcao) {
                    case 1 ->
                        cCliente.executar(scanner);
                    case 2 -> {
                        System.out.print("Digite o ID do telefone: ");
                        int idTelefone = scanner.nextInt();
                        scanner.nextLine();
                        
                        int idCliente = tDao.buscarIdClientePorTelefone(idTelefone);
                        
                        if (idCliente == -1) {
                            System.out.println("Telefone não encontrado!");
                            return;
                        }

// EXIBIR ANTES
                        System.out.println("\n=== DADOS ANTES DA ALTERAÇÃO ===");
                        
                        JGR_Cliente cliente = bo.ListarCliente(idCliente);
                        
                        imprimirCliente(cliente);
                        
                        System.out.print("\nNovo número: ");
                        String novoNumero = scanner.nextLine();

// ATUALIZA
                        tDao.atualizarNumeroTelefone(idTelefone, novoNumero);

// EXIBIR DEPOIS
                        System.out.println("\n=== DADOS APÓS A ALTERAÇÃO ===");
                        
                        JGR_Cliente depois = bo.BuscarCliente(idCliente);
                        
                        imprimirCliente(cliente);
                    }
                    case 0 ->
                        System.out.println("Encerrando o sistema...");
                    default ->
                        System.out.println("Opcao invalida.");
                }
                
            } catch (Exception e) {
                 e.printStackTrace();
              //  System.out.println("Entrada invalida, tente novamente.");
                scanner.nextLine();
                opcao = -1;
            }
            
        } while (opcao != 0);
        
    }
    
    public void imprimirCliente(JGR_Cliente c) {
        
        System.out.println("ID: " + c.getId_cliente());
        System.out.println("Nome: " + c.getNome());
        System.out.println("CPF: " + c.getCpf());
        System.out.println("Email: " + c.getEmail());
        
        System.out.println("\nENDEREÇOS:");
        
        for (JGR_Endereco e : c.getEndereco()) {
            System.out.println(
                    e.getId_endereco() + " - "
                    + e.getLogradouro() + " - "
                    + e.getCidade() + "/"
                    + e.getEstado()
            );
        }
        
        System.out.println("\nTELEFONES:");
        
        for (JGR_Telefone t : c.getTelefone()) {
            System.out.println(
                    t.getId_telefone() + " - "
                    + t.getNumero() + " - "
                    + t.getOperadora()
            );
        }
    }
    
}
