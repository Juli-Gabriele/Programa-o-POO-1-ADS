/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_pessoaveiculo.DAO;

import com.poo.jgr_pessoaveiculo.Util.JGR_EscreverArquivo;
import com.poo.jgr_pessoaveiculo.Util.JGR_LerArquivo;
import com.poo.jgr_pessoaveiculo.models.JGR_Fisica;
import com.poo.jgr_pessoaveiculo.models.JGR_Juridica;
import com.poo.jgr_pessoaveiculo.models.JGR_Proprietario;
import com.poo.jgr_pessoaveiculo.models.JGR_Veiculos;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author julig
 */
public class JGR_ProprietárioDAO {

    private final String ARQUIVO = "C:\\Users\\julig\\OneDrive\\Área de Trabalho\\VeiculoPessoa.txt";
    private final boolean manter = false;

    private JGR_LerArquivo leitor = new JGR_LerArquivo();
    private JGR_EscreverArquivo escritor = new JGR_EscreverArquivo();
    private Map<String, JGR_Proprietario> cachePro = new HashMap<>();

    public void carregarParaMemoria() {
        cachePro.clear();
        List<String> linhas = leitor.lerTudo(ARQUIVO);
        for (String s : linhas) {
            JGR_Proprietario p = linhaParaObjeto(s);
            if (p != null) {
                cachePro.put(p.getId(), p);
            }
        }
    }

    private JGR_Proprietario linhaParaObjeto(String linha) {
        try {
            String[] partes = linha.split(";");
            String[] dadosP = partes[0].split(",");

            JGR_Proprietario dono;

            /* SE caso vier o ID antes de PF 
            
             String[] dadosP = partes[0].split(",");

            if (dadosP[1].equals("PF")) {     // índice 1 agora
            dono = new JGR_Fisica(dadosP[0], dadosP[2], dadosP[3]); // id, nome, cpf
            } else {
             dono = new JGR_Juridica(dadosP[0], dadosP[2], dadosP[3]); // id, nome, cnpj
            }*/
            
            
            if (dadosP[0].equals("PF")) {
                dono = new JGR_Fisica(dadosP[1], dadosP[2], dadosP[3]);
            } else {
                dono = new JGR_Juridica(dadosP[1], dadosP[2], dadosP[3]);

            }
            for (int i = 1; i < partes.length; i++) {

                String[] v = partes[i].split(",");
                dono.getVeiculo().add(new JGR_Veiculos(v[0], v[1], Integer.parseInt(v[2])));
            }

            return dono;

        } catch (Exception e) {
            System.out.println("Linha inválida: " + linha);
            return null;
        }

    }

    public JGR_Proprietario buscarPorId(String id) {
        if (cachePro.isEmpty()) {
            carregarParaMemoria();
        }
        return cachePro.get(id);
    }

    public void excluir(String id) {
        cachePro.remove(id);
        salvarTodosNoArquivo();
    }

    public void editar(JGR_Proprietario ProprietarioEditado) {
        cachePro.put(ProprietarioEditado.getId(), ProprietarioEditado);
        salvarTodosNoArquivo();
    }

    private void salvarTodosNoArquivo() {
        List<String> linhas = new ArrayList<>();
        for (JGR_Proprietario p : cachePro.values()) {
            linhas.add(p.gerarLinhaAquivo());
        }
        escritor.escreverTudo(ARQUIVO, linhas, manter);
    }

    public List<JGR_Proprietario> listarTodos() {
        if (cachePro.isEmpty()) {
            carregarParaMemoria();
        }
        return new ArrayList<>(cachePro.values());
    }

}
