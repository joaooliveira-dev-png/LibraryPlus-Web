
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
    
    @Override
    public void salvarComEstoque(Emprestimo emprestimo) {

        String atualizarEstoque =
                "UPDATE livro SET quantidade = quantidade - 1 "
                + "WHERE id = ? AND quantidade > 0";

        String inserirEmprestimo =
                "INSERT INTO emprestimo "
                + "(data_emprestimo, data_devolucao, status, "
                + "id_usuario, id_livro, id_funcionario) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = DatabaseConfig.getConnection()) {
            conexao.setAutoCommit(false);

            try (PreparedStatement estoque =
                         conexao.prepareStatement(atualizarEstoque);
                 PreparedStatement inserir =
                         conexao.prepareStatement(inserirEmprestimo)) {

                estoque.setInt(1, emprestimo.getIdLivro());

                if (estoque.executeUpdate() != 1) {
                    throw new SQLException(
                            "Livro inexistente ou sem exemplares disponíveis."
                    );
                }

                inserir.setDate(
                        1, Date.valueOf(emprestimo.getDataEmprestimo())
                );

                if (emprestimo.getDataDevolucao() != null) {
                    inserir.setDate(
                            2, Date.valueOf(emprestimo.getDataDevolucao())
                    );
                } else {
                    inserir.setNull(2, Types.DATE);
                }

                inserir.setString(3, emprestimo.getStatus());
                inserir.setInt(4, emprestimo.getIdUsuario());
                inserir.setInt(5, emprestimo.getIdLivro());
                inserir.setInt(6, emprestimo.getIdFuncionario());

                inserir.executeUpdate();
                conexao.commit();

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao registrar empréstimo e atualizar estoque.", e
            );
        }
    }

    @Override
    public void devolverComEstoque(int idEmprestimo, LocalDate dataDevolucao) {

        String buscarLivro =
                "SELECT id_livro FROM emprestimo "
                + "WHERE id = ? AND data_devolucao IS NULL FOR UPDATE";

        String atualizarEstoque =
                "UPDATE livro SET quantidade = quantidade + 1 WHERE id = ?";

        String atualizarEmprestimo =
                "UPDATE emprestimo SET data_devolucao = ?, status = ? "
                + "WHERE id = ? AND data_devolucao IS NULL";

        try (Connection conexao = DatabaseConfig.getConnection()) {
            conexao.setAutoCommit(false);

            try {
                int idLivro;

                try (PreparedStatement buscar =
                             conexao.prepareStatement(buscarLivro)) {

                    buscar.setInt(1, idEmprestimo);

                    try (ResultSet rs = buscar.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                    "Empréstimo não encontrado ou já devolvido."
                            );
                        }

                        idLivro = rs.getInt("id_livro");
                    }
                }

                try (PreparedStatement estoque =
                             conexao.prepareStatement(atualizarEstoque)) {

                    estoque.setInt(1, idLivro);

                    if (estoque.executeUpdate() != 1) {
                        throw new SQLException("Livro do empréstimo não encontrado.");
                    }
                }

                try (PreparedStatement atualizar =
                             conexao.prepareStatement(atualizarEmprestimo)) {

                    atualizar.setDate(1, Date.valueOf(dataDevolucao));
                    atualizar.setString(2, "Devolvido");
                    atualizar.setInt(3, idEmprestimo);

                    if (atualizar.executeUpdate() != 1) {
                        throw new SQLException(
                                "Não foi possível registrar a devolução."
                        );
                    }
                }

                conexao.commit();

            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Erro ao registrar devolução e atualizar estoque.", e
            );
        }
    }
}


