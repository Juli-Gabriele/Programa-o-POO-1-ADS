/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.poo.jogorpg_personagens;


import com.poo.jogorpg_personagens.Interface.Voar;
import com.poo.jogorpg_personagens.Models.Grifo;
import com.poo.jogorpg_personagens.Models.Guerreiro;
import com.poo.jogorpg_personagens.Models.Mago;
import com.poo.jogorpg_personagens.Models.Personagem;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JogoRPG_Personagens {

    public static void main(String[] args) {

        Guerreiro guerreiro = new Guerreiro("Aragorn", 150);
        Mago mago = new Mago("Gandalf", 100);
        Grifo grifo = new Grifo("Bico-de-Ferro", 200);

        simularBatalha(guerreiro, mago);
        simularBatalha(mago, grifo);
        simularBatalha(grifo, guerreiro);

        List<Voar> patrulha = new ArrayList<>();
        patrulha.add(grifo);
        iniciarPatrulhaAerea(patrulha);

    }

    public static void simularBatalha(Personagem p1, Personagem p2) {
        System.out.println("|| INICIANDO BATALHA ||");

        System.out.println(p1.getNome() + " -- Vs --- " + p2.getNome() + "\n");

        p1.ataque();
        p2.receberDano(p1.getDano());

    }

    public static void iniciarPatrulhaAerea(List<Voar> patrulha) {

        System.out.println("Patrulha aerea iniciada!");
        for (Voar v : patrulha) {
            v.voar();

        }

    }

}
