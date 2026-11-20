package br.com.libraryplus.dao;

import br.com.libraryplus.config.DatabaseConfig;
import br.com.libraryplus.exception.PersistenciaException;
import br.com.libraryplus.model.Funcionario;
import br.com.libraryplus.model.Usuario;
import br.com.libraryplus.repository.FuncionarioRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class FuncionarioDAO implements FuncionarioRepository {

    public void salvar(Funcionario funcionario) {

        String sql = "INSERT INTO funcionario (nome, cargo, id_usuario) "
                + "VALUES (?, ?, ?)";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCargo());
            stmt.setInt(3, funcionario.getUsuario().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao salvar funcionário.", e);
        }
    }

    public List<Funcionario> listarTodos() {

        String sql = "SELECT f.id, f.nome, f.cargo, "
                + "u.id AS usuario_id, u.usuario, u.senha "
                + "FROM funcionario f "
                + "JOIN usuario u ON f.id_usuario = u.id";

        List<Funcionario> funcionarios = new ArrayList<>();

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Funcionario funcionario = new Funcionario();
                Usuario usuario = new Usuario();

                usuario.setId(rs.getInt("usuario_id"));
                usuario.setUsuario(rs.getString("usuario"));
                usuario.setSenha(rs.getString("senha"));

                funcionario.setId(rs.getInt("id"));
                funcionario.setNome(rs.getString("nome"));
                funcionario.setCargo(rs.getString("cargo"));
                funcionario.setUsuario(usuario);

                funcionarios.add(funcionario);
            }

            return funcionarios;

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao listar funcionários.", e);
        }
    }

    public Funcionario buscarPorId(int id) {

        String sql = "SELECT f.id, f.nome, f.cargo, "
                + "u.id AS usuario_id, u.usuario, u.senha "
                + "FROM funcionario f "
                + "JOIN usuario u ON f.id_usuario = u.id "
                + "WHERE f.id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Funcionario funcionario = new Funcionario();
                    Usuario usuario = new Usuario();

                    usuario.setId(rs.getInt("usuario_id"));
                    usuario.setUsuario(rs.getString("usuario"));
                    usuario.setSenha(rs.getString("senha"));

                    funcionario.setId(rs.getInt("id"));
                    funcionario.setNome(rs.getString("nome"));
                    funcionario.setCargo(rs.getString("cargo"));
                    funcionario.setUsuario(usuario);

                    return funcionario;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao buscar funcionário por ID.", e
            );
        }
    }

    public Funcionario buscarPorUsuarioId(int idUsuario) {

        String sql = "SELECT f.id, f.nome, f.cargo, "
                + "u.id AS usuario_id, u.usuario, u.senha "
                + "FROM funcionario f "
                + "JOIN usuario u ON f.id_usuario = u.id "
                + "WHERE f.id_usuario = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Funcionario funcionario = new Funcionario();
                    Usuario usuario = new Usuario();

                    usuario.setId(rs.getInt("usuario_id"));
                    usuario.setUsuario(rs.getString("usuario"));
                    usuario.setSenha(rs.getString("senha"));

                    funcionario.setId(rs.getInt("id"));
                    funcionario.setNome(rs.getString("nome"));
                    funcionario.setCargo(rs.getString("cargo"));
                    funcionario.setUsuario(usuario);

                    return funcionario;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao buscar funcionário pelo ID do usuário.", e
            );
        }
    }

    public void atualizar(Funcionario funcionario) {

        String sql = "UPDATE funcionario SET nome = ?, cargo = ?, "
                + "id_usuario = ? WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, funcionario.getNome());
            stmt.setString(2, funcionario.getCargo());
            stmt.setInt(3, funcionario.getUsuario().getId());
            stmt.setInt(4, funcionario.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao atualizar funcionário.", e);
        }
    }

    public void excluir(int id) {

        String sql = "DELETE FROM funcionario WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao excluir funcionário.", e);
        }
    }
}

