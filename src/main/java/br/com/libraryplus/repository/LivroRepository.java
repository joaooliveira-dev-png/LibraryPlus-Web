package br.com.libraryplus.repository;

import br.com.libraryplus.model.Livro;

import java.util.List;

public interface LivroRepository {

    void salvar(Livro livro);

    List<Livro> listarTodos();

    Livro buscarPorId(int id);

    void atualizar(Livro livro);

    void excluir(int id);
}
