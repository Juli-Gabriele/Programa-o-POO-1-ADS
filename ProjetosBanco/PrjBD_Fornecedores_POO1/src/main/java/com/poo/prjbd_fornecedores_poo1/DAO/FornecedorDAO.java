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

/**
 *
 * @author julig
 */
public class FornecedorDAO {
    
    Connection conn;
    ContatoDAO cDao;
    
    public FornecedorDAO(){
        conn = new Conexao().conectar();
        cDao = new ContatoDAO();
    }
    
    public Fornecedor salvar(Fornecedor f){
        
        try{
           PreparedStatement stmt = conn.prepareStatement("INSERT INTO fornecedor (nome, cnpj) VALUES(?,?)",Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, f.getNome());            
            stmt.setString(2, f.getCnpj());
            int verif = stmt.executeUpdate();
            
            if (verif > 0){
                
           ResultSet rs_id = stmt.getGeneratedKeys();
           if(rs_id.next())
           {
           f.setId_fornecedor(rs_id.getInt(1));
           }
       
        }
    } catch(SQLException ex){
        ex.printStackTrace();
    }
        return f;
     
}
    
    
      public List<Fornecedor> getFornecedores(){
          
          List<Fornecedor> lstF = new  ArrayList<>();
          ResultSet rs;
          Fornecedor f = null;
          try{
             PreparedStatement ppStmt = conn.prepareStatement("Select * from fornecedor");
              rs= ppStmt.executeQuery();
               while(rs.next()){
                   
                   lstF.add(getFornecedor(rs,f));
                   
               }
          } catch(SQLException ex){
        ex.printStackTrace();
    }
        return lstF;
     
}
      
      
      private Fornecedor getFornecedor(ResultSet rs, Fornecedor f) throws SQLException{
         f = new Fornecedor();
          
          f.setId_fornecedor(rs.getInt("id_fornecedor"));
          f.setNome(rs.getString("nome"));
          f.setCnpj(rs.getString("cnpj"));
          
          return f;
      }
      
      
      public List<Fornecedor> getFornecedores_Contato(){
          List<Fornecedor> lstF = new ArrayList<>();
          List<Contato> lstC = null ;
          
          ResultSet rs;
           Fornecedor f = null;
          
          
          try{
              
             PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM fornecedor left join contato on fornecedor.id_fornecedor = contato.id_fornecedor");
             
             rs = ppStmt.executeQuery();
              int verif_id = 0;
             while(rs.next()){
                 
                 if(rs.getInt("id_contato") == 0){
                     lstF.add(getFornecedor(rs, f));
                 } else {
                     
                    
                     if(verif_id == rs.getInt("id_fornecedor")){
                         lstC.add(cDao.getContato(rs,f));
                        // f= lstF.getLast();
                         f.setContato(lstC);
                         
                     }else{
                         
                         f = getFornecedor(rs,f);
                         
                         lstC = new ArrayList<>();
                         lstC.add(cDao.getContato(rs,f));
                         f.setContato(lstC);
                         lstF.add(f);
                         verif_id = f.getId_fornecedor();
                     }
                 }
             }
              
         } catch(SQLException ex){
        ex.printStackTrace();
    }
        return lstF;
      }
          
      }
