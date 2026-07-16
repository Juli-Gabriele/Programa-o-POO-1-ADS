/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.jgr_controlefuncionario;

import com.poo.jgr_controlefuncionario.CRUD.JGR_CRUDFinal;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_ControleFuncionario {

    public static void main(String[] args) {
        Scanner  scanner = new Scanner(System.in);

       JGR_CRUDFinal crud = new JGR_CRUDFinal();
        crud.executar(scanner);
    }
}
