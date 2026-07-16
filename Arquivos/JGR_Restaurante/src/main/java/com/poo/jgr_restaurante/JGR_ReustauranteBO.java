/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_restaurante;

/**
 *
 * @author julig
 */
public class JGR_ReustauranteBO {
    
       private JGR_RestauranteDAO dao = new JGR_RestauranteDAO();

    public JGR_Restaurantes buscar(String id) {
     
        JGR_Restaurantes  r = dao.buscarPorId(id);
       
        return r;
    }
    
    public  void excluir(String id){
        
         JGR_Restaurantes  r =  dao.buscarPorId(id);
         if(r.getPratos().size() >= 3){
             throw new IllegalArgumentException(
            "Nao e possivel excluir: restaurante " + r.getNome() + " possui 3 ou mais pratos."
        );
         }
        dao.excluir(id);
    }
     public void carregar() {
        dao.carregarParaMemoria();
    }
    
}
