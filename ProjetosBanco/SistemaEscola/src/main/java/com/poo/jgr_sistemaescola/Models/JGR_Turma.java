package com.poo.jgr_sistemaescola.Models;

import java.util.List;

public class JGR_Turma {

    private int id_turma;
    private String nome;
    private String periodo;
    private int id_curso;
    private JGR_Curso curso;
    private List<JGR_Aluno> alunos;

    public JGR_Turma() {}

    public JGR_Turma(int id_turma, String nome, String periodo, int id_curso) {
        this.id_turma = id_turma;
        this.nome = nome;
        this.periodo = periodo;
        this.id_curso = id_curso;
    }

    public int getId_turma() { return id_turma; }
    public void setId_turma(int id_turma) { this.id_turma = id_turma; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }

    public int getId_curso() { return id_curso; }
    public void setId_curso(int id_curso) { this.id_curso = id_curso; }

    public JGR_Curso getCurso() { return curso; }
    public void setCurso(JGR_Curso curso) { this.curso = curso; }

    public List<JGR_Aluno> getAlunos() { return alunos; }
    public void setAlunos(List<JGR_Aluno> alunos) { this.alunos = alunos; }

    @Override
    public String toString() {
        return "ID: " + id_turma + " | Turma: " + nome + " | Periodo: " + periodo;
    }
}
