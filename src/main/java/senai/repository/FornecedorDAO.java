package senai.repository;

import com.mysql.cj.jdbc.exceptions.ConnectionFeatureNotAvailableException;
import senai.database.Conexao;
import senai.model.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO {

    public Fornecedor criarFornecedor(Fornecedor fornecedor) throws SQLException {
        String query = """
                INSERT INTO Fornecedor (nome, cnpj) values (?,?)
                """;

        try(Connection conn = Conexao.conectar();
            var stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getCnpj());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                fornecedor.setId(rs.getInt(1));
            }
        }
        return fornecedor;
    }

    public Fornecedor buscarPorId(int id) throws SQLException{
        String query = """
                SELECT id,nome, cnpj from Fornecedor where id = ?
                """;
        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Fornecedor(id, rs.getString("nome"), rs.getString("cnpj"));
            }
        }
        return null;
    }

    public List <Fornecedor> listarFornecedor()throws SQLException{
        String query = """
                SELECT id, nome, cnpj from Fornecedor
                """;

        List<Fornecedor> fornecedores = new ArrayList<>();
        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                fornecedores.add(new Fornecedor(rs.getInt("id"),
                        rs.getString("nome"), rs.getString("cnpj")));
            }
            return fornecedores;
        }
    }

    public Fornecedor atualizarFornecedor(Fornecedor fornecedor) throws SQLException{
        String query = """
                      UPDATE Fornecedor set nome = ?,
                                            cnpj = ?
                                            WHERE id = ?
                """;

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            stmt.setString(1 , fornecedor.getNome());
            stmt.setString(2, fornecedor.getCnpj());
            stmt.setInt(3, fornecedor.getId());
            stmt.executeUpdate();
        }
        return fornecedor;
    }

    public void deletarFornecedor(int id)throws SQLException{
        String query = """
                DELETE from Fornecedor where id = ?
                """;

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }

    }
}
