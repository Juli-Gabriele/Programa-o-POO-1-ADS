package com.poo.jgr_sistemaescola.BO;

import com.poo.jgr_sistemaescola.DAO.JGR_CursoDAO;
import com.poo.jgr_sistemaescola.DAO.JGR_NotaDAO;
import com.poo.jgr_sistemaescola.Models.JGR_Curso;
import java.util.List;

public class JGR_EscolaBO {

    private JGR_CursoDAO cursoDao = new JGR_CursoDAO();
    private JGR_NotaDAO  notaDao  = new JGR_NotaDAO();

    public List<JGR_Curso> listarTodosCursos() {
        return cursoDao.listarTodos();
    }

    public List<JGR_Curso> listarCursoCompleto(String nomeCurso) {
        return cursoDao.listarCursoCompleto(nomeCurso);
    }

    public boolean atualizarNota(int idNota, double novoValor) {
        return notaDao.atualizarNota(idNota, novoValor);
    }
}
