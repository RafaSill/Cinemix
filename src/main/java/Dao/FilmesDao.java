package Dao;

import Classes.Filmes;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FilmesDao {

    private final Conexao conexao;
    private final Connection conn;

    public FilmesDao() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }

    public boolean inserir(Filmes filmes) {
        String sql = "INSERT INTO filme (Titulo, Genero, Ano, Duracao, Faixa_etaria) VALUES"
                + "(?,?,?,?,?)";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, filmes.getTitulo());
            stmt.setString(2, filmes.getCategoria());
            stmt.setObject(3, filmes.getLancamento());
            stmt.setObject(4, filmes.getDuracao());
            stmt.setString(5, filmes.getFaixaEtaria());
            stmt.execute();
            
            return true;
        } catch (SQLException e) {
            System.out.println("Erro ao inserir filme: " + e.getMessage());
            return false;
        }
    }

    public Filmes getFilme(int id) {
        String sql = "SELECT * FROM filme WHERE id = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            Filmes filme = new Filmes();

            if (rs.next()) {
                filme.setId(id);
                filme.setTitulo(rs.getString("Titulo"));
                filme.setCategoria(rs.getString("Genero"));

                return filme;
            }
            //tratando o erro caso ele ocorra
        } catch (SQLException e) {
            System.out.println("ERRO: " + e.getMessage());
        }
        return null;
    }

    public List<Filmes> getFilme(String categoria) {
        String sql = "SELECT * FROM filme WHERE Genero LIKE ?";
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setString(1, "%" + categoria + "%");

            ResultSet rs = stmt.executeQuery();

            List<Filmes> listaFilme = new ArrayList<>();

            while (rs.next()) {
                Filmes filme = new Filmes();
                filme.setId(rs.getInt("id"));
                filme.setTitulo(rs.getString("Titulo"));
                filme.setCategoria(rs.getString("Genero"));
                filme.setLancamento(rs.getDate("Ano"));
                filme.setDuracao(rs.getTime("Duracao"));
                filme.setFaixaEtaria(rs.getString("Faixa_etaria"));
                listaFilme.add(filme);
            }
            return listaFilme;
        } catch (SQLException e) {
            return null;
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM filme WHERE id = ?";

        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            stmt.setInt(1, id);

            stmt.execute();

        } catch (SQLException e) {
            System.out.println("ERRO ao excluir filme: " + e.getMessage());
        }
    }
}
