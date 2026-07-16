/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_biblioteca.BO;

import com.poo.jgr_biblioteca.DAO.JGR_BibliotecaDAO;
import com.poo.jgr_biblioteca.Models.JGR_Bibliotecas;

/**
 *
 * @author julig
 */
public class JGR_BO {


    private JGR_BibliotecaDAO dao = new JGR_BibliotecaDAO();

    public JGR_Bibliotecas buscar(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID nao pode ser vazio.");
        }
        JGR_Bibliotecas b = dao.buscarPorId(id);
        if (b == null) {
          // throw new IllegalArgumentException("Biblioteca nao encontrada.");
          
          System.out.println("Biblioteca nao encontrada");
        }
        return b;
    }

    public void editar(JGR_Bibliotecas biblioteca) {
        if (biblioteca.getNome() == null || biblioteca.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        dao.editar(biblioteca);
    }

    public void carregar() {
        dao.carregarParaMemoria();
    }
    public void ListarTodos() {
        dao.exibirTodos();
    }
    
    public void excluir(String id){
        
        dao.excluir(id);
    }
}

