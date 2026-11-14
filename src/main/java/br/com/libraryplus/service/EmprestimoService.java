
package br.com.libraryplus.service;

import br.com.libraryplus.dao.EmprestimoDAO;
import br.com.libraryplus.dao.FuncionarioDAO;
import br.com.libraryplus.dao.LivroDAO;
import br.com.libraryplus.dao.UsuarioDAO;
import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Emprestimo;
import java.time.LocalDate;
import java.util.List;

public class EmprestimoService {

    private final EmprestimoDAO emprestimoDAO;
    private final LivroDAO livroDAO;
    private final UsuarioDAO usuarioDAO;
    private final FuncionarioDAO funcionarioDAO;

    public EmprestimoService() {
        this.emprestimoDAO = new EmprestimoDAO();
        this.livroDAO = new LivroDAO();
        this.usuarioDAO = new UsuarioDAO();
        this.funcionarioDAO = new FuncionarioDAO();
    }

    // Registrar empréstimo
    public void salvar(Emprestimo emprestimo) {

        validarEmprestimo(emprestimo);

        emprestimoDAO.salvar(emprestimo);
    }

    // Listar todos os empréstimos
    public List<Emprestimo> listarTodos() {

        return emprestimoDAO.listarTodos();
    }

    // Buscar empréstimo por ID
    public Emprestimo buscarPorId(int id) {

        if (id <= 0) {
            throw new RegraNegocioException(
                    "O ID do empréstimo deve ser maior que zero."
            );
        }

        Emprestimo emprestimo = emprestimoDAO.buscarPorId(id);

        if (emprestimo == null) {
            throw new RegraNegocioException(
                    "Empréstimo não encontrado."
            );
        }

        return emprestimo;
    }

    // Buscar empréstimos por período
    public List<Emprestimo> buscarPorPeriodo(
            LocalDate dataInicial, LocalDate dataFinal) {

        if (dataInicial == null || dataFinal == null) {
            throw new RegraNegocioException(
                    "As datas do período são obrigatórias."
            );
        }

        if (dataInicial.isAfter(dataFinal)) {
            throw new RegraNegocioException(
                    "A data inicial não pode ser posterior à data final."
            );
        }

        return emprestimoDAO.buscarPorPeriodo(
                dataInicial, dataFinal
        );
    }

    // Atualizar empréstimo
    public void atualizar(Emprestimo emprestimo) {

        validarEmprestimo(emprestimo);

        if (emprestimo.getId() <= 0) {
            throw new RegraNegocioException(
                    "O ID do empréstimo é inválido."
            );
        }

        buscarPorId(emprestimo.getId());

        emprestimoDAO.atualizar(emprestimo);
    }

    // Excluir empréstimo
    public void excluir(int id) {

        buscarPorId(id);

        emprestimoDAO.excluir(id);
    }

    // Validar dados do empréstimo
    private void validarEmprestimo(Emprestimo emprestimo) {

        if (emprestimo == null) {
            throw new RegraNegocioException(
                    "O empréstimo não pode ser nulo."
            );
        }

        if (emprestimo.getDataEmprestimo() == null) {
            throw new RegraNegocioException(
                    "A data do empréstimo é obrigatória."
            );
        }

        if (emprestimo.getDataDevolucao() != null
                && emprestimo.getDataDevolucao()
                        .isBefore(emprestimo.getDataEmprestimo())) {
            throw new RegraNegocioException(
                    "A data de devolução não pode ser anterior à data do empréstimo."
            );
        }

        if (emprestimo.getStatus() == null
                || emprestimo.getStatus().isBlank()) {
            throw new RegraNegocioException(
                    "O status do empréstimo é obrigatório."
            );
        }

        if (emprestimo.getIdUsuario() <= 0
                || usuarioDAO.buscarPorId(
                        emprestimo.getIdUsuario()) == null) {
            throw new RegraNegocioException(
                    "O usuário informado não existe."
            );
        }

        if (emprestimo.getIdLivro() <= 0
                || livroDAO.buscarPorId(
                        emprestimo.getIdLivro()) == null) {
            throw new RegraNegocioException(
                    "O livro informado não existe."
            );
        }

        if (emprestimo.getIdFuncionario() <= 0
                || funcionarioDAO.buscarPorId(
                        emprestimo.getIdFuncionario()) == null) {
            throw new RegraNegocioException(
                    "O funcionário informado não existe."
            );
        }
    }
}

