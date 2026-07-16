package com.poo.prj_jgr_clientepedido;

public class JGR_PedidoPresencial extends JGR_Pedido {
    private String atendente;

    public JGR_PedidoPresencial(String idPedido, double valor, String atendente) {
        super(idPedido, valor);
        this.atendente = atendente;
    }

    public JGR_PedidoPresencial() {}

   
    public String getAtendente() { return atendente; }

    
    public void setAtendente(String atendente) { this.atendente = atendente; }

    @Override
    public String toString() {
        return "PR," + super.toString() + "," + atendente;
    }
    
}