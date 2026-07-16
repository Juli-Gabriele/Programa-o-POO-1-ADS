/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.BO;

import com.poo.jgr_sistemadeacademia.DAO.JGR_AcademiaDAO;
import com.poo.jgr_sistemadeacademia.Models.JGR_Academia;

/**
 *
 * @author julig
 */
public class JGR_AcademiaBO {
      private JGR_AcademiaDAO dao = new JGR_AcademiaDAO();

    public JGR_Academia buscar(String cod) {
       if (cod == null || cod.isBlank()) {
          throw new IllegalArgumentException("ID nao pode ser vazio.");
        }
        JGR_Academia a = dao.buscarPorId(cod);
       if (a == null) {
           throw new IllegalArgumentException("Academia nao encontrada.");
       }
        return a;
    }

     public void editar(JGR_Academia academia) {
        if (academia.getNome() == null || academia.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        dao.editar(academia);
    }

    public void carregar() {
        dao.carregarParaMemoria();
    }
 
    
    
}
