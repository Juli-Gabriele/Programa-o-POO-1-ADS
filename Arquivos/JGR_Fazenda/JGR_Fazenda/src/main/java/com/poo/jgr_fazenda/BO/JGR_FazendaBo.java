/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_fazenda.BO;

import com.poo.jgr_fazenda.DAO.JGR_FazendaDAO;
import com.poo.jgr_fazenda.models.JGR_Fazendas;

/**
 *
 * @author julig
 */
public class JGR_FazendaBo {
       private JGR_FazendaDAO dao = new JGR_FazendaDAO();

    public JGR_Fazendas buscar(String id) {
     
        JGR_Fazendas  f = dao.buscarPorId(id);
       
        return f;
    }
    
    public  void excluir(String id){
        
         JGR_Fazendas f =  dao.buscarPorId(id);
          if (f.getCnpj() == null || f.getCnpj().trim().length() != 18) {
            System.out.println("Cnpj inválido!");
            return;
        } else {
         }
        dao.excluir(id);
    }
     public void carregar() {
        dao.carregarParaMemoria();
    }
    
}

