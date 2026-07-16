/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_fazenda.DAO;

import com.poo.jgr_fazenda.Util.JGR_EscreverArquivo;
import com.poo.jgr_fazenda.Util.JGR_LerArquivo;
import com.poo.jgr_fazenda.models.JGR_Agricultura;
import com.poo.jgr_fazenda.models.JGR_Fazendas;
import com.poo.jgr_fazenda.models.JGR_Pecuaria;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author julig
 */
public class JGR_FazendaDAO {
     private final String ARQUIVO = "C:\\Users\\julig\\OneDrive\\Área de Trabalho\\Fazenda.txt";
    private final boolean manter = false;

    private JGR_LerArquivo leitor = new JGR_LerArquivo();
    private JGR_EscreverArquivo escritor = new JGR_EscreverArquivo();
    private Map<String, JGR_Fazendas > cacheFaz = new HashMap<>();
    
     public void carregarParaMemoria() {
      cacheFaz.clear();
        List<String> linhas = leitor.lerTudo(ARQUIVO);
        for (String s : linhas) {
            JGR_Fazendas f = linhaParaObjeto(s);
            if (f != null) cacheFaz.put(f.getCnpj(), f);
        }
     }
     
     
      private JGR_Fazendas linhaParaObjeto(String linha) {
        try {
            String[] p = linha.split(";");
            

            JGR_Fazendas f = new JGR_Fazendas(p[0], p[1]);

            for (int i = 2; i < p.length; i++) {
                
                if (p[i].equals("AGRICULTURA")) {
                    f.getAtv().add(new JGR_Agricultura(p[ i + 1], p[ 1 + 2],p[1  + 3],p[ i + 4]));
                } else if (p[i].equals("PECUARIA")) {
                  f.getAtv().add(new JGR_Pecuaria(p[i + 1], p[  i + 2],p[ i + 3],p[i+ 4]));

                }
            }
            return f;
        } catch (Exception e) {
            System.out.println("Linha inválida: " + linha);
            return null;
        }
        }
      
         public JGR_Fazendas buscarPorId(String id) {
            if (cacheFaz.isEmpty()) carregarParaMemoria();
            return cacheFaz.get(id);
        }
        
          public void excluir(String id) {
            cacheFaz.remove(id);
            salvarTodosNoArquivo();
    }
          
           private void salvarTodosNoArquivo() {
            List<String> linhas = new ArrayList<>();
            for (JGR_Fazendas f : cacheFaz.values()) {
                linhas.add(f.toString());
            }
            escritor.escreverTudo(ARQUIVO, linhas, manter);
        }
        
    }




