/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.BO;

import com.poo.jgr_sistemaprodutoscategoria1n.DAO.JGR_CategoriaDAO;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Categoria;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_CategoriaBO {
    JGR_CategoriaDAO dao = new JGR_CategoriaDAO();
    
    
       public List<JGR_Categoria> ListarCategorias() {
           
           return dao.ListarCategorias();
       }
       
       public List<JGR_Categoria> ListagemCategoriaProdutos(String nome) {
           return dao.ListagemCategoriaProdutos(nome);
           
       }
       
       public boolean AtualizarProduto(String nome, int id_categoria){
            return dao.AtualizarProduto(nome, id_categoria);
       }
}
