package com.poo.prjclinicaveterinaria.Util;

import com.poo.prjclinicaveterinaria.models.Animal;
import com.poo.prjclinicaveterinaria.models.Cliente;
import com.poo.prjclinicaveterinaria.models.Veterinario;

import java.io.BufferedReader;
import java.util.ArrayList;

public class ManterDados {


        private final String CAMINHO = "C:\\Users\\julig\\OneDrive\\Área de Trabalho\\ClinicaVet.txt";

        public void salvarTudo(ArrayList<Cliente> clientes) {
            // Toda vez que salvar, vamos sobrescrever para não duplicar (manter = false)
            boolean manter = false;
            EscreverArquivo escritor = new EscreverArquivo();

            for (Cliente c : clientes) {
                // Parte 1: Dados do Cliente
                String linha = c.getNome() + "," + c.getCpf() + "," + c.getEndereco() + "," + c.getDataCadatro();

                // Parte 2: Dados dos Animais (separados por ;)
                for (Animal a : c.getAnimais()) {
                    linha += ";" + a.getNome() + "," + a.getEspecie() + "," + a.getIdade();
                }

                escritor.escrever(CAMINHO, linha, manter);
                manter = true; // Os próximos clientes a gente "mantém" no arquivo
            }
        }

        public ArrayList<Cliente> carregarTudo() {
            ArrayList<Cliente> listaClientes = new ArrayList<>();
            BufferedReader br = new LerArquivo().Ler(CAMINHO);

            if (br == null) return listaClientes;

            try {
                String linha;
                while ((linha = br.readLine()) != null) {
                    String[] partes = linha.split(";");

                    // Extrair Cliente (está na posição 0)
                    String[] dadosCliente = partes[0].split(",");
                    Cliente c = new Cliente(dadosCliente[0], dadosCliente[1], dadosCliente[2], dadosCliente[3]);

                    // Extrair Animais (se houver, começam da posição 1 em diante)
                    for (int i = 1; i < partes.length; i++) {
                        String[] dadosAnimal = partes[i].split(",");
                        // Criamos o animal (como o arquivo não salva o veterinário objeto,
                        // aqui vamos setar como o primeiro da lista ou null por padrão)
                        Animal a = new Animal(dadosAnimal[0], dadosAnimal[1], Integer.parseInt(dadosAnimal[2]), null);
                        c.adicionarAnimal(a);
                    }
                    listaClientes.add(c);
                }
                br.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return listaClientes;
        }
    }

