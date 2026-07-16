package com.poo.jgr_sistemaescola.Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JGR_Conexao {

    private static final String URL    = "jdbc:mysql://localhost:3306/db_escola";
    private static final String USUARIO = "root";
    private static final String SENHA   = "root"; // altere para sua senha

    public Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException ex) {
            System.out.println("Erro ao conectar ao banco: " + ex.getMessage());
            return null;
        }
    }
}
