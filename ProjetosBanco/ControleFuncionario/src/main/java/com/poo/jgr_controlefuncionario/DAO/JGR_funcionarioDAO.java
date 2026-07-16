/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.DAO;

import com.poo.jgr_controlefuncionario.Models.JGR_Departamento;
import com.poo.jgr_controlefuncionario.Models.JGR_funcionario;
import com.poo.jgr_controlefuncionario.Util.JGR_Conexao;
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
public class JGR_funcionarioDAO {
    
 Connection conn;
    public JGR_funcionarioDAO() {
        conn = new JGR_Conexao().conectar(); 
    }
    
      public List<JGR_funcionario> ListarFuncionario() {
        List<JGR_funcionario> lstF = new ArrayList<>();
        ResultSet rs;
        try {
            PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM area");
            rs = ppStmt.executeQuery();
            while (rs.next()) {
                lstF.add(getFuncionario(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstF;
    }

    public JGR_funcionario getFuncionario(ResultSet rs) throws SQLException {

        JGR_funcionario f = new JGR_funcionario(
                (rs.getInt("id_funcionario")),
                (rs.getString("nome")),
                (rs.getString("cargo")),
                (rs.getDouble("salario")));
        

        return f;
    }
     public JGR_funcionario getFuncionario(ResultSet rs, JGR_Departamento d) throws SQLException {

        JGR_funcionario f = new JGR_funcionario(
                (rs.getInt("id_funcionario")),
                (rs.getString("nome")),
                (rs.getString("cargo")),
                (rs.getDouble("salario")));
        
           if(d!= null){
               d.setId_depto(rs.getInt("id_departamento"));
               f.setDepto(d);
            }
        return f;
    }
     
 

public boolean AtualizarFuncionario(JGR_funcionario f) {
    try {
        PreparedStatement stmt = conn.prepareStatement(
            "UPDATE funcionario SET nome = ?, cargo = ?, salario = ? WHERE id_funcionario = ?");
        stmt.setString(1, f.getNome());
        stmt.setString(2, f.getCargo());
        stmt.setDouble(3, f.getSalario());
        stmt.setInt(4, f.getId_func()); // ← estava faltando!
        int verif = stmt.executeUpdate();
        return verif > 0;
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
}
      

}
