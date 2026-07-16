package com.poo.prj_jgr_clientepedido;

import java.util.Scanner;

public class JGR_Menu {
    private Scanner leitor = new Scanner(System.in);
    private JGR_ClienteDao dao = new JGR_ClienteDao();

    public void exibir() {
        dao.carregarParaMemoria();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE Clientess =====");
            System.out.println("1. Editar Cliente");
            System.out.println("2. Listar todos");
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
                case 2 -> dao.exibirTodos();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida!");
            }
        }
    }

    private void menuEditar() {
        System.out.print("ID do cliente: ");
        String id = leitor.nextLine();

        JGR_Cliente cliente = dao.buscarPorId(id);
        if (cliente == null) {
            System.out.println("Cliente nao encontrado.");
            return;
        }

        System.out.println("Cliente: " + cliente.getNome());
        System.out.print("Novo nome (Enter para manter): ");
        String novoNome = leitor.nextLine();

        JGR_Cliente editado = new JGR_Cliente(id, novoNome.isEmpty() ? cliente.getNome() : novoNome);
        editado.setPedidos(cliente.getPedidos());

        System.out.print("Adicionar pedido? (S/N): ");
        if (leitor.nextLine().equalsIgnoreCase("S")) {
            System.out.print("ID do pedido: ");
            String idPed = leitor.nextLine();
            System.out.print("Valor: ");
            double valor = Double.parseDouble(leitor.nextLine());
            System.out.print("Tipo (1-Online / 2-Presencial): ");
            int tipo = Integer.parseInt(leitor.nextLine());

            if (tipo == 1) {
                System.out.print("Taxa de entrega: ");
                double taxa = Double.parseDouble(leitor.nextLine());
                editado.getPedidos().add(new JGR_PedidoOnline(idPed, valor, taxa));
            } else {
                System.out.print("Atendente: ");
                String atendente = leitor.nextLine();
                editado.getPedidos().add(new JGR_PedidoPresencial(idPed, valor, atendente));
            }
        }

        dao.editar(editado);
        System.out.println("Cliente atualizado com sucesso!");
    }
}