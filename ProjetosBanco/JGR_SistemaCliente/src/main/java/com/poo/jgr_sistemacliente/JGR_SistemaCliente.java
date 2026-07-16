/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.poo.jgr_sistemacliente;

import com.poo.jgr_sistemacliente.CRUD.JGR_CRUDF;
import java.util.Scanner;

/**
 *
 * @author julig
 */
public class JGR_SistemaCliente {

    public static void main(String[] args) {
        
        Scanner  scanner = new Scanner(System.in);
        JGR_CRUDF crud = new JGR_CRUDF();
        crud.executar(scanner);
    }
}
