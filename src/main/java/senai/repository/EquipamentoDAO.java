package senai.repository;

import senai.database.Conexao;
import senai.model.Equipamento;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoDAO {

    public Equipamento criarEquipamento(Equipamento equipamento) throws SQLException{
        String query = """
                INSERT INTO Equipamento (nome, numero_serie, fornecedor_id) values (?,?,?)
                """;
        try(Connection conn = Conexao.conectar();
                var stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroSerie());
            stmt.setInt(3, equipamento.getFornecedorId());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                equipamento.setId(rs.getInt(1));
            }
        }
        return equipamento;
    }
    public Equipamento buscarPorId(int id) throws SQLException{
        String query = """
                SELECT id, nome, numero_serie, fornecedor_id from Equipamento where id = ?
                """;

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            stmt.setInt(1 , id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Equipamento(id, rs.getString("nome"), rs.getString("numero_serie"), rs.getInt("fornecedor_id"));
            }

        }
        return null;
    }

    public List<Equipamento> listarEquipamentos(int fornecedor_id) throws SQLException{
        String query = """
                SELECT id, nome, numero_serie, fornecedor_id from Equipamento where fornecedor_id = ?
                """;

        List<Equipamento> equipamentos = new ArrayList<>();
        try (Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){
            stmt.setInt(1, fornecedor_id);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                equipamentos.add(new Equipamento((rs.getInt("id")),
                        rs.getString("nome"),rs.getString("numero_serie"), rs.getInt("fornecedor_id")));
            }
            return equipamentos;
        }
    }

    public Equipamento atualizarEquipamento(Equipamento equipamento) throws SQLException{
        String query = """
                UPDATE Equipamento set nome = ?, numero_serie = ?, fornecedor_id = ? where id = ?
                """;

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroSerie());
            stmt.setInt(3, equipamento.getFornecedorId());
            stmt.setInt(4, equipamento.getId());
            stmt.executeUpdate();

        }
        return equipamento;
    }
    public void deletarEquipamento(int id)throws SQLException{
        String query= """
                DELETE from Equipamento where id = ?
                """;

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            stmt.setInt(1, id);
            stmt.executeUpdate();

        }
    }
}
