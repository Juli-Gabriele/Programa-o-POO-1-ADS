/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.BO;

import com.poo.sistemaveiculo.DAO.JGR_VeiculoDAO;
import com.poo.sistemaveiculo.Models.JGR_Veiculo;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_VeiculoBO {
   JGR_VeiculoDAO DAO =  new JGR_VeiculoDAO();
   
   
   
   public JGR_Veiculo salvar(JGR_Veiculo v)
{
     return DAO.salvar(v);
    
}
   
    public List<JGR_Veiculo> ListarVeiculos()
{
        return DAO.ListarVeiculos();
}


 
    public boolean Atualizar(JGR_Veiculo v){
    
    return DAO.Atualizar(v);
    }
    
 public JGR_Veiculo BuscarPlaca(String placa){
       
      return DAO.BuscarPlaca(placa);
 }
}