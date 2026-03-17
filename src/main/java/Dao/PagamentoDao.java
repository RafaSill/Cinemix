package Dao;

import Classes.Pagamento;
import Conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PagamentoDao {
    
    private final Conexao conexao;
    private final Connection conn;
    
    public PagamentoDao(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();       
    }
    
    
    public void inserirPagamento(Pagamento pagamento){
        String sql = "INSERT INTO Pagamento (metodo, id_cliente) VALUES" + "(?, ?)";
        
        try {
            PreparedStatement stmt = this.conn.prepareStatement(sql);
            
            stmt.setString(1, pagamento.getTipoPagamento());
            stmt.setInt(2, pagamento.getIdCliente());
                            
            stmt.execute();
            System.out.println("Pagamento gravado com sucesso");
        } catch (SQLException e) { 
            System.out.println("Erro ao inserir método de pagamento: " + e.getMessage());
        }
    } 
}
