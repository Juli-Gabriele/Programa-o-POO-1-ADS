/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjbd_fornecedores_poo1.DAO;

import com.poo.prjbd_fornecedores_poo1.Models.Contato;
import com.poo.prjbd_fornecedores_poo1.Models.Fornecedor;
import com.poo.prjbd_fornecedores_poo1.Util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;



public class ContatoDAO {
    Connection conn;
    
    public ContatoDAO(){
        
        conn = new Conexao().conectar();
        
        
    }
    
    public Contato salvar (Contato c){
        try{
          PreparedStatement stmt = conn.prepareStatement("INSERT INTO contato (tipo_contato,contato, id_fornecedor) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS);
          stmt.setString((1), c.getTipo_contato());
            stmt.setString((2), c.getContato());
              stmt.setInt((3), c.getFornecedor().getId_fornecedor());
              int verif = stmt.executeUpdate();
             ResultSet rs_id = stmt.getGeneratedKeys();
           if(rs_id.next())
           {
           c.setId_contato(rs_id.getInt(1));
           }
       
        
    } catch(SQLException ex){
        ex.printStackTrace();
    }
        return c;
     
}
        public List<Contato> getContatos(){
             List<Contato> lstC = new  ArrayList<>();
          ResultSet rs;
          try{
             PreparedStatement ppStmt = conn.prepareStatement("Select * from contato");
              rs= ppStmt.executeQuery();
               while(rs.next()){
                   
                   lstC.add(getContato(rs,null));
                   
               }
          } catch(SQLException ex){
        ex.printStackTrace();
    }
        return lstC;
     
}
        
        
        public Contato getContato(ResultSet rs,Fornecedor f) throws SQLException{
            Contato c = new Contato();
            c.setId_contato(rs.getInt("id_contato"));
            c.setTipo_contato(rs.getString("tipo_contato"));
            c.setContato(rs.getString("contato"));
            if(f!= null){
               f.setId_fornecedor(rs.getInt("id_Fornecedor"));
               c.setFornecedor(f);
            }
            return c;
        }
        
        
}
