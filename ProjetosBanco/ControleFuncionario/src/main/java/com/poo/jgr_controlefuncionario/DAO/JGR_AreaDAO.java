/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_controlefuncionario.DAO;

import com.poo.jgr_controlefuncionario.Models.JGR_Area;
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
public class JGR_AreaDAO {

    Connection conn;
    JGR_DepartamentoDAO dDao = new JGR_DepartamentoDAO();
    JGR_funcionarioDAO fDao = new JGR_funcionarioDAO();

    public JGR_AreaDAO() {

        conn = new JGR_Conexao().conectar();
    }
    

    public List<JGR_Area> ListarAreas() {
        List<JGR_Area> lstA = new ArrayList<>();
        ResultSet rs;
        try {
            PreparedStatement ppStmt = conn.prepareStatement("SELECT * FROM area");
            rs = ppStmt.executeQuery();
            while (rs.next()) {
                lstA.add(getArea(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstA;
    }

    public JGR_Area getArea(ResultSet rs) throws SQLException {

        JGR_Area a = new JGR_Area(
                (rs.getInt("id_area")),
                (rs.getString("nome")),
                (rs.getString("responsavel")));

        return a;
    }

    public List<JGR_Area> ListarAreaFuncionario(String nome) {
          
        List<JGR_Area> lstA = new ArrayList<>();
        JGR_Area a =null;
        JGR_Departamento d = null;
        List<JGR_Departamento> lstD = null;
        List<JGR_funcionario> lstF = null;
        ResultSet rs;
     
        try {
            PreparedStatement ppStmt = conn.prepareStatement(
            "SELECT * FROM area a " +
            "JOIN departamento d ON d.fk_area = a.id_area " +
            "JOIN funcionario f ON f.fk_departamento = d.id_departamento " +
            "WHERE a.nome = ? " +
            "ORDER BY a.id_area, d.id_departamento, f.id_funcionario");
            ppStmt.setString(1, nome);        
            rs = ppStmt.executeQuery();
            
            
            int id_AreaAtual = 0;
            int id_deptoAtual = 0;
            
            while (rs.next()) {
                if (rs.getInt("id_area") != id_AreaAtual) {
                   a = getArea(rs);
                   lstD = new ArrayList<>();
                   a.setDepto(lstD);
                   lstA.add(a);
                   id_AreaAtual = a.getId_area();
                   id_deptoAtual= 0; // reseta depto ao trocar de área
            }  
              if(rs.getInt("id_departamento") != id_deptoAtual){
                  
                    d = dDao.getDepartamento(rs,a);
                    lstF = new ArrayList<>();
                    d.setFuncionario(lstF);
                    lstD.add(d);
                    id_deptoAtual =  d.getId_depto();
                   
                    
                }
              lstF.add(fDao.getFuncionario(rs,d));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstA;   
    }
    
    
}




