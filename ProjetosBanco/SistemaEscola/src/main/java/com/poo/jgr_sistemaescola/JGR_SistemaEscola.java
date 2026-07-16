package com.poo.jgr_sistemaescola;

import com.poo.jgr_sistemaescola.CRUD.JGR_CRUDEscola;
import java.util.Scanner;

public class JGR_SistemaEscola {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JGR_CRUDEscola crud = new JGR_CRUDEscola();
        System.out.println("=== SISTEMA ESCOLAR - POO + BD ===");
        crud.executar(scanner);
        scanner.close();
    }
}
