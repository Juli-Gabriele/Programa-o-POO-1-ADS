/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.BO;

import com.poo.jgr_controlefuncionario.DAO.JGR_funcionarioDAO;
import com.poo.jgr_controlefuncionario.Models.JGR_funcionario;

/**
 *
 * @author julig
 */
public class JGR_FuncionarioBo {
    
    JGR_funcionarioDAO dao =  new JGR_funcionarioDAO();
    
     public boolean AtualizarFuncionario(JGR_funcionario f){
         
         return dao.AtualizarFuncionario(f);
     }
}
