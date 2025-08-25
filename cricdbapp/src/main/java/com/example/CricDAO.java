package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CricDAO {
    public void deleteCric(int id) {
        String sql = "DELETE FROM ply_details WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting cricket player", e);
        }
    }

    private static final String URL  = "jdbc:mysql://localhost:3306/cricket";
    private static final String USER = "root";
    private static final String PASS = "root";
        // ...existing code...
    public void addcricket(String name, int age, String role) {
        addCric(name, age, role);
    }

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL driver not found", e);
        }
    }

    public void addCric(String name, int age , String role) {
        String sql = "INSERT INTO ply_details(name, age, role) VALUES(?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, role);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting cricket player", e);
        }
    }

    public List<Cric> listCric() {
        String sql = "SELECT id, name, age, role FROM ply_details ORDER BY id DESC";
        List<Cric> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Cric(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("role")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching Cricket", e);
        }
        return list;
    }

    public void updateCric(int id, String trim, int age, String trim2) {
        String sql = "UPDATE ply_details SET name = ?, age = ?, role = ? WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, trim);
            ps.setInt(2, age);
            ps.setString(3, trim2);
            ps.setInt(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error updating cricket player", e);
        }
    }

    // Removed duplicate deleteCric(int id) method

}
