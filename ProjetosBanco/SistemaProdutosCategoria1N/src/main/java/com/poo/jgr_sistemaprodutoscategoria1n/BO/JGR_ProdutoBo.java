/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.BO;

import com.poo.jgr_sistemaprodutoscategoria1n.DAO.JGR_ProdutoDAO;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_ProdutoBo {
    
    JGR_ProdutoDAO dao = new JGR_ProdutoDAO();
    
     public List<JGR_Produtos> getJGR_Produtos(){
         return dao.getJGR_Produtos();
     }
     
     public boolean AtualizarProduto( double novoValor, int id_produto){
         return dao.AtualizarProduto(novoValor, id_produto);
     }
}
