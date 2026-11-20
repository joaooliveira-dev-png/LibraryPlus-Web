package br.com.libraryplus.dao;

import br.com.libraryplus.config.DatabaseConfig;
import br.com.libraryplus.exception.PersistenciaException;
import br.com.libraryplus.model.Usuario;
import br.com.libraryplus.repository.UsuarioRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO implements UsuarioRepository {

    public int salvar(Usuario usuario) {

        String sql = "INSERT INTO usuario (usuario, senha) VALUES (?, ?)";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getSenha());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {

                if (rs.next()) {
                    int id = rs.getInt(1);
                    usuario.setId(id);
                    return id;
                }
            }

            throw new SQLException("Não foi possível obter o ID gerado.");

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao salvar usuário.", e);
        }
    }

    public List<Usuario> listarTodos() {

        String sql = "SELECT * FROM usuario";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(rs.getInt("id"));
                usuario.setUsuario(rs.getString("usuario"));
                usuario.setSenha(rs.getString("senha"));

                usuarios.add(usuario);
            }

            return usuarios;

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao listar usuários.", e);
        }
    }

    public Usuario buscarPorId(int id) {

        String sql = "SELECT * FROM usuario WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Usuario usuario = new Usuario();

                    usuario.setId(rs.getInt("id"));
                    usuario.setUsuario(rs.getString("usuario"));
                    usuario.setSenha(rs.getString("senha"));

                    return usuario;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao buscar usuário por ID.", e);
        }
    }

    public void atualizar(Usuario usuario) {

        String sql = "UPDATE usuario SET usuario = ?, senha = ? WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, usuario.getUsuario());
            stmt.setString(2, usuario.getSenha());
            stmt.setInt(3, usuario.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao atualizar usuário.", e);
        }
    }

    public void excluir(int id) {

        String sql = "DELETE FROM usuario WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao excluir usuário.", e);
        }
    }

    public Usuario autenticar(String usuario, String senha) {

        String sql = "SELECT * FROM usuario WHERE usuario = ? AND senha = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, usuario);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Usuario resultado = new Usuario();

                    resultado.setId(rs.getInt("id"));
                    resultado.setUsuario(rs.getString("usuario"));
                    resultado.setSenha(rs.getString("senha"));

                    return resultado;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao autenticar usuário.", e);
        }
    }
}

