/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.prjbd_fornecedores_poo1;

import com.poo.prjbd_fornecedores_poo1.BO.FornecedorBO;
import com.poo.prjbd_fornecedores_poo1.Models.Contato;
import com.poo.prjbd_fornecedores_poo1.Models.Fornecedor;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class PrjBD_Fornecedores_POO1 {

    public static void main(String[] args) {
       /* Fornecedor f1 = new Fornecedor();
        f1.setNome("Teste");
        f1.setCnpj("12345687912345");

        Fornecedor f2 = new Fornecedor();
        f2.setNome("Teste 2 ");
        f2.setCnpj("32165478978");
        
        Contato c1 = new Contato();
        Contato c2 = new Contato();
        c1.setTipo_contato("E-mail");
        c1.setContato("teste@teste.com");
        c2.setTipo_contato("Celular");
        c2.setContato("90000-00000");
        
        
        List<Contato> lstC = new ArrayList<>();
        lstC.add(c1);
        lstC.add(c2);

        f2.setContato(lstC);
        c1.setFornecedor(f2);
        c2.setFornecedor(f2); 
*/
        FornecedorBO fBO = new FornecedorBO();
       // fBO.salvarFornecedor(f1);
       // fBO.salvarFornecedor(f2);

        fBO.mostrarFornecedores();
    }
}
    
    

