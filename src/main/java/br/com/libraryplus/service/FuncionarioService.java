
package br.com.libraryplus.service;

import br.com.libraryplus.dao.FuncionarioDAO;
import br.com.libraryplus.dao.UsuarioDAO;
import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Funcionario;
import java.util.List;

public class FuncionarioService {

    private final FuncionarioDAO funcionarioDAO;
    private final UsuarioDAO usuarioDAO;

    public FuncionarioService() {
        this.funcionarioDAO = new FuncionarioDAO();
        this.usuarioDAO = new UsuarioDAO();
    }

    // Cadastrar funcionário
    public void salvar(Funcionario funcionario) {

        validarFuncionario(funcionario);

        funcionarioDAO.salvar(funcionario);
    }

    // Listar todos os funcionários
    public List<Funcionario> listarTodos() {

        return funcionarioDAO.listarTodos();
    }

    // Buscar funcionário por ID
    public Funcionario buscarPorId(int id) {

        if (id <= 0) {
            throw new RegraNegocioException(
                    "O ID do funcionário deve ser maior que zero."
            );
        }

        Funcionario funcionario = funcionarioDAO.buscarPorId(id);

        if (funcionario == null) {
            throw new RegraNegocioException(
                    "Funcionário não encontrado."
            );
        }

        return funcionario;
    }

    // Buscar funcionário pelo ID do usuário associado
    public Funcionario buscarPorUsuarioId(int idUsuario) {

        if (idUsuario <= 0) {
            throw new RegraNegocioException(
                    "O ID do usuário é inválido."
            );
        }

        return funcionarioDAO.buscarPorUsuarioId(idUsuario);
    }

    // Atualizar funcionário
    public void atualizar(Funcionario funcionario) {

        validarFuncionario(funcionario);

        if (funcionario.getId() <= 0) {
            throw new RegraNegocioException(
                    "O ID do funcionário é inválido."
            );
        }

        buscarPorId(funcionario.getId());

        funcionarioDAO.atualizar(funcionario);
    }

    // Excluir funcionário
    public void excluir(int id) {

        buscarPorId(id);

        funcionarioDAO.excluir(id);
    }

    // Validar dados do funcionário
    private void validarFuncionario(Funcionario funcionario) {

        if (funcionario == null) {
            throw new RegraNegocioException(
                    "O funcionário não pode ser nulo."
            );
        }

        if (funcionario.getNome() == null
                || funcionario.getNome().isBlank()) {
            throw new RegraNegocioException(
                    "O nome do funcionário é obrigatório."
            );
        }

        if (funcionario.getCargo() == null
                || funcionario.getCargo().isBlank()) {
            throw new RegraNegocioException(
                    "O cargo do funcionário é obrigatório."
            );
        }

        if (funcionario.getUsuario() == null
                || funcionario.getUsuario().getId() <= 0) {
            throw new RegraNegocioException(
                    "O funcionário deve possuir um usuário válido."
            );
        }

        if (usuarioDAO.buscarPorId(
                funcionario.getUsuario().getId()) == null) {
            throw new RegraNegocioException(
                    "O usuário associado ao funcionário não existe."
            );
        }
    }
}

