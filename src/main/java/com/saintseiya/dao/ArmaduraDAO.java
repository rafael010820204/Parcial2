package com.saintseiya.dao;

import com.saintseiya.model.Armadura;
import com.saintseiya.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad Armadura.
 * Centraliza todas las operaciones de BD relacionadas con armaduras.
 * Implementa CRUD: Create (insert), Read (findAll, findById), Update (no implementado), Delete (no implementado).
 */
public class ArmaduraDAO {
    /**
     * Recupera todas las armaduras de la base de datos.
     * Ordena por ID de menor a mayor.
     * 
     * @return Lista de todas las armaduras, o vacía si no hay registros
     */
    public List<Armadura> findAll() {
        String sql = "SELECT id, nombre, tipo, material, nivel_defensa FROM armadura ORDER BY id";
        List<Armadura> armaduras = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                armaduras.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error en ArmaduraDAO.findAll: " + e.getMessage());
        }
        return armaduras;
    }

    // Requisito 3: Consultar un registro por ID
    public Armadura obtenerArmaduraPorId(int id) {
        return findById(id);
    }

    public Armadura findById(int id) {
        String sql = "SELECT id, nombre, tipo, material, nivel_defensa FROM armadura WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en ArmaduraDAO.findById: " + e.getMessage());
        }
        return null;
    }

    public void insert(Armadura armadura) {
        String sql = "INSERT INTO armadura(nombre, tipo, material, nivel_defensa) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, armadura.getNombre());
            stmt.setString(2, armadura.getTipo());
            stmt.setString(3, armadura.getMaterial());
            stmt.setInt(4, armadura.getNivelDefensa());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error en ArmaduraDAO.insert: " + e.getMessage());
        }
    }

    /**
     * Inserta una nueva armadura y retorna el ID generado automáticamente.
     * Usa RETURNING id (PostgreSQL) para obtener la clave primaria del registro insertado.
     * Esto es útil para asignar la armadura a un caballero inmediatamente después.
     * 
     * @param armadura Objeto Armadura con los datos a insertar
     * @return ID de la armadura insertada, o -1 si hay error
     */
    public int insertReturningId(Armadura armadura) {
        // INSERT con RETURNING: típico de PostgreSQL para obtener claves generadas
        String sql = "INSERT INTO armadura(nombre, tipo, material, nivel_defensa) VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, armadura.getNombre());
            stmt.setString(2, armadura.getTipo());
            stmt.setString(3, armadura.getMaterial());
            stmt.setInt(4, armadura.getNivelDefensa());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en ArmaduraDAO.insertReturningId: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Busca armaduras por tipo específico (Bronce, Oro, Plata, etc.).
     * Filtro de igualdad exacta usando PreparedStatement.
     * 
     * @param tipo Tipo de armadura a buscar
     * @return Lista de armaduras del tipo especificado
     */
    public List<Armadura> findByTipo(String tipo) {
        // Filtro por tipo exacto usando PreparedStatement
        String sql = "SELECT id, nombre, tipo, material, nivel_defensa FROM armadura WHERE tipo = ? ORDER BY id";
        List<Armadura> armaduras = new ArrayList<>();
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, tipo);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    armaduras.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error en ArmaduraDAO.findByTipo: " + e.getMessage());
        }
        return armaduras;
    }

    private Armadura mapRow(ResultSet rs) throws SQLException {
        return new Armadura(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("tipo"),
                rs.getString("material"),
                rs.getInt("nivel_defensa")
        );
    }
}
