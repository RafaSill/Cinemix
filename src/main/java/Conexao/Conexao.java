package Conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexao {

    Connection conn;
    PreparedStatement st;
    ResultSet rs;

    public Connection getConexao() {
        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost/Cinemix",
                    "root",
                    "root"
            );
            return conn;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERRO DE CONEXAO COM  O BANCO: " + e.getMessage());
        }
        return null;
    }
    
    public void desconetar(){
        try {
            conn.close();
        } catch (SQLException e) {
        }
    }
}
