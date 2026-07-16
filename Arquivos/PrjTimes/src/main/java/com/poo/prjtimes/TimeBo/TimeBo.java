/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prjtimes.TimeBo;

import com.poo.prjtimes.TimeDao.TimeDao;
import com.poo.prjtimes.models.Atacante;
import com.poo.prjtimes.models.Goleiro;
import com.poo.prjtimes.models.Jogador;
import com.poo.prjtimes.models.Time;
import java.util.List;

/**
 *
 * @author julig
 */
public class TimeBo {
    
    TimeDao tDAO;

    public TimeBo() {
        tDAO = new TimeDao();
    }

    public void salvarTime(Time t) {

    if (t.getIdentificador() == null || t.getIdentificador().trim().length() != 10) {
        System.out.println("Identificador inválido!");
        return;
    }

    // 🔥 VERIFICA DUPLICIDADE
    Time existente = buscarTime(t.getIdentificador());

    if (existente != null) {
        System.out.println("Já existe um time com esse identificador!");
        return;
    }

    tDAO.salvarTime(t);
}
    public List<Time> buscarTime() {
        return tDAO.buscarTime();
    }

    public Time buscarTime(String identificador) {
        return tDAO.buscarTime(identificador);
    }

    public void mostrarDados(List<Time> lstT) {
        if (lstT.isEmpty()) {
            System.out.println("Nenhum time cadastrado.");
            return;
        }

        for (Time t : lstT) {
            printDadosTime(t);
            System.out.println("**************************************************");

            for (Jogador j : t.getListaJogador()) {
                printDadosJogador(j);
                System.out.println("-----------------");
            }
        }
    }

    public void mostrarDados(Time t) {
        if (t == null) {
            System.out.println("Nenhum time cadastrado.");
            return;
        }

        printDadosTime(t);
        System.out.println("**************************************************");

        if (!t.getListaJogador().isEmpty()) {
            for (Jogador j : t.getListaJogador()) {
                printDadosJogador(j);
                System.out.println("-----------------");
            }
        }
    }

    private void printDadosTime(Time t) {
        System.out.println("Nome: " + t.getNome());
        System.out.println("Identificador: " + t.getIdentificador());
    }

    private void printDadosJogador(Jogador j) {
        System.out.println("Nome: " + j.getNome());
        System.out.println("Data Nascimento: " + j.getData_nasci());

        if (j instanceof Goleiro) {
            Goleiro g = (Goleiro) j;
            System.out.println("Tipo: Goleiro");
            System.out.println("Número de Defesas: " + g.getNro_def());

        } else if (j instanceof Atacante) {
            Atacante a = (Atacante) j;
            System.out.println("Tipo: Atacante");
            System.out.println("Número de Gols: " + a.getNro_gols());
        }
    }
}


