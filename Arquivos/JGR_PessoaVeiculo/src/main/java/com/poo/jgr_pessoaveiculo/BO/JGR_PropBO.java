package com.poo.jgr_pessoaveiculo.BO;
import com.poo.jgr_pessoaveiculo.DAO.JGR_ProprietárioDAO;
import com.poo.jgr_pessoaveiculo.models.JGR_Proprietario;

public class JGR_PropBO {
    
    private JGR_ProprietárioDAO dao = new JGR_ProprietárioDAO();

    public JGR_Proprietario buscar(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID nao pode ser vazio.");
        }
        
        JGR_Proprietario p = dao.buscarPorId(id); 
        if (p == null) {
            System.out.println("Proprietario não encontrado.");
            return null;
        }
        return p; 
    }
    
    public void editar(JGR_Proprietario proprietario) {
        if (proprietario.getNome() == null || proprietario.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio.");
        }
        dao.editar(proprietario);
    }

    public void carregar() {
        dao.carregarParaMemoria();
    }
    
    public void excluir(String id){
        dao.excluir(id);
    }
}