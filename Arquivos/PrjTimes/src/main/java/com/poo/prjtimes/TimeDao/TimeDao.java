package com.poo.prjtimes.TimeDao;

// Importações de utilitários de leitura/escrita e modelos do sistema
import com.poo.prjtimes.Util.EscreverArquivo;
import com.poo.prjtimes.Util.LerArquivo;
import com.poo.prjtimes.models.Atacante;
import com.poo.prjtimes.models.Goleiro;
import com.poo.prjtimes.models.Jogador;
import com.poo.prjtimes.models.Time;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TimeDao {

    // Caminho fixo onde os dados dos times são armazenados
    private final String ARQUIVO = "C:\\Users\\julig\\Downloads\\Times.txt";

    // Define se o arquivo deve ser mantido (append) ou sobrescrito ao salvar
    private final boolean Manter = true;

    /**
     * Salva um objeto Time e sua lista de jogadores no arquivo TXT.
     * O formato utilizado é: NomeTime,ID;Tipo,Nome,Data,Estatistica;...
     */
    public void salvarTime(Time ti) {
        // Inicia a String com os dados básicos do Time
        String dados = ti.getNome() + "," + ti.getIdentificador();

        List<Jogador> listJogador = ti.getListaJogador();

        // Itera sobre os jogadores para concatenar seus dados na mesma linha
        for (Jogador j : listJogador) {
            // Verifica o tipo específico de jogador usando Pattern Matching (Java 14+)
            if (j instanceof Goleiro g) {
                dados += ";Goleiro," + j.getNome() + "," + j.getData_nasci() + "," + g.getNro_def();
            } else {
                // Caso não seja goleiro, assume-se que é Atacante (fazendo casting manual)
                Atacante at = (Atacante) j;
                dados += ";Atacante," + j.getNome() + "," + j.getData_nasci() + "," + at.getNro_gols();
            }
        }
        
        // Chama o utilitário para gravar a string montada no arquivo
        new EscreverArquivo().escrever(ARQUIVO, dados, Manter);
    }

    /**
     * Lê o arquivo de texto e reconstrói a lista de objetos Time.
     */
    public List<Time> buscarTime() {
        // Abre o leitor de arquivo
        BufferedReader br = new LerArquivo().Ler(ARQUIVO);
        if (br == null) {
            return null;
        }

        List<Time> lstTimes = new ArrayList<>();
        try {
            // Lê o arquivo linha por linha
            while (br.ready()) {
                // Divide a linha em partes: a primeira parte é o Time, as demais são Jogadores
                String itensString[] = br.readLine().split(";");
                
                // Trata os dados do Time (primeiro índice do array)
                String dados[] = itensString[0].split(",");
                Time ti = new Time(dados[0].trim(), dados[1].trim());

                if (itensString.length != 0) {
                    // Remove o primeiro elemento (que era o Time) para processar apenas os Jogadores
                    itensString = Arrays.copyOfRange(itensString, 1, itensString.length);

                    for (String item : itensString) {
                        String dadosJogador[] = item.split(",");
                        String tipo = dadosJogador[0];

                        // Instancia o tipo correto de Jogador e adiciona à lista do Time
                        if (tipo.equalsIgnoreCase("Atacante")) {
                            Atacante at = new Atacante(dadosJogador[1].trim(), dadosJogador[2].trim(), Integer.parseInt(dadosJogador[3].trim()));
                            ti.getListaJogador().add(at);
                        } else if (tipo.equalsIgnoreCase("Goleiro")) {
                            Goleiro g = new Goleiro(dadosJogador[1].trim(), dadosJogador[2].trim(), Integer.parseInt(dadosJogador[3].trim()));
                            ti.getListaJogador().add(g);
                        }
                    }
                    // Adiciona o time completo (com jogadores) à lista de retorno
                    lstTimes.add(ti);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace(); // Log de erro em caso de falha na leitura ou parsing
        }
        return lstTimes;
    }

    /**
     * Busca um time específico através do seu Identificador.
     * Utiliza um HashMap para indexar os times e facilitar a busca.
     */
    public Time buscarTime(String identificador) {
        BufferedReader br = new LerArquivo().Ler(ARQUIVO);
        if (br == null) {
            return null;
        }

        Map<String, Time> map = new HashMap<>();

        try {
            // Recupera todos os times e os coloca em um Map (Chave: ID, Valor: Objeto Time)
            List<Time> todas = buscarTime();
            for (Time ti : todas) {
                map.put(ti.getIdentificador(), ti);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        
        // Retorna o time correspondente ao ID ou null se não encontrado
        return map.get(identificador);
    }
}