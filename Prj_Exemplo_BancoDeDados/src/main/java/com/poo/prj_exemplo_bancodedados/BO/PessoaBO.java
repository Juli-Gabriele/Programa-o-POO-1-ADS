/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prj_exemplo_bancodedados.BO;

import com.poo.prj_exemplo_bancodedados.Dao.PessoaDao;
import com.poo.prj_exemplo_bancodedados.models.Pessoa;
import java.util.List;

/**
 *
 * @author julig
 */
public class PessoaBO {
    PessoaDao pDAO;

    public PessoaBO() 
    {
        pDAO = new PessoaDao();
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
