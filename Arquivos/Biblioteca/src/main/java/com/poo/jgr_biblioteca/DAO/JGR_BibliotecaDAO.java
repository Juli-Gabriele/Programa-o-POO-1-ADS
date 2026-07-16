package com.poo.jgr_biblioteca.DAO;
import com.poo.jgr_biblioteca.Models.JGR_Bibliotecas;
import com.poo.jgr_biblioteca.Models.JGR_Bibliotecas;
import com.poo.jgr_biblioteca.Models.JGR_Livro;
import com.poo.jgr_biblioteca.Models.JGR_LivroDigital;
import com.poo.jgr_biblioteca.Models.JGR_LivroDigital;
import com.poo.jgr_biblioteca.Models.JGR_LivroFisico;
import com.poo.jgr_biblioteca.Models.JGR_LivroFisico;
import com.poo.jgr_biblioteca.UtIl.JGR_EscreverArquivo;
import com.poo.jgr_biblioteca.UtIl.JGR_LerArquivo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JGR_BibliotecaDAO {

    private final String ARQUIVO = "C:\\Users\\julig\\Downloads\\Biblioteca.txt";
    private final boolean manter = false;

    private JGR_LerArquivo leitor = new JGR_LerArquivo();
    private JGR_EscreverArquivo escritor = new JGR_EscreverArquivo();
    private Map<String, JGR_Bibliotecas > cacheBibliotecas = new HashMap<>();

    public void carregarParaMemoria() {
        cacheBibliotecas.clear();
        List<String> linhas = leitor.lerTudo(ARQUIVO);
        for (String s : linhas) {
            JGR_Bibliotecas b = linhaParaObjeto(s);
            if (b != null) cacheBibliotecas.put(b.getId(), b);
        }
    }
    private JGR_Bibliotecas linhaParaObjeto(String linha) {
        try {
            String[] partes = linha.split(";");
            String[] dadosBiblioteca = partes[0].split(",");

            JGR_Bibliotecas b = new JGR_Bibliotecas(dadosBiblioteca[1], dadosBiblioteca[0]);

            for (int i = 1; i < partes.length; i++) {
                String[] p = partes[i].split(",");
                if (p[0].equals("FIS")) {
                    b.getLivro().add(new JGR_LivroFisico(p[1], p[2],p[3]));
                } else if (p[0].equals("DIG")) {
                    b.getLivro().add(new JGR_LivroDigital(p[1],p[2],p[3]));
                }
            }
            return b;
        } catch (Exception e) {
            System.out.println("Linha inválida: " + linha);
            return null;
        }
      
    }
        public JGR_Bibliotecas buscarPorId(String id) {
            if (cacheBibliotecas.isEmpty()) carregarParaMemoria();
            return cacheBibliotecas.get(id);
        }
        
          public void excluir(String id) {
            cacheBibliotecas.remove(id);
            salvarTodosNoArquivo();
    }
       
        public void editar(JGR_Bibliotecas BibliotecaEditado) {
            cacheBibliotecas.put(BibliotecaEditado.getId(), BibliotecaEditado);
            salvarTodosNoArquivo();
        }
        private void salvarTodosNoArquivo() {
            List<String> linhas = new ArrayList<>();
            for (JGR_Bibliotecas b : cacheBibliotecas.values()) {
                linhas.add(b.toString());
            }
            escritor.escreverTudo(ARQUIVO, linhas, manter);
        }

     public List<JGR_Bibliotecas> listarTodos() {
        if (cacheBibliotecas.isEmpty()) carregarParaMemoria();
        return new ArrayList<>(cacheBibliotecas.values());
    }

    public void exibirTodos() {
        List<JGR_Bibliotecas> Biblioteca = listarTodos();

        System.out.println("\n===== LISTA DE Biblioteca =====");

        if (Biblioteca.isEmpty()) {
            System.out.println("Nenhum Biblioteca adastrado.");
            return;
        }

        for (JGR_Bibliotecas b : Biblioteca) {
            System.out.println("\nID: " + b.getId() + " Nome: " + b.getNome());

            if (b.getLivro().isEmpty()) {
                System.out.println("  Sem pedidos.");
            } else {
                for (JGR_Livro l : b.getLivro()) {
                    if (l  instanceof JGR_LivroFisico lf) {
                        System.out.println("  Fisico Nome " + lf.getNome() +  "Autor " + lf.getAutor() + "Corredor" + lf.getCorredor());
                            
                    } else if (l instanceof JGR_LivroDigital ld) {
                        System.out.println(" Digital  "  +  ld.getNome() + "Autor " 
                                + ld.getAutor() + "Formato " + ld.getFormato());
                    }
                }
            }
        }
        System.out.println("\n==============================");
    }
}


