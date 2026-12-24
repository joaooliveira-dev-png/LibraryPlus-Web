
package br.com.libraryplus.service;

import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Livro;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class LivroServiceTest {

    @Test
    public void deveLancarExcecaoQuandoQuantidadeForNegativa() {

        LivroService livroService = new LivroService(null);

        Livro livro = new Livro(
                0,
                "Java para Iniciantes",
                "João Silva",
                "Editora Exemplo",
                -1
        );
 
        RegraNegocioException excecao = assertThrows(
                RegraNegocioException.class,
                () -> livroService.salvar(livro)
        );

        assertEquals(
                "A quantidade não pode ser negativa.",
                excecao.getMessage()
        );
    }
}
