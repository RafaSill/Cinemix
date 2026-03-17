package Dao;

import Classes.Usuario;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDao {

    private final Conexao conexao;
    private final Connection conn;

    public UsuarioDao() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    public void inserirUSER(Usuario usuario) {
        String sql = "INSERT INTO cliente (Nome, Email, Senha) VALUES"
                + "(?,?,?)";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());

            stmt.execute();

        } catch (SQLException e) {
            System.out.println("Erro ao inserir usuario: " + e.getMessage());
        }
    }

    public boolean userExiste(String nome) {
        String sql = "SELECT * FROM cliente WHERE Nome = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();

            return rs.next();
        } catch (SQLException e) {
            System.out.println("Erro ao consultar Nome: " + e.getMessage());
            return false;
        }
    }

}
