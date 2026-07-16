/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prj_fornecedores2.classes_bd;

import com.poo.prj_fornecedores2.objetos.Contato;
import com.poo.prj_fornecedores2.objetos.Fornecedor;
import com.poo.prj_fornecedores2.util.Conexao;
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
public class Fornecedor_BD {
     Connection conn;
     Contato_BD cBD;
    
    public Fornecedor_BD(){
    conn = new Conexao().conectar();
    cBD = new Contato_BD();
    }
    
     public Fornecedor salvar(Fornecedor f)
{
    try
    {
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO fornecedor(nome, cnpj) VALUES(?,?)",
            Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, f.getNome());
        stmt.setString(2, f.getCnpj());
        int verif = stmt.executeUpdate();
        if(verif > 0)
        {
            ResultSet rs_id = stmt.getGeneratedKeys();
            if(rs_id.next())
            {
                f.setId_fornecedor(rs_id.getInt(1));
            }
        }
    }
        catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return f;
}
    public List<Fornecedor> getFornecedores()
{
    List<Fornecedor> lstF = new ArrayList<>();
    ResultSet rs;
    try
    {
        PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM fornecedor");
        rs = ppStmt.executeQuery();
        while(rs.next())
        {
            lstF.add(getFornecedor(rs));
        }
    }
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return lstF;
}
    
 public List<Fornecedor> getFornecedores_Contato()
{
    List<Fornecedor> lstF = new ArrayList<>();
    List<Contato> lstC = null;
    ResultSet rs;
    Fornecedor f = null;
    try
    {
        PreparedStatement ppStmt = conn.prepareStatement(
            "SELECT * FROM fornecedor " +
            "LEFT JOIN contato ON fornecedor.idfornecedor = contato.idfornecedor " +
            "ORDER BY fornecedor.idfornecedor");
        rs = ppStmt.executeQuery();
        int verif_id = 0;
        while(rs.next())
        {
            if(rs.getInt("idcontato") == 0)
            {
                f = getFornecedor(rs);  // ← só uma vez, sem chamar de novo
                lstF.add(f);
            }
            else
            {
                if(verif_id == rs.getInt("idfornecedor"))  // ← compara pelo rs, não por f
                {
                    lstC.add(cBD.getContato(rs, f));
                    f.setContatos(lstC);
                }
                else
                {
                    f = getFornecedor(rs);  // ← atribui f antes de usar
                    lstC = new ArrayList<>();
                    lstC.add(cBD.getContato(rs, f));
                    f.setContatos(lstC);
                    lstF.add(f);
                    verif_id = f.getId_fornecedor();
                }
            }
        }
    }
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return lstF;
}
  
   
private Fornecedor getFornecedor(ResultSet rs) throws SQLException
{
    Fornecedor f = new Fornecedor();
    f.setId_fornecedor(rs.getInt("idfornecedor"));
    f.setNome(rs.getString("nome"));
    f.setCnpj(rs.getString("cnpj"));
    return f;
}
}
