package com.poo.prj_jgr_clientepedido;

public class JGR_PedidoOnline extends JGR_Pedido {
    private double taxaEntrega;     // era int

    // era: construtor sem taxaEntrega — campo ficava sempre zero
    public JGR_PedidoOnline(String idPedido, double valor, double taxaEntrega) {
        super(idPedido, valor);
        this.taxaEntrega = taxaEntrega;
    }

    public JGR_PedidoOnline() {}

  
    public double getTaxaEntrega() { return taxaEntrega; }
    public void setTaxaEntrega(double taxaEntrega) { this.taxaEntrega = taxaEntrega; }

    @Override
    public String toString() {
        return "ON," + super.toString() + "," + taxaEntrega;
    }
}