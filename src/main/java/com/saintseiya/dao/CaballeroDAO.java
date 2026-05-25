package com.saintseiya.dao;

import com.saintseiya.model.Caballero;
import com.saintseiya.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad Caballero.
 * Centraliza todas las operaciones de BD relacionadas con caballeros.
 * Usa PreparedStatement para prevenir SQL Injection.
 */
public class CaballeroDAO {
    /**
     * Recupera todos los caballeros de la base de datos.
     * Ordena por ID de menor a mayor.
     * 
     * @return Lista de todos los caballeros, o vacía si no hay registros
     */
    public List<Caballero> findAll() {

        // Consulta simple: SELECT * ordenado por ID
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id FROM caballero ORDER BY id";
        return queryList(sql);
    }

    // Requisito 3: Consultar un registro por ID
    public Caballero obtenerCaballeroPorId(int id) {
        return findById(id);
    }

    public Caballero findById(int id) {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id FROM caballero WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO.findById: " + e.getMessage());
        }
        return null;
    }


    /**
     * Busca caballeros por criterio usando LIKE (búsqueda parcial).
     * Compara contra nombre, constelación y rango (case-insensitive).
     * 
     * @param criterio Palabra clave para buscar
     * @return Lista de caballeros que coincidan con el criterio
     */
    public List<Caballero> findByFilter(String criterio) {
        // Filtro elaborado: búsqueda en múltiples columnas con LIKE (case-insensitive)
        // Usa % para wildcard (ej: buscar "Pegaso" devuelve "pegaso", "PEGASO", etc.)
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id FROM caballero " +
                "WHERE LOWER(nombre) LIKE ? OR LOWER(constelacion) LIKE ? OR LOWER(rango) LIKE ? ORDER BY id";
        List<Caballero> result = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String token = "%" + criterio.toLowerCase() + "%";
            stmt.setString(1, token);
            stmt.setString(2, token);
            stmt.setString(3, token);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO.findByFilter: " + e.getMessage());
        }
        return result;
    }

    /**
     * Inserta un nuevo caballero en la base de datos.
     * Usa PreparedStatement con placeholders (?) para evitar SQL Injection.
     * Los recursos se cierran automáticamente con try-with-resources.
     * 
     * @param caballero Objeto Caballero con los datos a insertar
     */
    public void insert(Caballero caballero) {
        // Query INSERT con placeholders de PreparedStatement
        String sql = "INSERT INTO caballero(nombre, constelacion, rango, cosmos, nivel_poder, armadura_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Asigna valores de forma segura (no vulnerable a SQL Injection)
            stmt.setString(1, caballero.getNombre());
            stmt.setString(2, caballero.getConstelacion());
            stmt.setString(3, caballero.getRango());
            stmt.setString(4, caballero.getCosmos());
            stmt.setInt(5, caballero.getNivelPoder());
            stmt.setInt(6, caballero.getArmaduraId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO.insert: " + e.getMessage());
        }
    }

    /**
     * Ejecuta una consulta con condición personalizada.
     * Permite filtros elaborados como "nivel_poder > 9000" o "rango = 'Oro'".
     * Nota: Esta función concatena SQL; en producción se recomienda usar PreparedStatement.
     * 
     * @param condition Condición SQL (ej: "nivel_poder > 9000")
     * @return Lista de caballeros que cumplen la condición
     */
    public List<Caballero> findByCondition(String condition) {
        // Filtro dinámico: concatena la condición personalizada
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id FROM caballero WHERE " + condition + " ORDER BY id";
        return queryList(sql);
    }

    /**
     * Método auxiliar para ejecutar SELECT queries y mapear resultados a objetos Caballero.
     * Convierte ResultSet en Lista de objetos (mapeo objeto-relacional).
     * 
     * @param sql Query SELECT a ejecutar
     * @return Lista de Caballeros obtenidos de la consulta
     */
    private List<Caballero> queryList(String sql) {
        List<Caballero> caballeros = new ArrayList<>();
        // Try-with-resources: cierra automáticamente Connection, PreparedStatement y ResultSet
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                caballeros.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO.queryList: " + e.getMessage());
        }
        return caballeros;
    }

    /**
     * Mapea una fila del ResultSet a un objeto Caballero (ORM).
     * Convierte datos de BD a objeto Java de forma segura.
     * 
     * @param rs ResultSet con la fila actual
     * @return Objeto Caballero con datos de la fila
     * @throws SQLException si hay error al leer de ResultSet
     */
    private Caballero mapRow(ResultSet rs) throws SQLException {
        return new Caballero(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("constelacion"),
                rs.getString("rango"),
                rs.getString("cosmos"),
                rs.getInt("nivel_poder"),
                rs.getInt("armadura_id")
        );
    }
}
