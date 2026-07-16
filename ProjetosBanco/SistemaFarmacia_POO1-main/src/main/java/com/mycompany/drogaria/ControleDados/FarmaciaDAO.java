/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.drogaria.ControleDados;

import com.mycompany.drogaria.models.Produto;
import com.mycompany.drogaria.models.Medicamento;
import com.mycompany.drogaria.models.Cosmetico;
import com.mycompany.drogaria.models.Farmacia;
import java.io.BufferedReader;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author GHOST
 */
public class FarmaciaDAO {

    private final String ARQUIVO = "C:\\Users\\GHOST\\Farmacia.txt";
    private final boolean Manter = false;

    public Farmacia farm;

    public void salvarEmArquivo() {
        EscreverArquivo ea = new EscreverArquivo();
        String dados = farm.toString();
        for (Produto produto : farm.getProdutos()) {
            dados = dados + produto.toString();
        }
        ea.escrever(ARQUIVO, dados, Manter);

    }

    public Farmacia BuscarEmArquivo() {

        BufferedReader br = new LerArquivo().ler(ARQUIVO);
        if (br == null) {
            return null;
        }

        Farmacia farm = null;

        try {
            String linha;

            while ((linha = br.readLine()) != null) {

                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] itensString = linha.split(";");

                // FARMÁCIA
                String[] objFarmacia = itensString[0].split(",");

                String nome = objFarmacia[0].split(":")[1].trim();
                String cnpj = objFarmacia[1].split(":")[1].trim();

                farm = new Farmacia(nome, cnpj);

                // PRODUTOS
                if (itensString.length > 1) {

                    List<Produto> lstProdutos = new LinkedList<>();

                    for (int i = 1; i < itensString.length; i++) {

                        String[] objProduto = itensString[i].split(",");

                        if (getValor(objProduto[0]).equals("M")) {

                            Medicamento m = new Medicamento(
                                    getValor(objProduto[1]), // nome
                                    Double.parseDouble(getValor(objProduto[2])), // preco
                                    Integer.parseInt(getValor(objProduto[3])), // codigo
                                    getValor(objProduto[4]), // validade
                                    Boolean.parseBoolean(getValor(objProduto[5])), // controlado
                                    getValor(objProduto[6]) // tarja
                            );

                            lstProdutos.add(m);

                        } else {

                            Cosmetico c = new Cosmetico(
                                    getValor(objProduto[1]), // nome
                                    Double.parseDouble(getValor(objProduto[2])), // preco
                                    Integer.parseInt(getValor(objProduto[3])), // codigo
                                    getValor(objProduto[4]), // marca
                                    getValor(objProduto[5]), // validade
                                    getValor(objProduto[6]), // tipo
                                    getValor(objProduto[7]) // categoria
                            );

                            lstProdutos.add(c);
                        }
                    }

                    farm.setListProdutos(lstProdutos);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return farm;
    }

    private String getValor(String campo) {//função para remover antes do :
        return campo.split(":")[1].trim();
    }
}
