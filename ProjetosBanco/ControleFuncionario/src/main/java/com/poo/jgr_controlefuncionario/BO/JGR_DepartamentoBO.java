/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.BO;

import com.poo.jgr_controlefuncionario.DAO.JGR_AreaDAO;
import com.poo.jgr_controlefuncionario.DAO.JGR_DepartamentoDAO;
import com.poo.jgr_controlefuncionario.Models.JGR_Area;
import com.poo.jgr_controlefuncionario.Models.JGR_Departamento;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_DepartamentoBO {
    JGR_DepartamentoDAO  dao = new JGR_DepartamentoDAO();
    JGR_AreaDAO aDao = new JGR_AreaDAO();
    Scanner sc =  new Scanner(System.in);
    
    public void AtualizarDepArea(String nome){
        
        System.out.println("Digite o id da Area:");
        int id = sc.nextInt();
        sc.nextLine();
        List<JGR_Area> resultado = aDao.ListarAreaFuncionario(nome);
        
        for(JGR_Area a : resultado){
            System.out.println("Area:"  + a.getNome());
            for(JGR_Departamento d : a.getDepto()){
                System.out.println("ID :" + d.getId_depto() + d.getNome() + "|" + "Andar" +
                 d.getAndar());
            }
        }
            
            System.out.println("Informe o id do departamento");
            int id_depto = sc.nextInt();
            sc.nextLine();
            System.out.println("Informe o novo Nome:");
            String nomeDepto = sc.nextLine();
            
            dao.atualizarDepartamento(nomeDepto,id_depto);
    
        System.out.println("Atualizado: ");
        
        for(JGR_Area a : resultado){
            System.out.println("Area:"  + a.getNome());
            for(JGR_Departamento d : a.getDepto()){
                System.out.println("ID :" + d.getId_depto() + d.getNome() + "|" + "Andar" +
                 d.getAndar());
            }
            
}
        
    }
}
   
    

