/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.DAO;

import com.poo.sistemaveiculo.Models.JGR_Veiculo;
import com.poo.sistemaveiculo.Util.JGR_Conexao;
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
public class JGR_VeiculoDAO {
    Connection conn;
     
    public JGR_VeiculoDAO(){
    conn = new JGR_Conexao().conectar();
    
    }
    
     public JGR_Veiculo salvar(JGR_Veiculo v)
{
    try
    {
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO veiculo(placa, marca, modelo) VALUES(?,?,?)",
            Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, v.getPlaca());
        stmt.setString(2, v.getMarca());
        stmt.setString(3, v.getModelo());
        int verif = stmt.executeUpdate();
        if(verif > 0)
        {
            ResultSet rs_id = stmt.getGeneratedKeys();
            if(rs_id.next())
            {
                v.setId_veiculo(rs_id.getInt(1));
            }
        }
    }
        catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return v;
}
    public List<JGR_Veiculo> ListarVeiculos()
{
    List<JGR_Veiculo> lstV = new ArrayList<>();
    ResultSet rs;
    try
    {
        PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM Veiculo");
        rs = ppStmt.executeQuery();
        while(rs.next())
        {
            lstV.add(getVeiculo(rs));
        }
    }
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return lstV;
}
    private JGR_Veiculo getVeiculo (ResultSet rs) throws SQLException
{
    JGR_Veiculo v = new JGR_Veiculo (
    (rs.getInt("id_veiculo")),
    (rs.getString("placa")),
    (rs.getString("marca")),
    (rs.getString("modelo")));
    return v;
}
    
    public boolean Atualizar(JGR_Veiculo v){
    
       try
    {
        PreparedStatement stmt = conn.prepareStatement(
        "UPDATE veiculo SET placa = ?, marca = ?, modelo =?  where id_veiculo =?");
        stmt.setString(1, v.getPlaca());
        stmt.setString(2, v.getMarca());
        stmt.setString(3, v.getModelo());
        stmt.setInt(4, v.getId_veiculo());
        
        int verif = stmt.executeUpdate();       
        return verif > 0; 
        
    }catch(SQLException ex)
        
    {
        ex.printStackTrace();
        return false;
    }  
       
    }     
       public JGR_Veiculo BuscarPlaca(String placa){
       
       try
    {
        PreparedStatement stmt = conn.prepareStatement(
        "Select  from veiculo where placa =?");
        stmt.setString(1,placa);
        ResultSet rs = stmt.executeQuery();
        if(rs.next()){
            return getVeiculo(rs);
            
        }
    }catch(SQLException ex)
        
    {
        ex.printStackTrace();
    
    }  
       return null;
    
}
}
