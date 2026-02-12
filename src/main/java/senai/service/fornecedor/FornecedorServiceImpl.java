package senai.service.fornecedor;

import senai.model.Fornecedor;
import senai.repository.FornecedorDAO;

import java.sql.SQLException;
import java.util.List;

public class FornecedorServiceImpl implements FornecedorService{

    FornecedorDAO dao = new FornecedorDAO();
    @Override
    public Fornecedor criarFornecedor(Fornecedor fornecedor) throws SQLException {

      return dao.criarFornecedor(fornecedor);

    }

    @Override
    public Fornecedor buscarPorId(int id) throws SQLException {
        Fornecedor fornecedor = dao.buscarPorId(id);

        if(fornecedor == null){
            throw new RuntimeException("Id do Fornecedor não encontrado!");
        }
        return fornecedor;
    }

    @Override
    public List<Fornecedor> buscarTodos() throws SQLException {
        return dao.listarFornecedor();
    }

    @Override
    public void atualizarFornecedor(Fornecedor fornecedor) throws SQLException {
        Fornecedor verificar = dao.buscarPorId(fornecedor.getId());
        if(verificar == null){
            throw new RuntimeException("Id do fornecedor não encontrado!");
        }
        dao.atualizarFornecedor(fornecedor);
    }

    @Override
    public void deletarFornecedor(int id) throws SQLException {
        Fornecedor verificar = dao.buscarPorId(id);
        if(verificar == null){
            throw new RuntimeException("Id do Fornecedor não encontrado!");
        }
        dao.deletarFornecedor(id);
    }
}
