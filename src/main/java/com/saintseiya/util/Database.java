package com.saintseiya.util;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();
    private static final String URL = DOTENV.get("DB_URL");
    private static final String USER = DOTENV.get("DB_USER");
    private static final String PASSWORD = DOTENV.get("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        String url = URL != null ? URL : System.getenv("DB_URL");
        String user = USER != null ? USER : System.getenv("DB_USER");
        String password = PASSWORD != null ? PASSWORD : System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new SQLException("Missing database credentials. Configure .env with DB_URL, DB_USER and DB_PASSWORD.");
        }

        return DriverManager.getConnection(url, user, password);
    }
}
