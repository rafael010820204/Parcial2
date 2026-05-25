package com.saintseiya.dao;

import com.saintseiya.model.Armadura;
import com.saintseiya.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArmaduraDAO {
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

    public int insertReturningId(Armadura armadura) {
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

    public List<Armadura> findByTipo(String tipo) {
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
