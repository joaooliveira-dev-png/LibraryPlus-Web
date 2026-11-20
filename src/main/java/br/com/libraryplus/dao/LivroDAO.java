package br.com.libraryplus.dao;

import br.com.libraryplus.config.DatabaseConfig;
import br.com.libraryplus.exception.PersistenciaException;
import br.com.libraryplus.model.Livro;
import br.com.libraryplus.repository.LivroRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO implements LivroRepository {

    
    public void salvar(Livro livro) {

        String sql = "INSERT INTO livro (titulo, autor, editora, quantidade) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getEditora());
            stmt.setInt(4, livro.getQuantidade());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao salvar livro.", e);
        }
    }

    public List<Livro> listarTodos() {

        String sql = "SELECT * FROM livro";

        List<Livro> livros = new ArrayList<>();

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Livro livro = new Livro();

                livro.setId(rs.getInt("id"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAutor(rs.getString("autor"));
                livro.setEditora(rs.getString("editora"));
                livro.setQuantidade(rs.getInt("quantidade"));

                livros.add(livro);
            }

            return livros;

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao listar livros.", e);
        }
    }
    
    public Livro buscarPorId(int id) {

        String sql = "SELECT * FROM livro WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Livro livro = new Livro();

                    livro.setId(rs.getInt("id"));
                    livro.setTitulo(rs.getString("titulo"));
                    livro.setAutor(rs.getString("autor"));
                    livro.setEditora(rs.getString("editora"));
                    livro.setQuantidade(rs.getInt("quantidade"));

                    return livro;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao buscar livro por ID.", e);
        }
    }
    
    public void atualizar(Livro livro) {

        String sql = "UPDATE livro SET titulo = ?, autor = ?, "
                + "editora = ?, quantidade = ? WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setString(3, livro.getEditora());
            stmt.setInt(4, livro.getQuantidade());
            stmt.setInt(5, livro.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao atualizar livro.", e);
        }
    }
    
    public void excluir(int id) {

        String sql = "DELETE FROM livro WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao excluir livro.", e);
        }
    }
}