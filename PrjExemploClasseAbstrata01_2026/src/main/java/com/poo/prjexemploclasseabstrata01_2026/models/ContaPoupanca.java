package com.poo.prjexemploclasseabstrata01_2026.models;


import com.poo.prjexemploclasseabstrata01_2026.models.Conta;

public class ContaPoupanca extends Conta {

    private double Taxa_rendimento = 0.005;

    public ContaPoupanca(String agencia, String numero){
        super(agencia, numero);
    }


    public void sacar(double valor){
         double valorTotalSaque = valor;
        if(valor<=0){
            System.out.println("O valor do saque deve ser positivo");
            return;
        }

        if(this.saldo>=valorTotalSaque){
            this.saldo-=valorTotalSaque;
            System.out.println(String.format("Saque de R$ %.2f realizado.", valor));
        } else {
            System.out.println("Saldo insuficiente para realizar o saque e cobrir a taxa de serviço.");
        }
    }

    public void render(){
        double rendimento = this.saldo * Taxa_rendimento;
        this.saldo+=rendimento;
    }
}