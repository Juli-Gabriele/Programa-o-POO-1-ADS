package com.poo.jgr_sistemaescola.Models;

public class JGR_Nota {

    private int id_nota;
    private String disciplina;
    private double valor;
    private int id_aluno;
    private JGR_Aluno aluno;

    public JGR_Nota() {}

    public JGR_Nota(int id_nota, String disciplina, double valor, int id_aluno) {
        this.id_nota = id_nota;
        this.disciplina = disciplina;
        this.valor = valor;
        this.id_aluno = id_aluno;
    }

    public int getId_nota() { return id_nota; }
    public void setId_nota(int id_nota) { this.id_nota = id_nota; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public int getId_aluno() { return id_aluno; }
    public void setId_aluno(int id_aluno) { this.id_aluno = id_aluno; }

    public JGR_Aluno getAluno() { return aluno; }
    public void setAluno(JGR_Aluno aluno) { this.aluno = aluno; }

    @Override
    public String toString() {
        return "ID: " + id_nota + " | Disciplina: " + disciplina + " | Nota: " + valor;
    }
}
