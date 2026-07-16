/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_provarevisao.BO;

import com.poo.jgr_provarevisao.DAO.JGR_CoperativaDAO;
import com.poo.jgr_provarevisao.Models.JGR_Carga;
import com.poo.jgr_provarevisao.Models.JGR_Silo;
import com.poo.jgr_provarevisao.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author julig
 */


public class JGR_CooperativaBO {
 Connection conn;
 
 JGR_CoperativaDAO dao = new  JGR_CoperativaDAO();
 
    public JGR_CooperativaBO() {
        
          conn = new JGR_Conexao().conectar();
      }
    
    public void receberNovaCarga(int idSilo, double pesoCarga) throws Exception {
        
        
        
    }

    public List<JGR_Silo> gerarRelatorio() throws SQLException {
        
        return dao.listarSilosComCargas();
        
        
    }
   
}
