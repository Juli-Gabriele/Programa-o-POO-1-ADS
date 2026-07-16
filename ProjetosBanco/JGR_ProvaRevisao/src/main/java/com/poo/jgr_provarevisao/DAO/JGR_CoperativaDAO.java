/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_provarevisao.DAO;

import com.poo.jgr_provarevisao.Models.JGR_Carga;
import com.poo.jgr_provarevisao.Models.JGR_Silo;
import com.poo.jgr_provarevisao.Util.JGR_Conexao;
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

public class JGR_CoperativaDAO {

    Connection conn;

    public JGR_CoperativaDAO() {
        conn = new JGR_Conexao().conectar();
    }

    public JGR_Silo buscarSiloPorId(int id) {

        JGR_Silo livro = null;

        ResultSet rs;
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM  silo where id  = ? ");
            stmt.setInt(1, id);

            rs = stmt.executeQuery();
            if (rs.next()) {
                livro = getSilo(rs);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return livro;
    }

    public JGR_Silo getSilo(ResultSet rs) throws SQLException {
        JGR_Silo s = new JGR_Silo();
        s.setId(rs.getInt("id"));
        s.setDescricao(rs.getString("descricao"));
        s.setCapacidade_maxima(rs.getDouble("capacidade_maxima"));
        s.setVolume_atual(rs.getDouble("volume_atual"));
        return s;
    }

    public void registrarCarga(JGR_Carga carga) throws SQLException {
            String sql = "INSERT INTO carga (id_silo,peso_toneladas, data_registro) VALUES (?,?,?)";

    try (PreparedStatement stmt = 
            
            conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setInt(1, carga.getSilo().getId());
        stmt.setDouble(2, carga.getPeso_toneladas());
        stmt.setString(3, carga.getData_registro());

        stmt.executeUpdate();

        ResultSet rs = stmt.getGeneratedKeys();

        if (rs.next()) {
            carga.setId(rs.getInt(1));
        }
    }
}
    

    public void atualizarVolumeSilo(JGR_Silo silo) {

    }

      public List<JGR_Silo> listarSilosComCargas() {
         List<JGR_Silo> lstS = new ArrayList<>();
        List<JGR_Carga> lstC = null;

        ResultSet rs;
        JGR_Silo s = null;

        try {

            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM silo s "
                    + "left join carga  c on  c.id_silo =  s.id ");

            rs = stmt.executeQuery();
            int verif_id = 0;
            while (rs.next()) {
                if (rs.getInt("id") == 0) {
                    s = getSilo(rs);
                    lstS.add(s);
                } else {
                    if (verif_id == rs.getInt("id")) {
                        lstC.add(getCarga(rs, s));
                        s.setCargas(lstC);

 
                }
                  else {
                        s = getSilo(rs); 
                        lstC = new ArrayList<>();
                        lstC.add(getCarga(rs, s));
                        s.setCargas(lstC);
                        lstS.add(s);
                        verif_id = s.getId();
                    }

                               
                } 
            }
            
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstS;
    }
     
    public JGR_Carga getCarga(ResultSet rs, JGR_Silo s) throws SQLException {
        JGR_Carga c = new JGR_Carga();

        c.setId(rs.getInt("id"));
        c.setPeso_toneladas(rs.getDouble("peso_toneladas"));
        c.setData_registro(rs.getString("data_registro"));
    
        if (s != null) {
            s.setId(rs.getInt("id"));
            c.setSilo(s);
        }
        return c;
    }


   
  
}
