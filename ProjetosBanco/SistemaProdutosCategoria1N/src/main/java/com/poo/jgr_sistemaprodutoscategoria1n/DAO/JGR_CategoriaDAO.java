/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemaprodutoscategoria1n.DAO;

import com.poo.jgr_sistemaprodutoscategoria1n.JGR_Util.JGR_Conexao;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Categoria;
import com.poo.jgr_sistemaprodutoscategoria1n.Models.JGR_Produtos;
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
public class JGR_CategoriaDAO {

    JGR_ProdutoDAO pDao = new JGR_ProdutoDAO();

    Connection conn;

    public JGR_CategoriaDAO() {

        conn = new JGR_Conexao().conectar();
    }

    public List<JGR_Categoria> ListarCategorias() {
        List<JGR_Categoria> lstC = new ArrayList<>();
        ResultSet rs;
        try {
            PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM categoria ");
            rs = ppStmt.executeQuery();
            while (rs.next()) {
                lstC.add(getJGR_Categoria(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstC;
    }

    private JGR_Categoria getJGR_Categoria(ResultSet rs) throws SQLException {
        JGR_Categoria c = new JGR_Categoria();
        c.setId_categoria(rs.getInt("id_categoria"));
        c.setNome(rs.getString("nome"));
        c.setDescricao(rs.getString("descrisao"));
        return c;
    }

    public List<JGR_Categoria> ListagemCategoriaProdutos(String nome) {

        List<JGR_Categoria> lstC = new ArrayList<>();
        List<JGR_Produtos> lstP = null;

        ResultSet rs;
        JGR_Categoria c = null;

        try {

            PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM categoria c "
                    + "left join produto p on c.id_categoria =  p.fk_categoria "
                    + "order by c.id_categoria");

            rs = ppStmt.executeQuery();
            int verif_id = 0;
            while (rs.next()) {
                if (rs.getInt("id_categoria") == 0) {
                    c = getJGR_Categoria(rs);
                    lstC.add(c);
                } else {
                    if (verif_id == rs.getInt("id_categoria")) {
                        lstP.add(pDao.getJGR_Produtos(rs, c));
                        c.setProdutos(lstP);

                    } else {
                        c = getJGR_Categoria(rs);  // ← atribui f antes de usar
                        lstP = new ArrayList<>();
                        lstP.add(pDao.getJGR_Produtos(rs, c));
                        c.setProdutos(lstP);
                        lstC.add(c);
                        verif_id = c.getId_categoria();
                    }

                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstC;
    }
    
    
     public boolean AtualizarProduto(String nome, int id_categoria){
        try{
        PreparedStatement stmt = conn.prepareStatement("UPDATE categoria SET nome =? where id_categoria =?");
        
        stmt.setString(1, nome);
        stmt.setInt(2, id_categoria);
        
          int verif = stmt.executeUpdate();
        return verif > 0;
        
    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }



}
     }
