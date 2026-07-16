/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_restaurante;

import com.poo.jgr_restaurante.Util.JGR_EscreverArquivo;
import com.poo.jgr_restaurante.Util.JGR_LerArquivo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author julig
 */
public class JGR_RestauranteDAO {
    private final String ARQUIVO = "C:\\Users\\julig\\OneDrive\\Área de Trabalho\\Restaurante.txt";
    private final boolean manter = false;

    private JGR_LerArquivo leitor = new JGR_LerArquivo();
    private JGR_EscreverArquivo escritor = new JGR_EscreverArquivo();
    private Map<String, JGR_Restaurantes > cacheRestaurante = new HashMap<>();
    
     public void carregarParaMemoria() {
      cacheRestaurante.clear();
        List<String> linhas = leitor.lerTudo(ARQUIVO);
        for (String s : linhas) {
            JGR_Restaurantes b = linhaParaObjeto(s);
            if (b != null) cacheRestaurante.put(b.getId(), b);
        }
     }
        
        private JGR_Restaurantes linhaParaObjeto(String linha) {
        try {
            String[] partes = linha.split(";");
            String[] dadosRestaurante = partes[0].split(",");

            JGR_Restaurantes r = new JGR_Restaurantes(dadosRestaurante[1], dadosRestaurante[0]);

            for (int i = 1; i < partes.length; i++) {
                String[] p = partes[i].split(",");
                if (p[0].equals("QUE")) {
                    r.getPratos().add(new JGR_Quente(p[1], p[2], Integer.parseInt(p[3])));
                } else if (p[0].equals("FRI")) {
                    r.getPratos().add(new JGR_Frio (p[1],p[2],p[3]));
                }
            }
            return r;
        } catch (Exception e) {
            System.out.println("Linha inválida: " + linha);
            return null;
        }
        }
        
           public JGR_Restaurantes buscarPorId(String id) {
            if (cacheRestaurante.isEmpty()) carregarParaMemoria();
            return cacheRestaurante.get(id);
        }
        
          public void excluir(String id) {
            cacheRestaurante.remove(id);
            salvarTodosNoArquivo();
    }
          
           private void salvarTodosNoArquivo() {
            List<String> linhas = new ArrayList<>();
            for (JGR_Restaurantes r : cacheRestaurante.values()) {
                linhas.add(r.toString());
            }
            escritor.escreverTudo(ARQUIVO, linhas, manter);
        }
        
    }
    
    

