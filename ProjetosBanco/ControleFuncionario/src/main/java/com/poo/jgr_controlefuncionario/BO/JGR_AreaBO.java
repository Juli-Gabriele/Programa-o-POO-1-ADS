/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.BO;

import com.poo.jgr_controlefuncionario.DAO.JGR_AreaDAO;
import com.poo.jgr_controlefuncionario.Models.JGR_Area;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_AreaBO {
     JGR_AreaDAO dao = new  JGR_AreaDAO();
    
     public List<JGR_Area> ListarAreas() {
         return dao.ListarAreas();
         
     }
     
       public List<JGR_Area> ListarAreaFuncionario(String nome) {
           return dao.ListarAreaFuncionario(nome);
           
       }
}
