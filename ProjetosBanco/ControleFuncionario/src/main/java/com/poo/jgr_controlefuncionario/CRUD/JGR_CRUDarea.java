/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.CRUD;

import com.poo.jgr_controlefuncionario.BO.JGR_AreaBO;
import com.poo.jgr_controlefuncionario.Models.JGR_Area;
import com.poo.jgr_controlefuncionario.Models.JGR_Departamento;
import com.poo.jgr_controlefuncionario.Models.JGR_funcionario;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_CRUDarea {

    
    JGR_AreaBO bo = new JGR_AreaBO();
    
    
    public void executar(Scanner scanner) {
   
 
    int opcao;


do {
            System.out.println("=== MENU VEICULO ===");
            System.out.println("1 - Listar Area:");
            System.out.println("2 - Listar Funcionario Por Area");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> {
                    List<JGR_Area> lista = bo.ListarAreas();
                    lista.forEach(a -> System.out.println(
                            a.getNome()+ " | " + a.getResponsavel()));
                            
                }
                case 2 -> {
                    System.out.println("Digite o nome da Area");
                     String nome = scanner.nextLine();
                     List<JGR_Area> resultado = bo.ListarAreaFuncionario(nome);
    
          for(JGR_Area a : resultado){
              System.out.println("Area:"  + a.getNome());
                    for(JGR_Departamento d : a.getDepto()){
                        System.out.println("ID :" + d.getId_depto() + d.getNome() + "|" + "Andar" +
                        d.getAndar());
                             for (JGR_funcionario func : d.getFuncionario()) {
                                 System.out.println(" ID: " + func.getId_func()
                                  + " | " + func.getNome() 
                                   + " | R$ " + func.getSalario());
                         }
            }
            }
            }
                 case 0 ->
                    System.out.println("Voltando ao menu principal...");
                default ->
                    System.out.println("Opção invalida.");
            }

        } while (opcao != 0);
    

}
}
