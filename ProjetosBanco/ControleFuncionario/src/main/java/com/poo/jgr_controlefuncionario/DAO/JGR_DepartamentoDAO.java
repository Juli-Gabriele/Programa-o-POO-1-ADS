/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.DAO;

import com.poo.jgr_controlefuncionario.Models.JGR_Area;
import com.poo.jgr_controlefuncionario.Models.JGR_Departamento;
import com.poo.jgr_controlefuncionario.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author julig
 */
public class JGR_DepartamentoDAO {
         Connection conn;
    public JGR_DepartamentoDAO() {
         conn = new JGR_Conexao().conectar();
    }

     
        public JGR_Departamento getDepartamento(ResultSet rs, JGR_Area a) throws SQLException
{
               JGR_Departamento d = new JGR_Departamento(
                (rs.getInt("id_departamento")),
                (rs.getString("nome")),
                (rs.getInt("andar")));
    if(a!= null){
               a.setId_area(rs.getInt("id_area"));
               d.setArea(a);
            }
    return d;
}
        
        public boolean  atualizarDepartamento(String novoNome,int idDepartamento) {
    try {
        PreparedStatement ps = conn.prepareStatement(
            "UPDATE departamento SET nome = ? WHERE id_departamento = ?");
        ps.setString(1, novoNome);
        ps.setInt(2, idDepartamento);
        ps.executeUpdate();
        
        int verif = ps.executeUpdate();
        return verif > 0;
        
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
     return false;
}
}
