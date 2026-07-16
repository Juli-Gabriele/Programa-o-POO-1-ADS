package com.poo.prj_jgr_clientepedido;

public class JGR_Pedido {
    private String idPedido;
    private double valor;       // double é mais adequado para valor monetário

    public JGR_Pedido(String idPedido, double valor) {
        this.idPedido = idPedido;
        this.valor = valor;
    }

    public JGR_Pedido() {}

    public String getIdPedido() { return idPedido; }
    public void setIdPedido(String idPedido) { this.idPedido = idPedido; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public String toString() {
        return idPedido + "," + valor;
    }
}