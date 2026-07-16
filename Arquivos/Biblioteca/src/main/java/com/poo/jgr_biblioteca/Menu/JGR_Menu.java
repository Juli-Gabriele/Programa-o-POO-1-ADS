package com.poo.jgr_biblioteca.Menu;
import com.poo.jgr_biblioteca.BO.JGR_BO;
import com.poo.jgr_biblioteca.Models.JGR_Livro;
import com.poo.jgr_biblioteca.Models.JGR_LivroFisico;
import com.poo.jgr_biblioteca.Models.JGR_LivroDigital;
import com.poo.jgr_biblioteca.DAO.JGR_BibliotecaDAO;
import com.poo.jgr_biblioteca.Models.JGR_Bibliotecas;
import java.util.Scanner;

public class JGR_Menu {
    private Scanner leitor = new Scanner(System.in);
    private JGR_BO bo = new JGR_BO();

    public void exibir() {
        bo.carregar();
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE Bibliotecas =====");
            System.out.println("1. Editar");
            System.out.println("2. Listar");
            System.out.println("3. Excluir");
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
                case 2 -> listarTodos();
                case 3 -> excluir();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opcao invalida!");
            }
        }
    }

    private void menuEditar() {
        System.out.print("ID da Biblioteca: ");
        String id = leitor.nextLine();

        JGR_Bibliotecas biblioteca = bo.buscar(id);
        if (biblioteca == null) {
            System.out.println("Biblioteca nao encontrada.");
            return;
        }

        // Editar nome da biblioteca
        System.out.println("Biblioteca atual: " + biblioteca.getNome());
        System.out.print("Novo nome (Enter para manter): ");
        String novoNome = leitor.nextLine();
        if (!novoNome.isEmpty()) {
            biblioteca.setNome(novoNome);
        }

        // Editar primeiro livro
        if (!biblioteca.getLivro().isEmpty()) {
            for (int i = 0; i < biblioteca.getLivro().size(); i++) {
            JGR_Livro livroAtual = biblioteca.getLivro().get(i);
            System.out.println("\nLivro " + (i + 1) + ": " + livroAtual.toString());
            System.out.print("Deseja editar este livro? (S/N): ");

            if (leitor.nextLine().equalsIgnoreCase("S")) {
                System.out.print("Novo titulo: ");
                String titulo = leitor.nextLine();
                System.out.print("Novo autor: ");
                String autor = leitor.nextLine();
                System.out.print("Tipo (1-Fisico / 2-Digital): ");
                int tipo = Integer.parseInt(leitor.nextLine());

                JGR_Livro novoLivro;
                if (tipo == 1) {
                    System.out.print("Corredor: ");
                    String corredor = leitor.nextLine();
                    novoLivro = new JGR_LivroFisico(titulo, autor, corredor);
                } else {
                    System.out.print("Formato: ");
                    String formato = leitor.nextLine();
                    novoLivro = new JGR_LivroDigital(titulo, autor, formato);
                }

                biblioteca.getLivro().set(i, novoLivro);            }
          }
        } else {
            System.out.println("Nenhum livro cadastrado nessa biblioteca.");
        }

        bo.editar(biblioteca);
        System.out.println("Biblioteca atualizada com sucesso!");
    }

    private void listarTodos() {
        bo.ListarTodos();
    }
    
    private void excluir() {
        System.out.print("ID da Biblioteca: ");
        String id = leitor.nextLine();

         JGR_Bibliotecas biblioteca = bo.buscar(id);
        if (biblioteca == null) {
            System.out.println("Biblioteca nao encontrada.");
            return;
        }
       bo.excluir(id);
    }
}