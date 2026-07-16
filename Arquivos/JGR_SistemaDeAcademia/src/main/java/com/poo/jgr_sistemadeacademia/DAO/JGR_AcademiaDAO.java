/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_sistemadeacademia.DAO;

import com.poo.jgr_sistemadeacademia.Models.JGR_Academia;
import com.poo.jgr_sistemadeacademia.Models.JGR_AcademiaOn;
import com.poo.jgr_sistemadeacademia.Models.JGR_AcademiaPr;
import com.poo.jgr_sistemadeacademia.Util.JGR_EscreverArquivo;
import com.poo.jgr_sistemadeacademia.Util.JGR_LerArquivo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author julig
 */
public class JGR_AcademiaDAO {
    
    
     private final String ARQUIVO = "C:\\Users\\julig\\Downloads\\Academia.txt";
    private final boolean manter = false;

    private JGR_LerArquivo leitor = new JGR_LerArquivo();
    private JGR_EscreverArquivo escritor = new JGR_EscreverArquivo();
    private Map<String, JGR_Academia > cacheAcademia = new HashMap<>();
    
    public void carregarParaMemoria() {
       cacheAcademia.clear();
        List<String> linhas = leitor.lerTudo(ARQUIVO);
        for (String s : linhas) {
            JGR_Academia a = linhaParaObjeto(s);
            if (a != null)cacheAcademia.put(a.getCodigo(), a);
        }
    }

    private JGR_Academia linhaParaObjeto(String linha ) {
      
         try {
            String[] partes = linha.split(";");
            String[] dadosAcademia = partes[0].split(",");

            JGR_Academia a = new JGR_Academia(dadosAcademia[0], dadosAcademia[1]);
       
         
          for (int i = 1; i < partes.length; i++) {
                String[] p = partes[i].split(",");
                if (p[0].equals("PRE")) {
                    a.getModa().add((new JGR_AcademiaPr(p[1], p[2],p[3])));
                } else if (p[0].equals("ONl")) {
                     a.getModa().add(new JGR_AcademiaOn(p[1],p[2],p[3]));
                }
            }
            return a;
    } catch (Exception e) {
            System.out.println("Linha inválida: " + linha);
            return null;
        }
      
    }
    
     public JGR_Academia buscarPorId(String cod) {
            if (cacheAcademia.isEmpty()) carregarParaMemoria();
            return cacheAcademia.get(cod);
        }
    
  
        public void editar(JGR_Academia AcademiaEditado) {
            cacheAcademia.put(AcademiaEditado.getCodigo(), AcademiaEditado);
            salvarTodosNoArquivo();
        }
        private void salvarTodosNoArquivo() {
            List<String> linhas = new ArrayList<>();
            for (JGR_Academia a : cacheAcademia.values()) {
                linhas.add(a.toString());
            }
            escritor.escreverTudo(ARQUIVO, linhas, manter);
        }
}
