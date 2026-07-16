/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.Menu;
import com.poo.prjtimes.TimeBo.TimeBo;
import com.poo.prjtimes.models.Atacante;
import com.poo.prjtimes.models.Goleiro;
import com.poo.prjtimes.models.Jogador;
import com.poo.prjtimes.models.Time;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;


/**
 *
 * @author julig
 */
public class Menu {
    
     private static Scanner scanner = new Scanner(System.in);
     private static TimeBo timeBo = new TimeBo();

    public static void mostrarMenu() {
        int opcao;
        do {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Salvar Time");
            System.out.println("2. Listar todas os Times e seus Jogadores");
            System.out.println("3. Consultar Time , Por Identificador");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> salvarTime();
                case 2 -> listarTimes();
                case 3 -> {
                    System.out.print("Digite o Identificador:");
                    String cpf = scanner.nextLine();
                    listarPessoas(cpf);
                }
                case 4 -> System.out.println("Saindo do programa...");
                default -> System.out.println("Opcao invalida. Tente novamente.");
            }
        } while (opcao != 4);

        scanner.close();
    }

    private static void salvarTime() {
        System.out.println("\n--- Cadastro de Times ---");
        Time time = new Time();
      

        System.out.print("Nome: ");
        time.setNome(scanner.nextLine());
        System.out.print("Identificador: ");
        time.setIdentificador(scanner.nextLine());

        String resposta;
        List<Jogador> jogador = new ArrayList<>();

        do {
            System.out.print("Deseja adicionar um Jogador  para " + time.getNome() + "? (s/n): ");
            resposta = scanner.nextLine().toLowerCase();
            if (resposta.equals("s")) {
                jogador.add(lerDadosJogadores());
            }
        } while (resposta.equals("s"));

        time.setListaJogador(jogador);
        timeBo.salvarTime(time);
    }

    private static Jogador lerDadosJogadores() {
        System.out.println("\n --- Cadastro de Jogadores ---");
    
        System.out.print("Nome: ");
        String nome = (scanner.nextLine());
        System.out.print("Data Nascimento: ");
        String data = (scanner.nextLine());
        System.out.println("Qual o tipo? (1) Goleiro  (2) Atacante: ");
        int tipo = scanner.nextInt();
        
        if(tipo == 1){
          
          Goleiro g = new Goleiro();
           g.setNome(nome);
            g.setData_nasci(data);
          System.out.print("Numero de Defesas: "); 
            g.setNro_def(scanner.nextInt());
           scanner.nextLine(); 
           return g;

        
    } else {

        Atacante at = new Atacante();
        at.setNome(nome);
        at.setData_nasci(data);
        System.out.print("Numero de Gols: ");
        at.setNro_gols(scanner.nextInt());
        scanner.nextLine(); // Limpa o buffer
        return at; // Retorna o objeto Atacante (que é um Jogador)
    }
}
        

    private static void listarTimes() {
        List<Time> time = timeBo.buscarTime();
        if (time!= null) {
            timeBo.mostrarDados(time);
        }
    }

    private static void listarPessoas(String identificador) {
        Time t = timeBo.buscarTime(identificador);
        if (t != null) {
            timeBo.mostrarDados(t);
        }
    }
    
}