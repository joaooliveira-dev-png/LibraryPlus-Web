package br.com.libraryplus.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConfig {

    public static Connection getConnection() throws SQLException {

        Properties properties = new Properties();

        try (InputStream input = DatabaseConfig.class
                .getClassLoader()
                .getResourceAsStream("database.properties")) {

            if (input == null) {
                throw new SQLException(
                        "Arquivo database.properties não encontrado."
                );
            }

            properties.load(input);

        } catch (IOException e) {
            throw new SQLException(
                    "Erro ao carregar as configurações do banco.", e
            );
        }

        String url = properties.getProperty("db.url");
        String usuario = properties.getProperty("db.username");
        String senha = properties.getProperty("db.password");

        return DriverManager.getConnection(url, usuario, senha);
    }
}

