/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prj_exemplo_bancodedados.bo;

import com.poo.prj_exemplo_bancodedados.dao.PessoaDAO;
import com.poo.prj_exemplo_bancodedados.models.Pessoa;
import java.util.List;

/**
 *
 * @author user
 */
public class PessoaBO 
{
    PessoaDAO pDAO;

    public PessoaBO() 
    {
        pDAO = new PessoaDAO();
    }
    
    public Pessoa salvar(Pessoa p)
    {
        return pDAO.salvar(p);
    }
    
    public List<Pessoa> getPessoas()
    {
        return pDAO.getPessoas();
    }    
}
