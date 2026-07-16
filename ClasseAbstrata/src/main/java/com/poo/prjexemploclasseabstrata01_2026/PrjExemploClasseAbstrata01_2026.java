/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.poo.prjexemploclasseabstrata01_2026;

import com.poo.prjexemploclasseabstrata01_2026.models.ContaCorrente;
import com.poo.prjexemploclasseabstrata01_2026.models.Conta;
import com.poo.prjexemploclasseabstrata01_2026.models.ContaPoupanca;


public class PrjExemploClasseAbstrata01_2026 {

    public static void main(String[] args) {

        System.out.println("--- Operacoes na Conta Corrente ---");
        ContaCorrente cc = new ContaCorrente("001", "12345-6");
        
        System.out.println(String.format("Saldo inicial: R$ %.2f", cc.getSaldo()));

        cc.depositar(900.00);
        System.out.println(String.format("Saldo apos deposito: R$ %.2f", cc.getSaldo()));

        cc.sacar(100.00);
        System.out.println(String.format("Saldo apos saque de R$ 100.00: R$ %.2f", cc.getSaldo()));

        cc.sacar(700.00);
        System.out.println(String.format("Saldo final: R$ %.2f", cc.getSaldo()));

        System.out.println("\n-----------------------------------\n");

        System.out.println("--- Operacoes conta Poupanca ---");
        ContaPoupanca cp = new ContaPoupanca("002", "77710-1");
        System.out.println(String.format("Saldo inicial: R$ %.2f", cp.getSaldo()));

        cp.depositar(600.00);
        System.out.println(String.format("Saldo apos deposito: R$ %.2f", cp.getSaldo()));

        cp.sacar(200.00);
        System.out.println(String.format("Saldo apos saque de R$ 200.00: R$ %.2f", cp.getSaldo()));

        cp.render();
        System.out.println(String.format("Saldo apos rendimento: R$ %.2f", cp.getSaldo()));

        cp.sacar(500.00);
        System.out.println(String.format("Saldo final: R$ %.2f", cp.getSaldo()));

    }
}

    
