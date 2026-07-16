/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemaveiculo.DAO;

import com.poo.sistemaveiculo.Models.JGR_Peca;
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
public class JGR_PecaDAO {
     Connection conn;

    public JGR_PecaDAO() {
       conn =  new JGR_Conexao().conectar();
    }
     
   public JGR_Peca salvar(JGR_Peca p)
{
    try
    {
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO  peca (nome, fabricante, valor) VALUES(?,?,?)",
            Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1,p.getNome());
            stmt.setString(2, p.getFabricante());
            stmt.setDouble(3, p.getValor());
        int verif = stmt.executeUpdate();
        if(verif > 0)
        {
            ResultSet rs_id = stmt.getGeneratedKeys();
            if(rs_id.next())
            {
                p.setId_peca(rs_id.getInt(1));
            }
        }
    }
        catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return p;
}
     public List<JGR_Peca> ListarPeca()
{
    List<JGR_Peca> lstP = new ArrayList<>();
    ResultSet rs;
    try
    {
        PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM peca");
        rs = ppStmt.executeQuery();
        while(rs.next())
        {
            lstP.add(getPeca(rs));
        }
    }
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return lstP;
}
       private JGR_Peca getPeca (ResultSet rs) throws SQLException
{
    JGR_Peca p = new JGR_Peca (
    (rs.getInt("id_peca")),
    (rs.getString("nome")),
    (rs.getString("fabricante")),
    (rs.getDouble("valor")));
    return p;
}
    public boolean atualizarPreco(int id_peca, double novoValor) {
    try {
        PreparedStatement stmt = conn.prepareStatement(
            "UPDATE peca SET valor = ? WHERE id_peca = ?");
        
        stmt.setDouble(1, novoValor); // ? 1 = novo valor
        stmt.setInt(2, id_peca);      // ? 2 = qual peça
        
        int verif = stmt.executeUpdate();
        return verif > 0;
        
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
}
    
    
    public boolean DeletePeca(int id_peca) {
    try {
        PreparedStatement stmt = conn.prepareStatement(
         "Delete from peca  WHERE id_peca = ?");
        stmt.setInt(1, id_peca);      
        int verif = stmt.executeUpdate();
        return verif > 0;
        
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
    
    
    
}
}
