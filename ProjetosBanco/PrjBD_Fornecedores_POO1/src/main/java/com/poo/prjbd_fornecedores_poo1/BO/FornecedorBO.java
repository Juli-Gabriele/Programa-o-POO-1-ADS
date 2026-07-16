/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjbd_fornecedores_poo1.BO;

import com.poo.prjbd_fornecedores_poo1.DAO.ContatoDAO;
import com.poo.prjbd_fornecedores_poo1.DAO.FornecedorDAO;
import com.poo.prjbd_fornecedores_poo1.Models.Contato;
import com.poo.prjbd_fornecedores_poo1.Models.Fornecedor;
import java.util.List;

/**
 *
 * @author julig
 */
public class FornecedorBO {
    
    FornecedorDAO fDao;
    ContatoDAO cDao;
    
    public FornecedorBO(){
        fDao = new FornecedorDAO();
        cDao = new ContatoDAO();
        
    }
    public void salvarFornecedor(Fornecedor f){
        
        if(f.getContato()!= null && !f.getContato().isEmpty()){
            
         fDao.salvar(f);
         for(Contato c: f.getContato()){
             cDao.salvar(c);
         }
    }
        
        else{
           fDao.salvar(f);
        }
        
        
    }
    public void mostrarFornecedores(){
            
            List<Fornecedor> lstF = fDao.getFornecedores_Contato();
            mostrarFornecedores(lstF);
            
        }
    
    private void mostrarFornecedores(List<Fornecedor> fornecedores){
        
        for(Fornecedor fornecedor : fornecedores){
            System.out.println("ID:" + fornecedor.getId_fornecedor());
            System.out.println("Nome:" + fornecedor.getNome());
            System.out.println("CNPJ:" + fornecedor.getCnpj());
                     if(fornecedor.getContato()!= null){
                         System.out.println("\n");
                         
                        mostrarContatos(fornecedor.getContato());
                        
                         
                     }
                     System.out.println("\n");
                     System.out.println("********************************");
                     System.out.println("\n");
                     
            
        }
    }
    
    private void mostrarContatos(List<Contato> contatos){
        for(Contato contato : contatos){
            
            System.out.println("ID:" +contato.getId_contato());
            System.out.println("Tipo :" +contato.getTipo_contato());
            System.out.println("Contato:" +contato.getContato());
            System.out.println("ID_Fornecedor:" +contato.getFornecedor().getId_fornecedor());
            System.out.println("\n");
        }
    }
    
}
