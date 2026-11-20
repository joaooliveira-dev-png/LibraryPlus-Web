
package br.com.libraryplus.dao;

import br.com.libraryplus.config.DatabaseConfig;
import br.com.libraryplus.exception.PersistenciaException;
import br.com.libraryplus.model.Emprestimo;
import br.com.libraryplus.repository.EmprestimoRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Types;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAO implements EmprestimoRepository {

    // Cadastrar empréstimo
    public void salvar(Emprestimo emprestimo) {

        String sql = "INSERT INTO emprestimo "
                + "(data_emprestimo, data_devolucao, status, "
                + "id_usuario, id_livro, id_funcionario) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(emprestimo.getDataEmprestimo()));

            if (emprestimo.getDataDevolucao() != null) {
                stmt.setDate(2, Date.valueOf(emprestimo.getDataDevolucao()));
            } else {
                stmt.setNull(2, Types.DATE);
            }

            stmt.setString(3, emprestimo.getStatus());
            stmt.setInt(4, emprestimo.getIdUsuario());
            stmt.setInt(5, emprestimo.getIdLivro());
            stmt.setInt(6, emprestimo.getIdFuncionario());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao salvar empréstimo.", e);
        }
    }

    // Listar todos os empréstimos
    public List<Emprestimo> listarTodos() {

        String sql = "SELECT * FROM emprestimo";

        List<Emprestimo> emprestimos = new ArrayList<>();

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Emprestimo emprestimo = new Emprestimo();

                emprestimo.setId(rs.getInt("id"));

                Date dataEmprestimo = rs.getDate("data_emprestimo");
                Date dataDevolucao = rs.getDate("data_devolucao");

                emprestimo.setDataEmprestimo(
                        dataEmprestimo.toLocalDate()
                );

                emprestimo.setDataDevolucao(
                        dataDevolucao != null
                                ? dataDevolucao.toLocalDate()
                                : null
                );

                emprestimo.setStatus(rs.getString("status"));
                emprestimo.setIdUsuario(rs.getInt("id_usuario"));
                emprestimo.setIdLivro(rs.getInt("id_livro"));
                emprestimo.setIdFuncionario(rs.getInt("id_funcionario"));

                emprestimos.add(emprestimo);
            }

            return emprestimos;

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao listar empréstimos.", e);
        }
    }

    // Buscar empréstimo por ID
    public Emprestimo buscarPorId(int id) {

        String sql = "SELECT * FROM emprestimo WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Emprestimo emprestimo = new Emprestimo();

                    emprestimo.setId(rs.getInt("id"));

                    Date dataEmprestimo = rs.getDate("data_emprestimo");
                    Date dataDevolucao = rs.getDate("data_devolucao");

                    emprestimo.setDataEmprestimo(
                            dataEmprestimo.toLocalDate()
                    );

                    emprestimo.setDataDevolucao(
                            dataDevolucao != null
                                    ? dataDevolucao.toLocalDate()
                                    : null
                    );

                    emprestimo.setStatus(rs.getString("status"));
                    emprestimo.setIdUsuario(rs.getInt("id_usuario"));
                    emprestimo.setIdLivro(rs.getInt("id_livro"));
                    emprestimo.setIdFuncionario(rs.getInt("id_funcionario"));

                    return emprestimo;
                }

                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao buscar empréstimo por ID.", e
            );
        }
    }

    // Buscar empréstimos por período
    public List<Emprestimo> buscarPorPeriodo(
            LocalDate dataInicial, LocalDate dataFinal) {

        String sql = "SELECT * FROM emprestimo "
                + "WHERE data_emprestimo BETWEEN ? AND ?";

        List<Emprestimo> emprestimos = new ArrayList<>();

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(dataInicial));
            stmt.setDate(2, Date.valueOf(dataFinal));

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Emprestimo emprestimo = new Emprestimo();

                    emprestimo.setId(rs.getInt("id"));

                    Date dataEmprestimo = rs.getDate("data_emprestimo");
                    Date dataDevolucao = rs.getDate("data_devolucao");

                    emprestimo.setDataEmprestimo(
                            dataEmprestimo.toLocalDate()
                    );

                    emprestimo.setDataDevolucao(
                            dataDevolucao != null
                                    ? dataDevolucao.toLocalDate()
                                    : null
                    );

                    emprestimo.setStatus(rs.getString("status"));
                    emprestimo.setIdUsuario(rs.getInt("id_usuario"));
                    emprestimo.setIdLivro(rs.getInt("id_livro"));
                    emprestimo.setIdFuncionario(rs.getInt("id_funcionario"));

                    emprestimos.add(emprestimo);
                }
            }

            return emprestimos;

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao buscar empréstimos por período.", e
            );
        }
    }

    // Atualizar empréstimo
    public void atualizar(Emprestimo emprestimo) {

        String sql = "UPDATE emprestimo SET "
                + "data_emprestimo = ?, data_devolucao = ?, "
                + "status = ?, id_usuario = ?, id_livro = ?, "
                + "id_funcionario = ? WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setDate(1, Date.valueOf(emprestimo.getDataEmprestimo()));

            if (emprestimo.getDataDevolucao() != null) {
                stmt.setDate(2, Date.valueOf(emprestimo.getDataDevolucao()));
            } else {
                stmt.setNull(2, Types.DATE);
            }

            stmt.setString(3, emprestimo.getStatus());
            stmt.setInt(4, emprestimo.getIdUsuario());
            stmt.setInt(5, emprestimo.getIdLivro());
            stmt.setInt(6, emprestimo.getIdFuncionario());
            stmt.setInt(7, emprestimo.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao atualizar empréstimo.", e);
        }
    }

    // Excluir empréstimo
    public void excluir(int id) {

        String sql = "DELETE FROM emprestimo WHERE id = ?";

        try (Connection conexao = DatabaseConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Erro ao excluir empréstimo.", e);
        }
    }
}


