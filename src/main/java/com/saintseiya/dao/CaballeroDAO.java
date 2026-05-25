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
     */
    public void insert(Caballero caballero) {
        String sql = "INSERT INTO caballero(nombre, constelacion, rango, cosmos, nivel_poder, armadura_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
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

    // ======= Filtros complejos (Requisito 6/20) - SIN concatenar SQL =======

    /** Filtro complejo: nivel_poder > X */
    public List<Caballero> obtenerCaballerosConNivelPoderMayor(int nivel) {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id " +
                "FROM caballero WHERE nivel_poder > ? ORDER BY id";
        return queryListConNivelYParams(sql, nivel);
    }

    /** Filtro complejo: nivel_poder BETWEEN A AND B */
    public List<Caballero> obtenerCaballerosConNivelPoderEntre(int a, int b) {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id " +
                "FROM caballero WHERE nivel_poder BETWEEN ? AND ? ORDER BY id";
        return queryListConDosParams(sql, a, b);
    }

    /** Filtro complejo: rango = Oro */
    public List<Caballero> obtenerCaballerosPorRango(String rango) {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id " +
                "FROM caballero WHERE LOWER(rango) = LOWER(?) ORDER BY id";
        List<Caballero> result = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, rango);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO.obtenerCaballerosPorRango: " + e.getMessage());
        }
        return result;
    }

    /** Filtro complejo: caballeros dorados (rango='Oro') */
    public List<Caballero> obtenerCaballerosDorados() {
        return obtenerCaballerosPorRango("Oro");
    }

    /** Filtro complejo: caballeros que NO son Oro (rango != Oro) */
    public List<Caballero> obtenerCaballerosQueNoSonOro() {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id " +
                "FROM caballero WHERE LOWER(rango) <> LOWER(?) ORDER BY id";
        List<Caballero> result = new ArrayList<>();

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "Oro");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO.obtenerCaballerosQueNoSonOro: " + e.getMessage());
        }

        return result;
    }

    // Método legado: se mantiene pero deshabilitado por requisito (no concatenar SQL)
    @Deprecated
    public List<Caballero> findByCondition(String condition) {
        throw new UnsupportedOperationException("findByCondition fue deshabilitado: no concatenar SQL");
    }

    // ======= Helpers =======

    private List<Caballero> queryListConNivelYParams(String sql, int nivel) {
        List<Caballero> caballeros = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, nivel);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    caballeros.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO: " + e.getMessage());
        }
        return caballeros;
    }

    private List<Caballero> queryListConDosParams(String sql, int a, int b) {
        List<Caballero> caballeros = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, a);
            stmt.setInt(2, b);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    caballeros.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en CaballeroDAO: " + e.getMessage());
        }
        return caballeros;
    }

    private List<Caballero> queryList(String sql) {
        List<Caballero> caballeros = new ArrayList<>();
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

