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
public class JGR_ClienteDAO {
   
   
    Connection conn;

    public JGR_ClienteDAO() {
        conn = new JGR_Conexao().conectar();
    }

    public JGR_Cliente getCliente(ResultSet rs) throws SQLException {
        JGR_Cliente c = new JGR_Cliente();
        c.setId_cliente(rs.getInt("id_cliente"));
        c.setNome(rs.getString("nome"));
        c.setCpf(rs.getString("cpf"));
        c.setEmail(rs.getString("email"));
        return c;
    }

    
    public JGR_Cliente BuscarCliente(int id){
        ResultSet rs;
        JGR_Cliente cliente = null;

        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM cliente where id_cliente = ?");
            stmt.setInt(1, id);
            
            rs = stmt.executeQuery();
            
            if (rs.next()) {
               cliente = getCliente(rs);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return cliente;
    }
    
    public List<JGR_Cliente> listarClientes() {

    List<JGR_Cliente> clientes = new ArrayList<>();

    try {

        PreparedStatement stmt =
            conn.prepareStatement("SELECT * FROM cliente");

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            clientes.add(getCliente(rs));
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
    }

    return clientes;
}
    
  
  
    
    
    
}

