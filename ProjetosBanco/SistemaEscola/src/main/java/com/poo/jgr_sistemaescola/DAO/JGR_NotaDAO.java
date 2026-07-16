package com.poo.jgr_sistemaescola.DAO;

import com.poo.jgr_sistemaescola.Models.JGR_Aluno;
import com.poo.jgr_sistemaescola.Models.JGR_Nota;
import com.poo.jgr_sistemaescola.Util.JGR_Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JGR_NotaDAO {

    private Connection conn;

    public JGR_NotaDAO() {
        conn = new JGR_Conexao().conectar();
    }

    public List<JGR_Nota> listarPorAluno(int idAluno) {
        List<JGR_Nota> lst = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM nota WHERE id_aluno = ? ORDER BY disciplina");
            ps.setInt(1, idAluno);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lst.add(getNota(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lst;
    }

    public boolean atualizarNota(int idNota, double novoValor) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE nota SET valor = ? WHERE id_nota = ?");
            ps.setDouble(1, novoValor);
            ps.setInt(2, idNota);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public JGR_Nota getNota(ResultSet rs) throws SQLException {
        return new JGR_Nota(
            rs.getInt("id_nota"),
            rs.getString("disciplina"),
            rs.getDouble("valor"),
            rs.getInt("id_aluno")
        );
    }
}
