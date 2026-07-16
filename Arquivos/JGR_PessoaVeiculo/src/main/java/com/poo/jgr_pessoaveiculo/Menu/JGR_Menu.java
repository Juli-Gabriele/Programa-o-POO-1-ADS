package com.poo.jgr_pessoaveiculo.Menu;

import com.poo.jgr_pessoaveiculo.BO.JGR_PropBO;
import com.poo.jgr_pessoaveiculo.models.JGR_Fisica;
import com.poo.jgr_pessoaveiculo.models.JGR_Juridica;
import com.poo.jgr_pessoaveiculo.models.JGR_Proprietario;
import com.poo.jgr_pessoaveiculo.models.JGR_Veiculos;
import java.util.Scanner;

public class JGR_Menu {
    private Scanner leitor = new Scanner(System.in);
    private JGR_PropBO bo = new JGR_PropBO(); // Usando o BO

    public void exibir() {
        bo.carregar(); 
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== GESTAO DE FROTA =====");
            System.out.println("1. Editar Proprietario/Veiculos");
            System.out.println("2. Excluir Proprietario");
            System.out.println("0. Sair");
            
            System.out.print("Escolha: ");
            try {
                opcao = Integer.parseInt(leitor.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um numero valido.");
                continue;
            }

            switch (opcao) {
            
                case 1 -> menuEditar();
                case 2 -> excluir();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção invalida!");
            }
        }
    }

   

    private void menuEditar() {
        System.out.print("Digite o ID do Proprietario: ");
        String id = leitor.nextLine();

        JGR_Proprietario proprietario = bo.buscar(id);
        if (proprietario == null) {
            System.out.println("Proprietario não encontrado.");
            return;
        }

        // 1. Editar Nome
        System.out.println("Nome atual: " + proprietario.getNome());
        System.out.print("Novo nome (Enter para manter): ");
        String novoNome = leitor.nextLine();
        if (!novoNome.isEmpty()) {
            proprietario.setNome(novoNome);
        }
        
         if (proprietario instanceof JGR_Fisica pf) {
        System.out.println("CPF atual: " + pf.getCpf());
        System.out.print("Novo CPF (Enter para manter): ");
        String novoCpf = leitor.nextLine();
        if (!novoCpf.isEmpty()) {
            pf.setCpf(novoCpf);
        }

    } else if (proprietario instanceof JGR_Juridica pj) {
        System.out.println("CNPJ atual: " + pj.getCnpj());
        System.out.print("Novo CNPJ (Enter para manter): ");
        String novoCnpj = leitor.nextLine();
        if (!novoCnpj.isEmpty()) {
            pj.setCnpj(novoCnpj);
        }
    }

        // 2. Editar Veículos
        if (!proprietario.getVeiculo().isEmpty()) {
            for (int i = 0; i < proprietario.getVeiculo().size(); i++) {
                JGR_Veiculos vAtual = proprietario.getVeiculo().get(i);
                System.out.println("\nVeículo " + (i + 1) + ": " + vAtual.getModelo() + " [" + vAtual.getPlaca() + "]");
                System.out.print("Deseja editar este veículo? (S/N): ");

                if (leitor.nextLine().equalsIgnoreCase("S")) {
                    System.out.print("Nova Placa: ");
                    String placa = leitor.nextLine();
                    System.out.print("Novo Modelo: ");
                    String modelo = leitor.nextLine();
                    System.out.print("Novo Ano: ");
                    int ano = Integer.parseInt(leitor.nextLine());

                    // Substitui o veículo na lista pelo novo
                    proprietario.getVeiculo().set(i, new JGR_Veiculos(placa, modelo, ano));
                }
            }
        } else {
            System.out.println("Este proprietario não possui veículos.");
        }

        // 3. Salvar via BO (importante para as validações)
        try {
            bo.editar(proprietario);
            System.out.println("Dados atualizados com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    private void excluir() {
        System.out.print("ID do Proprietario para excluir: ");
        String id = leitor.nextLine();
        
        try {
            bo.buscar(id); 
            bo.excluir(id);
            System.out.println("Excluído com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
         
    }
}