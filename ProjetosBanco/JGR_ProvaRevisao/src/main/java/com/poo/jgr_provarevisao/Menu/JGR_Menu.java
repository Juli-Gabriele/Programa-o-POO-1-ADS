/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_provarevisao.Menu;

import com.poo.jgr_provarevisao.BO.JGR_CooperativaBO;
import com.poo.jgr_provarevisao.Models.JGR_Carga;
import com.poo.jgr_provarevisao.Models.JGR_Silo;
import com.poo.jgr_provarevisao.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_Menu {
Connection conn;
    public JGR_Menu() {
          conn = new JGR_Conexao().conectar();
    }
    JGR_CooperativaBO bo = new JGR_CooperativaBO();
    
    
    public void exibir() throws SQLException {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = -1;

            while (opcao != 0) {
                System.out.println("\n=== SISTEMA DE SILOS ===");
                System.out.println("1. Registrar Entrada de Carga");
                System.out.println("2. Relatorio de Silos e Cargas");
                System.out.println("0. Sair");
                System.out.print("Escolha: ");

                try {
                    opcao = Integer.parseInt(scanner.nextLine());

                    if (opcao == 1) {
                        System.out.print("ID do Silo de destino: ");
                        int idSilo = Integer.parseInt(scanner.nextLine());
                        
                        System.out.print("Peso da Carga (toneladas): ");
                        double peso = Double.parseDouble(scanner.nextLine());
                        
                       // bo.receberNovaCarga(idSilo, peso);
                        System.out.println("Sucesso! Carga registrada e volume atualizado.");
                        
                    } else if (opcao == 2) {
                        List<JGR_Silo> silos = bo.gerarRelatorio();
                        System.out.println("\n--- RELATORIO GERAL ---");
                        for (JGR_Silo s : silos) {
                            System.out.printf("Silo ID %d: %s | Cap: %.2f | Ocupado: %.2f\n", 
                                              s.getId(), s.getDescricao(), s.getCapacidade_maxima(), s.getVolume_atual());
                           if (s.getCargas().isEmpty()) {
                               System.out.println("  -> Nenhuma carga registrada.");
                           } else {
                                for (JGR_Carga c : s.getCargas()) {
                                    System.out.printf("  -> Carga ID %d: %.2f ton (%s)\n", 
                                                      c.getId(), c.getPeso_toneladas(), c.getData_registro());
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Aviso: " + e.getMessage());
                }
            }
        }
    }
}
