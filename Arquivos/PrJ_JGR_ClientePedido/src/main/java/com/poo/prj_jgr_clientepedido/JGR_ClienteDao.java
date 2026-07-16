package com.poo.prj_jgr_clientepedido;

import com.poo.prj_jgr_clientepedido.Util.JGR_EscreverArquivo;
import com.poo.prj_jgr_clientepedido.Util.JGR_LerArquivo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JGR_ClienteDao {
    private final String ARQUIVO = "C:\\Users\\julig\\Downloads\\Texte.txt";
    private final boolean manter = false;

    private JGR_LerArquivo leitor = new JGR_LerArquivo();
    private JGR_EscreverArquivo escritor = new JGR_EscreverArquivo();
    private Map<String, JGR_Cliente> cacheClientes = new HashMap<>();

    public void carregarParaMemoria() {
        cacheClientes.clear();
        List<String> linhas = leitor.lerTudo(ARQUIVO);
        for (String s : linhas) {
            JGR_Cliente c = linhaParaObjeto(s);
            if (c != null) cacheClientes.put(c.getId(), c);
        }
    }

  
    public List<JGR_Cliente> listarTodos() {
        if (cacheClientes.isEmpty()) carregarParaMemoria();
        return new ArrayList<>(cacheClientes.values());
    }

    public JGR_Cliente buscarPorId(String id) {
        if (cacheClientes.isEmpty()) carregarParaMemoria();
        return cacheClientes.get(id);
    }

    public void editar(JGR_Cliente clienteEditado) {
        cacheClientes.put(clienteEditado.getId(), clienteEditado);
        salvarTodosNoArquivo();
    }

     public void excluir(String id) {
        cacheClientes.remove(id);
        salvarTodosNoArquivo();
    }

   
    private void salvarTodosNoArquivo() {
        List<String> linhas = new ArrayList<>();
        for (JGR_Cliente c : cacheClientes.values()) {
            linhas.add(c.toString());
        }
        escritor.escreverTudo(ARQUIVO, linhas, manter);
    }


    private JGR_Cliente linhaParaObjeto(String linha) {
        try {
            String[] partes = linha.split(";");
            String[] dadosCliente = partes[0].split(",");

            JGR_Cliente c = new JGR_Cliente(dadosCliente[0], dadosCliente[1]);

            for (int i = 1; i < partes.length; i++) {
                String[] p = partes[i].split(",");
                if (p[0].equals("PR")) {
                    c.getPedidos().add(new JGR_PedidoPresencial(p[1], Double.parseDouble(p[2]), p[3]));
                } else if (p[0].equals("ON")) {
                    c.getPedidos().add(new JGR_PedidoOnline(p[1], Double.parseDouble(p[2]), Double.parseDouble(p[3])));
                }
            }
            return c;
        } catch (Exception e) {
            System.out.println("Linha inválida: " + linha);
            return null;
        }
    }

    public void exibirTodos() {
        List<JGR_Cliente> clientes = listarTodos();

        System.out.println("\n===== LISTA DE CLIENTES =====");

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (JGR_Cliente c : clientes) {
            System.out.println("\nID: " + c.getId() + " | Nome: " + c.getNome());

            if (c.getPedidos().isEmpty()) {
                System.out.println("  Sem pedidos.");
            } else {
                for (JGR_Pedido p : c.getPedidos()) {
                    if (p instanceof JGR_PedidoOnline po) {
                        System.out.println("  [Online]     ID: " + po.getIdPedido()
                            + " | Valor: R$" + po.getValor()
                            + " | Taxa: R$" + po.getTaxaEntrega());
                    } else if (p instanceof JGR_PedidoPresencial pp) {
                        System.out.println("  [Presencial] ID: " + pp.getIdPedido()
                            + " | Valor: R$" + pp.getValor()
                            + " | Atendente: " + pp.getAtendente());
                    }
                }
            }
        }
        System.out.println("\n==============================");
    }
}