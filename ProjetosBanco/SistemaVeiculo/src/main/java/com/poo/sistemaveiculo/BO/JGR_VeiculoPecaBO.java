/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.BO;

import com.poo.sistemaveiculo.DAO.JGR_VeiculoPecaDAO;
import com.poo.sistemaveiculo.Models.JGR_Peca;
import com.poo.sistemaveiculo.Models.JGR_VeiculoPeca;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_VeiculoPecaBO {
    
    JGR_VeiculoPecaDAO DAO = new JGR_VeiculoPecaDAO();
    

     public boolean Vincular(int id_veiculo, int id_peca) {
         return DAO.Vincular(id_veiculo, id_peca);
         
     }
      public List<JGR_Peca> listarPecasPorVeiculo(String placa) {
     
     return DAO.listarPecasPorVeiculo(placa);
     
      }
      
      public boolean Desvincular(int id_peca, int id_veiculo){
          
          return DAO.DesvincularPeca(id_peca, id_veiculo);
      }
}
