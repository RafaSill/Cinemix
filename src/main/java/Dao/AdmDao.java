package Dao;

import Classes.ADM;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdmDao {

    private final Conexao conexao;
    private final Connection conn;

    public AdmDao() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    public void inserirADM(ADM adm) {
        String sql = "INSERT INTO administradores (Nome, Email, Senha) VALUES"
                + "(?,?,?)";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, adm.getNome());
            stmt.setString(2, adm.getEmail());
            stmt.setString(3, adm.getSenha());

            stmt.execute();

        } catch (SQLException e) {
            System.out.println("Erro ao inserir adm: " + e.getMessage());
        }
    }

    public boolean AdministradorExiste(String nome) {
        String sql = "SELECT * FROM administradores WHERE Nome = ?";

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

    public boolean emailAdmExiste(String email) {
        String sql = "SELECT COUNT(*) FROM administradores WHERE Email = ?";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return rs.next();
        } catch (SQLException e) {
            System.out.println("Erro ao consultar e-mail: " + e.getMessage());
        }
        return false;
    }
    
     public ADM buscarAdmPorEmail(String email) {
        
        String sql = "SELECT * FROM administradores WHERE email = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                ADM adm = new ADM();

                adm.setNome(rs.getString("Nome"));
                adm.setEmail(rs.getString("Email"));
                adm.setSenha(rs.getString("Senha"));

                return adm;
            }

        } catch (SQLException e) {
            System.out.println("Erro: " + e.getMessage());
        }   
        return null;
    }
}
