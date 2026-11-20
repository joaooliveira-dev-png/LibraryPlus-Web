
package br.com.libraryplus.service;

import br.com.libraryplus.repository.LivroRepository;
import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Livro;
import java.util.List;

public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public void salvar(Livro livro) {

        validarLivro(livro);

        livroRepository.salvar(livro);
    }

    public List<Livro> listarTodos() {

        return livroRepository.listarTodos();
    }

    public Livro buscarPorId(int id) {

        if (id <= 0) {
            throw new RegraNegocioException(
                    "O ID do livro deve ser maior que zero."
            );
        }

        Livro livro = livroRepository.buscarPorId(id);

        if (livro == null) {
            throw new RegraNegocioException(
                    "Livro não encontrado."
            );
        }

        return livro;
    }

    public void atualizar(Livro livro) {

        validarLivro(livro);

        if (livro.getId() <= 0) {
            throw new RegraNegocioException(
                    "O ID do livro é inválido."
            );
        }

        buscarPorId(livro.getId());

        livroRepository.atualizar(livro);
    }

    public void excluir(int id) {

        buscarPorId(id);

        livroRepository.excluir(id);
    }

    // Validar dados do livro
    private void validarLivro(Livro livro) {

        if (livro == null) {
            throw new RegraNegocioException(
                    "O livro não pode ser nulo."
            );
        }

        if (livro.getTitulo() == null
                || livro.getTitulo().isBlank()) {
            throw new RegraNegocioException(
                    "O título do livro é obrigatório."
            );
        }

        if (livro.getAutor() == null
                || livro.getAutor().isBlank()) {
            throw new RegraNegocioException(
                    "O autor do livro é obrigatório."
            );
        }

        if (livro.getEditora() == null
                || livro.getEditora().isBlank()) {
            throw new RegraNegocioException(
                    "A editora do livro é obrigatória."
            );
        }

        if (livro.getQuantidade() < 0) {
            throw new RegraNegocioException(
                    "A quantidade não pode ser negativa."
            );
        }
    }
}
