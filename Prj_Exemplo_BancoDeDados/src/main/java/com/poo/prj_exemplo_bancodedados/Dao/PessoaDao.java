/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.poo.prj_exemplo_bancodedados.Dao;

import com.poo.prj_exemplo_bancodedados.Util.Conexao;
import com.poo.prj_exemplo_bancodedados.models.Pessoa;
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
public class PessoaDao {
    
    Connection conn;

    public PessoaDao( ){
        
        conn = new Conexao().conectar();
    } 
   
       
     public Pessoa salvar(Pessoa p)
    {
        try
        {
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO pessoa (nome, cpf, idade) VALUES(?,?,?)",Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, p.getNome());            
            stmt.setString(2, p.getCpf());
            stmt.setInt(3, p.getIdade());
            stmt.execute();// Executa o SQL no banco
            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()){
                p.setId_Pessoa(rs.getInt(1));
            }
            else{
                p.setId_Pessoa(-1);
            }
        }
        catch(SQLException ex)
        {  
            ex.printStackTrace();
        }
        return p;
    }
     public List<Pessoa> getPessoas()
    {
        ResultSet rs;
        List<Pessoa> lstP = new ArrayList<>();
        try
        {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM pessoa",Statement.RETURN_GENERATED_KEYS);
            rs = stmt.executeQuery();
            while(rs.next())
            {
                lstP.add(getPessoa(rs));
            }
        }
        catch(SQLException ex)
        {
            ex.printStackTrace();
        }
        return lstP;
    }    
    private Pessoa getPessoa(ResultSet rs) throws SQLException
    {
        Pessoa p = new Pessoa();
        p.setId_Pessoa(rs.getInt("id_pessoas"));
        p.setNome(rs.getString("nome"));
        p.setCpf(rs.getString("cpf"));
        p.setIdade(rs.getInt("idade"));
        return p;
    }
    
    
    
    
}

