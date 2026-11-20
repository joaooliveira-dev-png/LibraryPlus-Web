
package br.com.libraryplus.service;

import br.com.libraryplus.dao.UsuarioDAO;
import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Usuario;
import br.com.libraryplus.repository.UsuarioRepository;

public class AutenticacaoService {

     private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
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
                usuarioRepository.autenticar(usuario, senha);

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

