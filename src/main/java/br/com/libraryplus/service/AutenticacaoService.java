
package br.com.libraryplus.service;

import br.com.libraryplus.dao.UsuarioDAO;
import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Usuario;

public class AutenticacaoService {

    private final UsuarioDAO usuarioDAO;

    public AutenticacaoService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    // Autenticar usuário
    public Usuario autenticar(String usuario, String senha) {

        if (usuario == null || usuario.isBlank()) {
            throw new RegraNegocioException(
                    "Informe o nome de usuário."
            );
        }

        if (senha == null || senha.isBlank()) {
            throw new RegraNegocioException(
                    "Informe a senha."
            );
        }

        Usuario usuarioAutenticado =
                usuarioDAO.autenticar(usuario, senha);

        if (usuarioAutenticado == null) {
            throw new RegraNegocioException(
                    "Usuário ou senha incorretos."
            );
        }

        // Não expor a senha no objeto retornado
        usuarioAutenticado.setSenha(null);

        return usuarioAutenticado;
    }
}

