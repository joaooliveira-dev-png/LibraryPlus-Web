package br.com.libraryplus.repository;

import br.com.libraryplus.model.Usuario;
import java.util.List;

public interface UsuarioRepository {

    int salvar(Usuario usuario);

    List<Usuario> listarTodos();

    Usuario buscarPorId(int id);

    Usuario autenticar(String usuario, String senha);

    void atualizar(Usuario usuario);

    void excluir(int id);
}
