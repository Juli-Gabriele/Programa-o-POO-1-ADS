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
public class JGR_VeiculoPecaDAO {

    JGR_VeiculoDAO DAO = new JGR_VeiculoDAO();

    Connection conn;

    public JGR_VeiculoPecaDAO() {
        conn = new JGR_Conexao().conectar();
    }

    public boolean Vincular(int id_veiculo, int id_peca) {

        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO veiculo_peca(fk_veiculo, fk_peca) VALUES(?,?)");

            stmt.setInt(1, id_veiculo); // ? 1 = id do veículo
            stmt.setInt(2, id_peca);    // ? 2 = id da peça

            int verif = stmt.executeUpdate();
            return verif > 0;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public List<JGR_Peca> listarPecasPorVeiculo(String placa) {
        List<JGR_Peca> lista = new ArrayList<>();
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "Select * from  peca p "
                    + "INNER JOIN veiculo_peca vp  on p.id_peca = vp.fk_peca "
                    + "INNER JOIN veiculo v  on v.id_veiculo = vp.fk_veiculo"
                    + " where v.placa =?");

            stmt.setString(1, placa);
             ResultSet rs = stmt.executeQuery();
                  
         while (rs.next()) {
            lista.add(new JGR_Peca(
                rs.getInt("id_peca"),
                rs.getString("nome"),
                rs.getString("fabricante"),
                rs.getDouble("valor")));
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return lista;
}
    
    
    public boolean DesvincularPeca(int id_veiculo, int id_peca){
    
    try {
        PreparedStatement stmt = conn.prepareStatement(
            "DELETE FROM veiculo_peca WHERE fk_veiculo=? AND fk_peca=?");
        
        stmt.setInt(1, id_veiculo);
        stmt.setInt(2, id_peca);
        
        int verif = stmt.executeUpdate();
        return verif > 0;
        
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
}
        
    }
    

