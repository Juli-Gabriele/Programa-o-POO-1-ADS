package com.poo.prj_jgr_clientepedido;

import java.util.ArrayList;
import java.util.List;

public class JGR_Cliente {

    private String id;     
    private String nome;
    private List<JGR_Pedido> pedidos = new ArrayList<>();      

    public JGR_Cliente(String id, String nome) {
        this.nome = nome;
        this.id = id;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(",").append(nome);
        for (JGR_Pedido p : pedidos) {
            sb.append(";").append(p.toString());
        }
        return sb.toString();
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getId() { return id; }        
    public void setId(String id) { this.id = id; }

    public List<JGR_Pedido> getPedidos() { return pedidos; }
    public void setPedidos(List<JGR_Pedido> pedidos) { this.pedidos = pedidos; }
}