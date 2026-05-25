package com.saintseiya.dao;

import com.saintseiya.model.Caballero;
import com.saintseiya.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CaballeroDAO {
    public List<Caballero> findAll() {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id FROM caballero ORDER BY id";
        return queryList(sql);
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

    public void insert(Caballero caballero) {
        String sql = "INSERT INTO caballero(nombre, constelacion, rango, cosmos, nivel_poder, armadura_id) VALUES (?, ?, ?, ?, ?, ?)";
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

    public List<Caballero> findByCondition(String condition) {
        String sql = "SELECT id, nombre, constelacion, rango, cosmos, nivel_poder, armadura_id FROM caballero WHERE " + condition + " ORDER BY id";
        return queryList(sql);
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
