package br.com.libraryplus.config;

import br.com.libraryplus.dao.EmprestimoDAO;
import br.com.libraryplus.dao.FuncionarioDAO;
import br.com.libraryplus.dao.LivroDAO;
import br.com.libraryplus.dao.UsuarioDAO;
import br.com.libraryplus.repository.EmprestimoRepository;
import br.com.libraryplus.repository.FuncionarioRepository;
import br.com.libraryplus.repository.LivroRepository;
import br.com.libraryplus.repository.UsuarioRepository;
import br.com.libraryplus.service.AutenticacaoService;
import br.com.libraryplus.service.EmprestimoService;
import br.com.libraryplus.service.FuncionarioService;
import br.com.libraryplus.service.LivroService;
import br.com.libraryplus.service.UsuarioService;

import java.sql.Connection;
import java.sql.SQLException;

public class LibraryPlusCore {

    public static void main(String[] args) {

        try (Connection conexao = DatabaseConfig.getConnection()) {

            System.out.println("Conexão estabelecida com sucesso!");

            montarServicos();

        } catch (SQLException e) {

            System.out.println("Erro ao conectar com o banco.");
            e.printStackTrace();
        }
    }

    private static void montarServicos() {

        // Repositories: implementações concretas usando JDBC
        LivroRepository livroRepository = new LivroDAO();
        UsuarioRepository usuarioRepository = new UsuarioDAO();
        FuncionarioRepository funcionarioRepository = new FuncionarioDAO();
        EmprestimoRepository emprestimoRepository = new EmprestimoDAO();

        // Services: recebem suas dependências pelos construtores
        LivroService livroService =
                new LivroService(livroRepository);

        UsuarioService usuarioService =
                new UsuarioService(usuarioRepository);

        AutenticacaoService autenticacaoService =
                new AutenticacaoService(usuarioRepository);

        FuncionarioService funcionarioService =
                new FuncionarioService(
                        funcionarioRepository,
                        usuarioRepository
                );

        EmprestimoService emprestimoService =
                new EmprestimoService(
                        emprestimoRepository,
                        livroRepository,
                        usuarioRepository,
                        funcionarioRepository
                );

        System.out.println("Services montados com sucesso!");
    }
}