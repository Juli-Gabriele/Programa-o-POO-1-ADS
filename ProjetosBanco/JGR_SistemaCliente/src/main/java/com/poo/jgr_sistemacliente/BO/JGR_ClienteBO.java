/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemacliente.BO;

import com.poo.jgr_sistemacliente.DAO.JGR_ClienteDAO;
import com.poo.jgr_sistemacliente.DAO.JGR_EnderecoDao;
import com.poo.jgr_sistemacliente.DAO.JGR_TelefoneDao;
import com.poo.jgr_sistemacliente.Models.JGR_Cliente;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_ClienteBO {
    JGR_EnderecoDao eDao = new JGR_EnderecoDao();
    JGR_TelefoneDao tDao = new JGR_TelefoneDao();
    JGR_ClienteDAO cDao = new JGR_ClienteDAO();
    
    public JGR_Cliente BuscarCliente(int id){
     return cDao.BuscarCliente(id);
     
     
}
    
     public List<JGR_Cliente> listarTudoCompleto() {

    List<JGR_Cliente> clientes = cDao.listarClientes();

    for (JGR_Cliente cliente : clientes) {

        cliente.setEndereco(
         eDao.listarEnderecoCliente(cliente.getId_cliente())
        );

        cliente.setTelefone(
            tDao.listarTelefoneCliente(cliente.getId_cliente())
        );
    }

    return clientes;
}
      

       public JGR_Cliente ListarCliente(int id) {
     
        JGR_Cliente  c = BuscarCliente(id);
        if(c!= null)
        c.setEndereco(eDao.listarEnderecoCliente(id));
        c.setTelefone(tDao.listarTelefoneCliente(id));
        
       return c;
     
    }
       
    
}
