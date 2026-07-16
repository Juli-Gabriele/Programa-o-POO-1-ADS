package com.poo.prjclinicaveterinaria.Menu;

import com.poo.prjclinicaveterinaria.Util.ManterDados;
import com.poo.prjclinicaveterinaria.models.Animal;
import com.poo.prjclinicaveterinaria.models.Cliente;
import com.poo.prjclinicaveterinaria.models.Veterinario;
import com.poo.prjclinicaveterinaria.Clinica;
import java.util.Scanner;

public class Menu {

    private Clinica clinica = new Clinica();
    private Scanner sc = new Scanner(System.in);
    private ManterDados md = new ManterDados();

    public void exibirMenu() {
        // Tenta carregar os dados logo que o sistema abre
        clinica.setCliente(md.carregarTudo());

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n--- SISTEMA CLINICA VETERINARIA ---");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Cadastrar Animal para Cliente");
            System.out.println("3. Listar Clientes e seus Pets");
            System.out.println("4. Salvar Dados em Arquivo (TXT)");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    System.out.println("\n-- Novo Cliente --");
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpf = sc.nextLine();
                    System.out.print("Endereco: ");
                    String endereco = sc.nextLine();
                    System.out.print("Data do Cadastro: ");
                    String data = sc.nextLine();

                    Cliente novoCliente = new Cliente(nome, cpf, endereco, data);
                    clinica.adicionarCliente(novoCliente);
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.print("\nDigite o CPF do dono: ");
                    String cpfBusca = sc.nextLine();

                    // Usando o método que você criou na classe Clinica
                    Cliente dono = clinica.buscarClientePorCpf(cpfBusca);

                    if (dono != null) {
                        System.out.print("Nome do Pet: ");
                        String nomePet = sc.nextLine();
                        System.out.print("Espécie: ");
                        String especie = sc.nextLine();
                        System.out.print("Idade: ");
                        int idade = sc.nextInt();

                        System.out.println("Selecione o Veterinario:");
                        for (int i = 0; i < clinica.getVeterinario().size(); i++) {
                            System.out.println(i + " - " + clinica.getVeterinario().get(i).getNome() + " Especializado em - "
                                    + clinica.getVeterinario().get(i).getEspecialidade());
                        }
                        int escolha = sc.nextInt();

                        if (escolha >= 0 && escolha < clinica.getVeterinario().size()) {
                            Veterinario v = clinica.getVeterinario().get(escolha);
                            Animal novoAnimal = new Animal(nomePet, especie, idade, v);

                            // Adiciona o animal à lista do cliente encontrado
                            dono.adicionarAnimal(novoAnimal);
                            System.out.println("Animal vinculado ao cliente " + dono.getNome());
                        } else {
                            System.out.println("Opcao de veterinario invalida!");
                        }
                    } else {
                        System.out.println("CPF não encontrado no sistema!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- RELATORIO GERAL ---");
                    if (clinica.getCliente().isEmpty()) {
                        System.out.println("Nenhum cliente cadastrado.");
                    } else {
                        for (Cliente c : clinica.getCliente()) {
                            System.out.println("\n[Dono]: " + c.getNome() + " | CPF: " + c.getCpf());
                            for (Animal a : c.getAnimais()) {
                                String nomeVet = (a.getVeterinario() != null) ? a.getVeterinario().getNome() : "Não definido";
                                System.out.println("Pet de Nome : " + a.getNome() + " Especie : (" + a.getEspecie() + ") |Alocado ao Veterinario: " + nomeVet);
                            }
                        }
                    }
                    break;

                case 4:
                    System.out.println("Salvando dados...");
                    md.salvarTudo(clinica.getCliente());
                    break;

                case 5:
                    System.out.println("Saindo... Ate logo!");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }
        }
    }
}