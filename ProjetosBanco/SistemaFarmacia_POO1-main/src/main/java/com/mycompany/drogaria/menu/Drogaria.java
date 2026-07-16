/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.drogaria.menu;

/**
 *
 * @author GHOST
 */
import com.mycompany.drogaria.models.Farmacia;
import com.mycompany.drogaria.models.Cosmetico;
import com.mycompany.drogaria.models.Medicamento;
import com.mycompany.drogaria.ControleDados.FarmaciaDAO;
import java.util.Scanner;

public class Drogaria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Farmacia farmacia = null;
        FarmaciaDAO dao = new FarmaciaDAO();

        int opcao;

        do {
            System.out.println("\n===== DROGARIA =====");
            System.out.println("1 - Cadastrar Farmácia (Ao cadastrar você apaga tudo já escrito anteriormente)");
            System.out.println("2 - Adicionar Produtos");
            System.out.println("3 - Exibir Produtos");
            System.out.println("4 - Salvar em Arquivo");
            System.out.println("5 - Carregar do Arquivo");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpa buffer

            switch (opcao) {

                case 1:
                    System.out.print("Nome da Farmácia: ");
                    String nome = sc.nextLine();

                    System.out.print("CNPJ: ");
                    String cnpj = sc.nextLine();

                    farmacia = new Farmacia(nome, cnpj);
                    System.out.println("✔ Farmácia criada.");
                    break;

                case 2:
                    if (farmacia == null) {
                        System.out.println("⚠ Cadastre a farmácia primeiro.");
                        break;
                    }

                    System.out.print("Quantos produtos deseja adicionar? ");
                    int qtd = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < qtd; i++) {

                        System.out.print("\n1 - Medicamento | 2 - Cosmético\nProduto tipo: ");
                        int tipo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nome: ");
                        String n = sc.nextLine();

                        System.out.print("Preço: ");
                        double preco = sc.nextDouble();

                        System.out.print("Código: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Validade: ");
                        String validade = sc.nextLine();

                        if (tipo == 1) {

                            System.out.print("Controlado (true/false): ");
                            boolean controlado = sc.nextBoolean();
                            sc.nextLine();

                            System.out.print("Tarja: ");
                            String tarja = sc.nextLine();

                            farmacia.adicionarProduto(
                                    new Medicamento(n, preco, codigo, validade, controlado, tarja)
                            );

                        } else {

                            System.out.print("Marca: ");
                            String marca = sc.nextLine();

                            System.out.print("Tipo: ");
                            String tipoC = sc.nextLine();

                            System.out.print("Categoria: ");
                            String categoria = sc.nextLine();

                            farmacia.adicionarProduto(
                                    new Cosmetico(n, preco, codigo, marca, validade, tipoC, categoria)
                            );
                        }
                    }

                    System.out.println("✔ Produtos adicionados.");
                    break;

                case 3:
                    if (farmacia != null) {
                        farmacia.listarProdutos();
                    } else {
                        System.out.println("⚠ Nenhuma farmácia carregada.");
                    }
                    break;

                case 4:
                    if (farmacia != null) {
                        dao.farm = farmacia;
                        dao.salvarEmArquivo();
                        System.out.println("✔ Salvo no arquivo.");
                    } else {
                        System.out.println("⚠ Nada para salvar.");
                    }
                    break;

                case 5:
                    farmacia = dao.BuscarEmArquivo();
                    if (farmacia != null) {
                        System.out.println("✔ Dados carregados do arquivo.");
                    } else {
                        System.out.println("⚠ Falha ao carregar.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("⚠ Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
