/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prj_fornecedores2.classes_bd;

import com.poo.prj_fornecedores2.objetos.Entrada;
import com.poo.prj_fornecedores2.objetos.Entrada_Produto;
import com.poo.prj_fornecedores2.objetos.Fornecedor;
import com.poo.prj_fornecedores2.objetos.Produto;
import com.poo.prj_fornecedores2.util.Conexao;
import com.poo.prj_fornecedores2.util.ManipulaData;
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
public class Entrada_BD {
    Connection conn;
    ManipulaData md;
    
    public Entrada_BD (){
    
    conn = new Conexao().conectar();
    md = new ManipulaData();
}
    public Entrada salvar(Entrada e)
{
    try
    {
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO entrada(data_entrada, total_entrada, idfornecedor) VALUES(?,?,?)",
            Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, e.getData_entrada());
        stmt.setDouble(2, e.getTotal_entrada());
        stmt.setInt(3, e.getFornecedor().getId_fornecedor());
        int verif = stmt.executeUpdate();
        if(verif > 0)
        {
            ResultSet rs_id = stmt.getGeneratedKeys();
            if(rs_id.next())
            {
                e.setId_entrada(rs_id.getInt(1));
            }
        }
    }   
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return e;
}
    public Entrada_Produto salvarEntradaProduto(Entrada_Produto ep)
{
    try
    {
        PreparedStatement stmt = conn.prepareStatement(
            "INSERT INTO entrada_produto(identrada, idproduto, quantidade) VALUES(?,?,?)",
            Statement.RETURN_GENERATED_KEYS);
        stmt.setInt(1, ep.getEntrada().getId_entrada());
        stmt.setInt(2, ep.getProduto().getId_produto());
        stmt.setInt(3, ep.getQuantidade());
        int verif = stmt.executeUpdate(); // Executa o SQL no banco
    }
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return ep;
}
    public List<Entrada> getEntradas()
{
    List<Entrada> lstE = new ArrayList<>();
    List<Entrada_Produto> lstEP = new ArrayList<>();
    ResultSet rs;
    try
    {
        PreparedStatement ppStmt = conn.prepareStatement(
            "SELECT * FROM fornecedor f, entrada e, entrada_produto ep, produto p " +
            "WHERE f.idfornecedor = e.idfornecedor " +
            "AND e.identrada = ep.identrada " +
            "AND ep.idproduto = p.idproduto");

        rs = ppStmt.executeQuery();
        int verif_id = 0;

        while(rs.next())
        {
            Entrada e = getEntrada(rs);
            if(verif_id == e.getId_entrada())
            {
                lstEP.add(getItens(rs, e));
                e = lstE.getLast();
                e.setItens_entrada(lstEP);
            }
            else
            {
                lstEP = new ArrayList<>();
                lstEP.add(getItens(rs, e));
                e.setItens_entrada(lstEP);
                lstE.add(e);
                verif_id = e.getId_entrada();
            }
        }
    }
    catch(SQLException ex)
    {
        ex.printStackTrace();
    }
    return lstE;
}

private Entrada getEntrada(ResultSet rs) throws SQLException
{
    Entrada e = new Entrada();
    e.setId_entrada(rs.getInt("identrada"));
    e.setData_entrada(rs.getString("data_entrada"));
    e.setTotal_entrada(rs.getDouble("total_entrada"));
    Fornecedor f = new Fornecedor();
    f.setId_fornecedor(rs.getInt("idfornecedor"));
    f.setNome(rs.getString("nome"));
    e.setFornecedor(f);
    return e;
}

private Entrada_Produto getItens(ResultSet rs, Entrada e) throws SQLException
{
    Entrada_Produto ep = new Entrada_Produto();
    ep.setEntrada(e);
    ep.setQuantidade(rs.getInt("quantidade"));
    Produto p = new Produto();
    p.setId_produto(rs.getInt("idproduto"));
    p.setNome(rs.getString("nome"));
    p.setValor(rs.getDouble("valor"));
    ep.setProduto(p);
    return ep;
}
}
