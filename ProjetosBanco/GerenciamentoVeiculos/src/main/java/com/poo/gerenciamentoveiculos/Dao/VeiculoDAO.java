/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.gerenciamentoveiculos.Dao;

import com.poo.gerenciamentoveiculos.models.Veiculo;
import com.poo.gerenciamentoveiculos.util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author julig
 */
public class VeiculoDAO {
    Connection conn;

    public VeiculoDAO( ){
        
        conn = new Conexao().conectar();
    } 
   
       
     public Veiculo salvar( Veiculo v)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO veiculo (placa, marca, modelo, ano) VALUES(?,?,?,?)");
            stmt.setString(1,v.getPlaca());            
            stmt.setString(2,v.getMarca());
            stmt.setString(3, v.getModelo());
            stmt.setInt(4,v.getAno());
            stmt.execute();         
        }  
        
        catch(SQLException ex)
        {  
            ex.printStackTrace();
        }
        return v;
    }   
     
     
      public List<Veiculo> getVeiculos()
    {
        ResultSet rs;
        List<Veiculo> listV = new ArrayList<>();
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM veiculo");
            rs = stmt.executeQuery();
            while(rs.next())
            {
                listV.add(getVeiculo(rs));
            }
        }
        catch(SQLException ex)
        {
            ex.printStackTrace();
        }
        return listV;
    }
      
      private Veiculo getVeiculo(ResultSet rs) throws SQLException
    {
       Veiculo v = new Veiculo();
        v.setPlaca(rs.getString("placa"));
        v.setMarca(rs.getString("marca"));
        v.setModelo(rs.getString("modelo"));
        v.setAno(rs.getInt("ano"));      
        return v;
    }
      
      public  Veiculo buscarVeiculoPlaca( String Placa){
          ResultSet rs;
    
          Map <String, Veiculo>  map = new HashMap<>();
          
          try{
                 
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM veiculo");
            rs = stmt.executeQuery();
            while(rs.next())
            {
               Veiculo v = getVeiculo(rs);
               map.put(v.getPlaca(), v);
            }
        }
        catch(SQLException ex)
        {
            ex.printStackTrace();
        }
              
            return map.get(Placa);
          }
             
      }
    
