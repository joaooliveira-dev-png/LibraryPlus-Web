
package br.com.libraryplus.service;

import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Emprestimo;
import br.com.libraryplus.model.Livro;
import br.com.libraryplus.repository.LivroRepository;
import br.com.libraryplus.repository.EmprestimoRepository;
import br.com.libraryplus.repository.FuncionarioRepository;
import br.com.libraryplus.repository.UsuarioRepository;
import java.time.LocalDate;
import java.util.List;

public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;
    private final FuncionarioRepository funcionarioRepository;

    public EmprestimoService(
        EmprestimoRepository emprestimoRepository,
        LivroRepository livroRepository,
        UsuarioRepository usuarioRepository,
        FuncionarioRepository funcionarioRepository) {

        this.emprestimoRepository = emprestimoRepository;
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    // Registrar empréstimo
    public void salvar(Emprestimo emprestimo) {

        validarEmprestimo(emprestimo);

        if (emprestimo.getDataDevolucao() != null) {
            throw new RegraNegocioException(
                "Não é possível cadastrar um empréstimo já devolvido."
            );
        }

        emprestimoRepository.salvarComEstoque(emprestimo);
    }

    // Listar todos os empréstimos
    public List<Emprestimo> listarTodos() {

        return emprestimoRepository.listarTodos();
    }

    // Buscar empréstimo por ID
    public Emprestimo buscarPorId(int id) {

        if (id <= 0) {
            throw new RegraNegocioException(
                    "O ID do empréstimo deve ser maior que zero."
            );
        }

        Emprestimo emprestimo = emprestimoRepository.buscarPorId(id);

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

        return emprestimoRepository.buscarPorPeriodo(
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

        emprestimoRepository.atualizar(emprestimo);
    }

    // Excluir empréstimo
    public void excluir(int id) {

        buscarPorId(id);

        emprestimoRepository.excluir(id);
    }

    // Registrar devolução
    public void devolver(int idEmprestimo) {

       buscarPorId(idEmprestimo);

       emprestimoRepository.devolverComEstoque(
               idEmprestimo,
               LocalDate.now()
       );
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
                || usuarioRepository.buscarPorId(
                        emprestimo.getIdUsuario()) == null) {
            throw new RegraNegocioException(
                    "O usuário informado não existe."
            );
        }

        if (emprestimo.getIdLivro() <= 0
                || livroRepository.buscarPorId(
                        emprestimo.getIdLivro()) == null) {
            throw new RegraNegocioException(
                    "O livro informado não existe."
            );
        }

        if (emprestimo.getIdFuncionario() <= 0
                || funcionarioRepository.buscarPorId(
                        emprestimo.getIdFuncionario()) == null) {
            throw new RegraNegocioException(
                    "O funcionário informado não existe."
            );
        }
    }
}

