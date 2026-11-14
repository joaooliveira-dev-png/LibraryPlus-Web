
package br.com.libraryplus.service;

import br.com.libraryplus.dao.UsuarioDAO;
import br.com.libraryplus.exception.RegraNegocioException;
import br.com.libraryplus.model.Usuario;
import java.util.List;

public class UsuarioService {

    private final UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public void salvar(Usuario usuario) {

        validarUsuario(usuario);

        usuarioDAO.salvar(usuario);
    }

    public List<Usuario> listarTodos() {

        return usuarioDAO.listarTodos();
    }

    public Usuario buscarPorId(int id) {

        if (id <= 0) {
            throw new RegraNegocioException(
                    "O ID do usuário deve ser maior que zero."
            );
        }

        Usuario usuario = usuarioDAO.buscarPorId(id);

        if (usuario == null) {
            throw new RegraNegocioException(
                    "Usuário não encontrado."
            );
        }

        return usuario;
    }

    public void atualizar(Usuario usuario) {

        validarUsuario(usuario);

        if (usuario.getId() <= 0) {
            throw new RegraNegocioException(
                    "O ID do usuário é inválido."
            );
        }

        buscarPorId(usuario.getId());

        usuarioDAO.atualizar(usuario);
    }

    public void excluir(int id) {

        buscarPorId(id);

        usuarioDAO.excluir(id);
    }

    private void validarUsuario(Usuario usuario) {

        if (usuario == null) {
            throw new RegraNegocioException(
                    "O usuário não pode ser nulo."
            );
        }

        if (usuario.getUsuario() == null
                || usuario.getUsuario().isBlank()) {
            throw new RegraNegocioException(
                    "O nome de usuário é obrigatório."
            );
        }

        if (usuario.getSenha() == null
                || usuario.getSenha().isBlank()) {
            throw new RegraNegocioException(
                    "A senha é obrigatória."
            );
        }
    }
}
