/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.BO;

import com.poo.sistemaveiculo.DAO.JGR_PecaDAO;
import com.poo.sistemaveiculo.Models.JGR_Peca;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_BO_Peca {
    
    
    JGR_PecaDAO  DAO = new JGR_PecaDAO();
   
      public JGR_Peca salvar(JGR_Peca p)
{
    return DAO.salvar(p);
    
}
         public List<JGR_Peca> ListarPeca()
{
        return DAO.ListarPeca();
}
   
    public boolean atualizarPreco(int id_peca, double novoValor) {
        
      return DAO.atualizarPreco(id_peca, novoValor);
}
     public boolean DeletePeca(int id_peca) {
    
         
         return DAO.DeletePeca(id_peca);
}
}