/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.DAO;

import com.poo.jgr_sistemacliente.Models.JGR_Cliente;
import com.poo.jgr_sistemacliente.Models.JGR_Endereco;
import com.poo.jgr_sistemacliente.Models.JGR_Telefone;
import com.poo.jgr_sistemacliente.Util.JGR_Conexao;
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
public class JGR_TelefoneDao {
    JGR_ClienteDAO dao = new JGR_ClienteDAO();
    Connection conn;
    public JGR_TelefoneDao() {
       conn = new JGR_Conexao().conectar(); 
        
        
    }
     public JGR_Telefone getTelefone (ResultSet rs) throws SQLException {
       JGR_Telefone  t = new JGR_Telefone();
        t.setId_telefone(rs.getInt("id_telefone"));
        t.setNumero(rs.getString("numero"));
        t.setOperadora(rs.getString("operadora"));
        t.setTipo(rs.getString("tipo"));
       
        return t;
    }
     public List<JGR_Telefone> listarTelefoneCliente(int id) {

    List<JGR_Telefone> telefones = new ArrayList<>();

    try {
        PreparedStatement ppStmt = conn.prepareStatement(
            "SELECT * FROM telefone WHERE fk_cliente = ?");

        ppStmt.setInt(1, id);

        ResultSet rs = ppStmt.executeQuery();

        while (rs.next()) {
            telefones.add(getTelefone(rs));
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
    }

    return telefones;
}
     
     public int buscarIdClientePorTelefone(int idTelefone) {

    try {
        PreparedStatement stmt = conn.prepareStatement(
            "SELECT fk_cliente FROM telefone WHERE id_telefone = ?"
        );

        stmt.setInt(1, idTelefone);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            return rs.getInt("fk_cliente");
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
    }

    return -1;
}
     public boolean atualizarNumeroTelefone(int idTelefone, String novoNumero) {

    try {
        PreparedStatement stmt = conn.prepareStatement(
            "UPDATE telefone SET numero = ? WHERE id_telefone = ?"
        );

        stmt.setString(1, novoNumero);
        stmt.setInt(2, idTelefone);

        return stmt.executeUpdate() > 0;

    } catch (SQLException ex) {
        ex.printStackTrace();
    }

    return false;
}
    
}
