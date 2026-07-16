/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.jgr_bibliotecarevisao.BO;

import com.poo.jgr_bibliotecarevisao.DAO.JGR_BibliotecaDAO;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Aluno;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Emprestimo;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Emprestimo_Livro;
import com.poo.jgr_bibliotecarevisao.Models.JGR_Livro_Acervo;
import com.poo.jgr_bibliotecarevisao.Util.JGR_Conexao;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author julig
 */
public class JGR_bibliotecaBO {
    Connection conn;
     JGR_BibliotecaDAO dao =  new JGR_BibliotecaDAO();

    public JGR_bibliotecaBO() {
        
        conn = new JGR_Conexao().conectar();
    }
    


      public JGR_Aluno ListarAluno(String  email) {
    
         return  dao.ListarAluno(email);
}
      
        public List<JGR_Emprestimo> listarEmprestimoPeloID (int id) throws SQLException {
            
            return dao.listarEmprestimoPeloID(id);
        }
        
     public void registrarEmprestimo(String email,String status, int id_livro, int qtd) throws SQLException{
         
      JGR_Aluno a = new JGR_Aluno();
       a = dao.ListarAluno(email);
       JGR_Emprestimo e = new JGR_Emprestimo();
       e.setAluno(dao.ListarAluno(email));
       e.setStatus(status);
       JGR_Livro_Acervo l = new JGR_Livro_Acervo();
       l = dao.ListarLivroID(id_livro);
       JGR_Emprestimo_Livro el =  new JGR_Emprestimo_Livro ();
       dao.InsertEmprestimo(e);
       el.setId_emprestimo(e);
       el.setId_livro(l);
       el.setQuantidade(qtd);
    
       dao.InsertEmprestimo_Livro(el);
    
         
     }
     public void DeletarAlunoInativo(String email) throws SQLException{
         
      JGR_Aluno a = new JGR_Aluno();
       a = dao.ListarAluno(email);
       List<JGR_Emprestimo> lista = new ArrayList<>();
       lista = dao.listarEmprestimoPeloID(a.getId());  
       
       for ( JGR_Emprestimo e : lista ){
           
           if(e.getStatus().equals("Ativo")){
               System.out.println("Aluno tem emprestimo Ativo não pode Deletar");
           return;
           }
       }       
               dao.DeleteEmprestimoLivro(a.getId());
               dao.DeleteEmprestimo(a.getId());
               dao.DeleteAluno(a.getId());
               System.out.println("Deletei os Alunos e Seus registros ");
     }
     
        public void InsertEmprestimo(JGR_Emprestimo e) throws SQLException{
          
            dao.InsertEmprestimo(e);
             
        }
}

