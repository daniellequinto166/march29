package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import net.proteanit.sql.DbUtils;

public class config {
    
   

    private static final String URL = "jdbc:sqlite:tbl_user.db";

    public static Connection getConnection() {
         try {
        Connection conn = DriverManager.getConnection(URL);

        try (PreparedStatement pst1 = conn.prepareStatement("PRAGMA journal_mode=WAL;");
             PreparedStatement pst2 = conn.prepareStatement("PRAGMA busy_timeout = 5000;")) {

            pst1.execute();
            pst2.execute();
        }

        return conn;

    } catch (SQLException e) {
        System.out.println("DB connection failed: " + e.getMessage());
        return null;
    }
    }

    // ✅ INSERT / UPDATE / DELETE
    public static void addRecord(String sql, Object... values) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            pstmt.executeUpdate();
            System.out.println("Record added successfully!");

        } catch (SQLException e) {
            System.out.println("Error adding record: " + e.getMessage());
        }
    }

    // ✅ LOGIN AUTHENTICATION
    public String authenticate(String sql, Object... values) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("type");
                }
            }

        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
        return null;
    }

    // ✅ DISPLAY DATA TO JTABLE
    public void displayData(String sql, javax.swing.JTable table) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (SQLException e) {
            System.out.println("Error displaying data: " + e.getMessage());
        }
    }

    private config() {
        // prevent instantiation
    }
    
}
