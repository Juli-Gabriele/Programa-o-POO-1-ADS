package com.poo.jgr_sistemaescola.Models;

import java.util.List;

public class JGR_Curso {

    private int id_curso;
    private String nome;
    private int duracao;
    private List<JGR_Turma> turmas;

    public JGR_Curso() {}

    public JGR_Curso(int id_curso, String nome, int duracao) {
        this.id_curso = id_curso;
        this.nome = nome;
        this.duracao = duracao;
    }

    public int getId_curso() { return id_curso; }
    public void setId_curso(int id_curso) { this.id_curso = id_curso; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getDuracao() { return duracao; }
    public void setDuracao(int duracao) { this.duracao = duracao; }

    public List<JGR_Turma> getTurmas() { return turmas; }
    public void setTurmas(List<JGR_Turma> turmas) { this.turmas = turmas; }

    @Override
    public String toString() {
        return "ID: " + id_curso + " | Curso: " + nome + " | Duracao: " + duracao + " semestres";
    }
}
