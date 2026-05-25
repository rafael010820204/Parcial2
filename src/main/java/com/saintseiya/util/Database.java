package com.saintseiya.util;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión JDBC a PostgreSQL NEON.
 * Las credenciales se cargan desde el archivo .env usando java-dotenv.
 * Como fallback, también busca variables de entorno del sistema.
 */
public class Database {
    // Carga el archivo .env desde la raíz del proyecto
    private static final Dotenv DOTENV = Dotenv.configure().ignoreIfMissing().load();
    // Variables de entorno para la conexión NEON
    private static final String URL = DOTENV.get("DB_URL");
    private static final String USER = DOTENV.get("DB_USER");
    private static final String PASSWORD = DOTENV.get("DB_PASSWORD");

    /**
     * Obtiene una conexión a la base de datos NEON.
     * Utiliza try-with-resources para auto-cerrar conexiones.
     * 
     * @return Connection abierta a NEON
     * @throws SQLException si faltan credenciales o si la conexión falla
     */
    public static Connection getConnection() throws SQLException {
        // Intenta leer desde .env; si no, busca en variables de entorno del sistema
        String url = URL != null ? URL : System.getenv("DB_URL");
        String user = USER != null ? USER : System.getenv("DB_USER");
        String password = PASSWORD != null ? PASSWORD : System.getenv("DB_PASSWORD");

        // Valida que todas las credenciales estén disponibles
        if (url == null || user == null || password == null) {
            throw new SQLException("Missing database credentials. Configure .env with DB_URL, DB_USER and DB_PASSWORD.");
        }

        // Establece la conexión JDBC a NEON
        return DriverManager.getConnection(url, user, password);
    }
}
