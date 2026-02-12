package senai.service.equipamento;

import senai.model.Equipamento;
import senai.model.Fornecedor;
import senai.repository.EquipamentoDAO;
import senai.repository.FornecedorDAO;

import java.sql.SQLException;
import java.util.List;

public class EquipamentoServiceImpl implements EquipamentoService{

    EquipamentoDAO dao = new EquipamentoDAO();
    FornecedorDAO fornecedorDao = new FornecedorDAO();
    @Override
    public Equipamento criarEquipamento(Equipamento equipamento) throws SQLException {
        Fornecedor fornecedor = fornecedorDao.buscarPorId(equipamento.getFornecedorId());
        if(fornecedor == null){
            throw new RuntimeException("Fornecedor inválido ou inexistente!");
        }
        return dao.criarEquipamento(equipamento);
    }

    @Override
    public Equipamento buscarPorId(int id) throws SQLException {
        Equipamento equipamento = dao.buscarPorId(id);

        if(equipamento == null){
            throw new RuntimeException("Id do Equipamento não encontrado!");
        }
        return equipamento;
    }

    @Override
    public List<Equipamento> buscarPorFornecedorId(int fornecedorId) throws SQLException {
        return dao.listarEquipamentos(fornecedorId);
    }

    @Override
    public void atualizarEquipamento(Equipamento equipamento) throws SQLException {
        Equipamento verificar = dao.buscarPorId(equipamento.getId());
        if (verificar == null){
            throw new RuntimeException("Equipamento não encontrado para atualização!");
        }
        dao.atualizarEquipamento(equipamento);
    }

    @Override
    public void deletarEquipamento(int id) throws SQLException {
        Equipamento verificar = dao.buscarPorId(id);
        if(verificar == null){
            throw new RuntimeException("Equipamento não encontrado para exclusão!");
        }
        dao.deletarEquipamento(id);
    }
}
