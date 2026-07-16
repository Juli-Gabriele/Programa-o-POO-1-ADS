package com.poo.jgr_sistemaescola.DAO;

import com.poo.jgr_sistemaescola.Models.*;
import com.poo.jgr_sistemaescola.Util.JGR_Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JGR_CursoDAO {

    private Connection conn;
    private JGR_NotaDAO notaDao;

    public JGR_CursoDAO() {
        conn = new JGR_Conexao().conectar();
        notaDao = new JGR_NotaDAO();
    }

    // ── Listar todos os cursos simples ──────────────────────────────────────
    public List<JGR_Curso> listarTodos() {
        List<JGR_Curso> lst = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM curso ORDER BY nome");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lst.add(getCurso(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lst;
    }

    // ── Consulta completa: Curso -> Turma -> Aluno -> Nota ──────────────────
    public List<JGR_Curso> listarCursoCompleto(String nomeCurso) {
        List<JGR_Curso> lstCurso = new ArrayList<>();
        JGR_Curso curso = null;
        JGR_Turma turma = null;
        JGR_Aluno aluno = null;
        List<JGR_Turma> lstTurma = null;
        List<JGR_Aluno> lstAluno = null;

        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT c.id_curso, c.nome AS nome_curso, c.duracao, " +
                "       t.id_turma, t.nome AS nome_turma, t.periodo, " +
                "       a.id_aluno, a.nome AS nome_aluno, a.matricula " +
                "FROM curso c " +
                "JOIN turma t ON t.id_curso = c.id_curso " +
                "JOIN aluno a ON a.id_turma = t.id_turma " +
                "WHERE c.nome = ? " +
                "ORDER BY c.id_curso, t.id_turma, a.id_aluno");
            ps.setString(1, nomeCurso);
            ResultSet rs = ps.executeQuery();

            int idCursoAtual = 0;
            int idTurmaAtual = 0;

            while (rs.next()) {
                // Novo curso
                if (rs.getInt("id_curso") != idCursoAtual) {
                    curso = new JGR_Curso(
                        rs.getInt("id_curso"),
                        rs.getString("nome_curso"),
                        rs.getInt("duracao"));
                    lstTurma = new ArrayList<>();
                    curso.setTurmas(lstTurma);
                    lstCurso.add(curso);
                    idCursoAtual = curso.getId_curso();
                    idTurmaAtual = 0;
                }
                // Nova turma
                if (rs.getInt("id_turma") != idTurmaAtual) {
                    turma = new JGR_Turma(
                        rs.getInt("id_turma"),
                        rs.getString("nome_turma"),
                        rs.getString("periodo"),
                        rs.getInt("id_curso"));
                    lstAluno = new ArrayList<>();
                    turma.setAlunos(lstAluno);
                    lstTurma.add(turma);
                    idTurmaAtual = turma.getId_turma();
                }
                // Aluno + notas
                aluno = new JGR_Aluno(
                    rs.getInt("id_aluno"),
                    rs.getString("nome_aluno"),
                    rs.getString("matricula"),
                    rs.getInt("id_turma"));
                // Busca notas do aluno (query separada)
                aluno.setNotas(notaDao.listarPorAluno(aluno.getId_aluno()));
                lstAluno.add(aluno);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lstCurso;
    }

    public JGR_Curso getCurso(ResultSet rs) throws SQLException {
        return new JGR_Curso(
            rs.getInt("id_curso"),
            rs.getString("nome"),
            rs.getInt("duracao")
        );
    }
}
