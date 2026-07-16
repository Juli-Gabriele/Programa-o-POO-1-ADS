package com.poo.jgr_sistemaescola.Models;

import java.util.List;

public class JGR_Aluno {

    private int id_aluno;
    private String nome;
    private String matricula;
    private int id_turma;
    private JGR_Turma turma;
    private List<JGR_Nota> notas;

    public JGR_Aluno() {}

    public JGR_Aluno(int id_aluno, String nome, String matricula, int id_turma) {
        this.id_aluno = id_aluno;
        this.nome = nome;
        this.matricula = matricula;
        this.id_turma = id_turma;
    }

    public int getId_aluno() { return id_aluno; }
    public void setId_aluno(int id_aluno) { this.id_aluno = id_aluno; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public int getId_turma() { return id_turma; }
    public void setId_turma(int id_turma) { this.id_turma = id_turma; }

    public JGR_Turma getTurma() { return turma; }
    public void setTurma(JGR_Turma turma) { this.turma = turma; }

    public List<JGR_Nota> getNotas() { return notas; }
    public void setNotas(List<JGR_Nota> notas) { this.notas = notas; }

    @Override
    public String toString() {
        return "ID: " + id_aluno + " | Aluno: " + nome + " | Matricula: " + matricula;
    }
}
