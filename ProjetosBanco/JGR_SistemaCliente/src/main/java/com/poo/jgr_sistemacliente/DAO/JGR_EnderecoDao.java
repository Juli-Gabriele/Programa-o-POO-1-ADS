/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.DAO;

import com.poo.jgr_sistemacliente.Models.JGR_Cliente;
import com.poo.jgr_sistemacliente.Models.JGR_Endereco;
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
public class JGR_EnderecoDao {

    Connection conn;
    JGR_ClienteDAO dao = new JGR_ClienteDAO();

    public JGR_EnderecoDao() {

        conn = new JGR_Conexao().conectar();

    }
    
    public JGR_Endereco getEndereco(ResultSet rs) throws SQLException {
        JGR_Endereco e = new JGR_Endereco ();
        e.setId_endereco(rs.getInt("id_endereco"));
        e.setLogradouro(rs.getString("logradouro"));
        e.setCidade(rs.getString("cidade"));
        e.setEstado(rs.getString("estado"));
        e.setTipo(rs.getString("tipo"));
        return e;
    }
    

   public List<JGR_Endereco> listarEnderecoCliente(int idCliente) {
    List<JGR_Endereco> lst = new ArrayList<>();
    try {
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM endereco WHERE fk_cliente = ?");
        ps.setInt(1, idCliente);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lst.add(getEndereco(rs));
        }
    } catch (SQLException ex) {
        ex.printStackTrace();
    }
    return lst;
}


}

    