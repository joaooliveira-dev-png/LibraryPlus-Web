package br.com.libraryplus.config;

import java.sql.Connection;
import java.sql.SQLException;

public class LibraryPlusCore {

    public static void main(String[] args) {

        try (Connection conexao = DatabaseConfig.getConnection()) {

            System.out.println("Conexão estabelecida com sucesso!");

        } catch (SQLException e) {

            System.out.println("Erro ao conectar com o banco.");
            e.printStackTrace();
        }
    }
}
