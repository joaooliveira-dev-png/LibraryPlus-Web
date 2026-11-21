package br.com.libraryplus.repository;

import br.com.libraryplus.model.Emprestimo;
import java.time.LocalDate;
import java.util.List;

public interface EmprestimoRepository {

    void salvar(Emprestimo emprestimo);

    List<Emprestimo> listarTodos();

    Emprestimo buscarPorId(int id);

    List<Emprestimo> buscarPorPeriodo(
            LocalDate dataInicial, LocalDate dataFinal);

    void atualizar(Emprestimo emprestimo);

    void excluir(int id);
    
    void salvarComEstoque(Emprestimo emprestimo);

    void devolverComEstoque(int idEmprestimo, LocalDate dataDevolucao);
}
