package br.com.libraryplus.repository;

import br.com.libraryplus.model.Funcionario;
import java.util.List;

public interface FuncionarioRepository {

    void salvar(Funcionario funcionario);

    List<Funcionario> listarTodos();

    Funcionario buscarPorId(int id);

    Funcionario buscarPorUsuarioId(int idUsuario);

    void atualizar(Funcionario funcionario);

    void excluir(int id);
}

