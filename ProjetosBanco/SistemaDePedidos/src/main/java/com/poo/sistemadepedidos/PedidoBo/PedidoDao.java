/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.sistemadepedidos.PedidoBo;

import com.poo.sistemadepedidos.Util.EscreverArquivo;
import com.poo.sistemadepedidos.Util.LerArquivo;
import com.poo.sistemadepedidos.models.Cliente;
import com.poo.sistemadepedidos.models.Pedido;
import com.poo.sistemadepedidos.models.Pessoa;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author julig
 */
public class PedidoDao {

    private final String Arquivo = "";

    final boolean Manter = true;

    public void salvar_pessoa(Cliente c) {

        String dados = "" + c.getNome() + "," + c.getCpf() + ",";

        ArrayList<Pedido> lista = c.getListPedidos();

        for (Pedido ped : lista) {

            dados = ";" + ped.getId() + "," + ped.getDescricao() + "," + ped.getValor();

        }

        EscreverArquivo escrever = new EscreverArquivo();
        escrever.escrever(Arquivo, dados, Manter);

    }

    public ArrayList<Cliente> buscarPedidos() {

        // Se não conseguiu abrir o arquivo, retorna null 
        BufferedReader br = new LerArquivo().ler(Arquivo);

        if (br == null) {
            return null;

        }
        // Lista que vai armazenar todas as pessoas
        ArrayList<Cliente> list = new ArrayList<>();

        try {
            while (br.ready()) {

                String itensString[] = br.readLine().split(";");

                if (itensString.length != 0) {
                    String dadosCliente[] = itensString[0].split(",");
                    Cliente c = new Cliente(dadosCliente[0].trim(), dadosCliente[1].trim(), dadosCliente[2].trim());
                    list.add(c);
                }

                if (itensString.length != 1) {

                    itensString = Arrays.copyOfRange(itensString, 1, itensString.length);

                    ArrayList<Pedido> pedidos = new ArrayList<>();

                    for (String item : itensString) {

                        String dadosPedidos[] = itensString[0].split(",");
                        Pedido p = new Pedido(Integer.parseInt(dadosPedidos[0].trim()), dadosPedidos[1].trim(), Double.parseDouble(dadosPedidos[2].trim()));
                            
                        pedidos.add(p);
                    }

                }

            }
        } catch (IOException e) {

            e.printStackTrace();
        }

        return list;

    }


        public Cliente buscarClienteCpf (String cpf){ 
            
             BufferedReader br = new LerArquivo().ler(Arquivo);
        if(br == null)
        {
            return null;
        }
            
           
        Map <String, Cliente> map = new HashMap<>();
        
        
            try {
            while (br.ready()) {

                String itensString[] = br.readLine().split(";");

                if (itensString.length != 0) {
                    String dadosCliente[] = itensString[0].split(",");
                    Cliente c = new Cliente(dadosCliente[0].trim(), dadosCliente[1].trim(), dadosCliente[2].trim());
                    
                    map.put(c.getCpf(), c);
                }

                if (itensString.length != 1) {

                    itensString = Arrays.copyOfRange(itensString, 1, itensString.length);

                    ArrayList<Pedido> pedidos = new ArrayList<>();

                    for (String item : itensString) {

                        String dadosPedidos[] = itensString[0].split(",");
                        Pedido p = new Pedido(Integer.parseInt(dadosPedidos[0].trim()), dadosPedidos[1].trim(), Double.parseDouble(dadosPedidos[2].trim()));

                      
                    }

                }

            }
        } catch (IOException e) {

            e.printStackTrace();
        }

                return map.get(cpf);
        }
}
