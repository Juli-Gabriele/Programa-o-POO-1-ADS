/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.DAO;

import com.poo.jgr_sistemaprodutoscategoria1n.JGR_Util.JGR_Conexao;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Categoria;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_ProdutoDAO {
      Connection conn;

    public JGR_ProdutoDAO() {
           conn =  new JGR_Conexao().conectar();
    }
    
    public List<JGR_Produtos> getJGR_Produtos(){
             List<JGR_Produtos> lstP = new  ArrayList<>();
          ResultSet rs;
          try{
             PreparedStatement ppStmt = conn.prepareStatement("Select * from produto");
              rs= ppStmt.executeQuery();
               while(rs.next()){
                   
                   lstP.add(getJGR_Produtos(rs,null));
                   
               }
          } catch(SQLException ex){
        ex.printStackTrace();
    }
        return lstP;
     
}
    public JGR_Produtos getJGR_Produtos(ResultSet rs, JGR_Categoria c) throws SQLException
{
    JGR_Produtos p = new JGR_Produtos();
    p.setId_produto(rs.getInt("id_categoria"));
    p.setNome(rs.getString("nome"));
    p.setPreco(rs.getDouble("preco"));
    p.setEstoque(rs.getInt("estoque"));
    if(c!= null){
               c.setId_categoria(rs.getInt("id_categoria"));
               p.setCategoria(c);
            }
    return p;
}
    
    
    public boolean AtualizarProduto( double novoValor, int id_produto){
        try{
        PreparedStatement stmt = conn.prepareStatement("UPDATE produto SET preco =? where id_produto =?");
        
        stmt.setDouble(1, novoValor);
        stmt.setInt(2, id_produto);
        
          int verif = stmt.executeUpdate();
        return verif > 0;
        
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
}
    }

    
      
      
      
