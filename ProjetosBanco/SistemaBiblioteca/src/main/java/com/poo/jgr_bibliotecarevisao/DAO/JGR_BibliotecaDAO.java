/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_bibliotecarevisao.DAO;

import com.poo.jgr_bibliotecarevisao.Models.JGR_Aluno;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Emprestimo;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Emprestimo_Livro;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Livro_Acervo;
import com.poo.jgr_bibliotecarevisao.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_BibliotecaDAO {

    Connection conn;

    public JGR_BibliotecaDAO() {
        conn = new JGR_Conexao().conectar();
    }

    public JGR_Aluno ListarAluno(String email) {

        JGR_Aluno a = null;
        ResultSet rs;
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM aluno where email  = ? ");
            stmt.setString(1, email);

            rs = stmt.executeQuery();

            if (rs.next()) {
                a = getAluno(rs);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return a;
    }

    public JGR_Aluno getAluno(ResultSet rs) throws SQLException {
        JGR_Aluno a = new JGR_Aluno();
        a.setId(rs.getInt("id"));
        a.setNome(rs.getString("nome"));
        a.setEmail(rs.getString("email"));
        a.setCurso(rs.getString("curso"));
        return a;
    }

    public List<JGR_Emprestimo> listarEmprestimoPeloID(int id_aluno) throws SQLException {

        List<JGR_Emprestimo> list = new ArrayList<>();

        ResultSet rs;
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprestimo where id_aluno  = ? ");
            stmt.setInt(1, id_aluno);

            rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(getEmprestimo(rs));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public JGR_Emprestimo getEmprestimo(ResultSet rs) throws SQLException {
        JGR_Emprestimo e = new JGR_Emprestimo();

        e.setId(rs.getInt("id"));
        e.setStatus(rs.getString("status"));

        return e;
    }

    public void InsertEmprestimo_Livro(JGR_Emprestimo_Livro el) throws SQLException {

        String sql = "INSERT INTO emprestimo_livro  (id_emprestimo, id_livro, quantidade) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, el.getId_emprestimo().getId());
            stmt.setInt(2, el.getId_livro().getId());
            stmt.setInt(3, el.getQuantidade());
            stmt.executeUpdate();

        }
    }

    public void InsertEmprestimo(JGR_Emprestimo e) throws SQLException {

    String sql = "INSERT INTO emprestimo (status, id_aluno) VALUES (?, ?)";

    try (PreparedStatement stmt =
            conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setString(1, e.getStatus());
        stmt.setInt(2, e.getAluno().getId());

        stmt.executeUpdate();

        ResultSet rs = stmt.getGeneratedKeys();

        if (rs.next()) {
            e.setId(rs.getInt(1));
        }
    }
}
    public void UpdateLivroAcerto(JGR_Livro_Acervo l) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE livro_acervo  SET    qtd_disponivel =?  WHERE  id = ?");

            stmt.setDouble(1, l.getQuantidade_disponivel());
            stmt.setInt(2, l.getId());
            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public JGR_Livro_Acervo ListarLivroID(int id) {

        JGR_Livro_Acervo livro = null;

        ResultSet rs;
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM  livro_acervo where id  = ? ");
            stmt.setInt(1, id);

            rs = stmt.executeQuery();
            if (rs.next()) {
                livro = getLivro(rs);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return livro;
    }

    public JGR_Emprestimo ListarEmprestimoID(int id) {

        JGR_Emprestimo e = null;

        ResultSet rs;
        try {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM emprestimo where id  = ? ");
            stmt.setInt(1, id);

            rs = stmt.executeQuery();
            if (rs.next()) {
                e = getEmprestimo(rs);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return e;
    }

    public JGR_Livro_Acervo getLivro(ResultSet rs) throws SQLException {
        JGR_Livro_Acervo l = new JGR_Livro_Acervo();

        l.setId(rs.getInt("id"));
        l.setTitulo(rs.getString("titulo"));
        l.setAutor(rs.getString("autor"));
        l.setIsbn(rs.getString("isbn"));
        l.setGenero(rs.getString("genero"));
        l.setQuantidade_disponivel(rs.getInt("qtd_disponivel"));
        return l;
    }

    public void DeleteEmprestimoLivro(int id) {

        try {
            PreparedStatement stmt = conn.prepareStatement(" DELETE el from emprestimo_livro el "
                    + "JOIN emprestimo e on e.id = el.id_emprestimo "
                    + "WHERE e.id_aluno = ?");
            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void DeleteEmprestimo(int id_aluno) {

        try {
            PreparedStatement stmt = conn.prepareStatement("DELETE from emprestimo where id_aluno = ? ");
            stmt.setInt(1, id_aluno);

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }

    public void DeleteAluno(int id) {

        try {
            PreparedStatement stmt = conn.prepareStatement("DELETE from aluno where id = ? ");
            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

    }
}
