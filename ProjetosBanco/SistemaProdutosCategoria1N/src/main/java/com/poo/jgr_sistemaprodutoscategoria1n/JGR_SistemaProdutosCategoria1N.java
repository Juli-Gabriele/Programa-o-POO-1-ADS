/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.jgr_sistemaprodutoscategoria1n;

import com.poo.jgr_sistemaprodutoscategoria1n.CRUD.JGR_CrudFinal;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_SistemaProdutosCategoria1N {

    public static void main(String[] args) {
       Scanner  scanner = new Scanner(System.in);
        JGR_CrudFinal crud = new JGR_CrudFinal();
        crud.executar(scanner);
        
    }
}
