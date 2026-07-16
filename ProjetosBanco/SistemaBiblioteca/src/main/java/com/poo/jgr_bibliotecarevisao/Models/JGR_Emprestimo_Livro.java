/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_bibliotecarevisao.Models;

/**
 *
 * @author julig
 */
public class JGR_Emprestimo_Livro {
    private JGR_Emprestimo id_emprestimo;
    private JGR_Livro_Acervo id_livro;
    private  int quantidade;
   

    public JGR_Emprestimo_Livro() {
    }
    
    
   
    public JGR_Emprestimo getId_emprestimo() {
        return id_emprestimo;
    }

    public void setId_emprestimo(JGR_Emprestimo id_emprestimo) {
        this.id_emprestimo = id_emprestimo;
    }

    public JGR_Livro_Acervo getId_livro() {
        return id_livro;
    }

    public void setId_livro(JGR_Livro_Acervo id_livro) {
        this.id_livro = id_livro;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

  
    
    
    
    
}
