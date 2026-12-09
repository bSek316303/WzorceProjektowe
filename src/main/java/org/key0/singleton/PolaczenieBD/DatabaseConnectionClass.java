package org.key0.singleton.PolaczenieBD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnectionClass {
    private static volatile DatabaseConnectionClass instance;
    private Connection connection;

    private static final String URL = "jdbc:mysql://localhost:3306/lab_singleton?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private DatabaseConnectionClass() {
        try {
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("[KLASA] Inicjalizacja instancji i połączenie z bazą lab_singleton.");
        } catch (SQLException e) {
            throw new RuntimeException("Błąd połączenia z MySQL (sprawdź czy XAMPP działa): " + e.getMessage(), e);
        }
    }

    public static DatabaseConnectionClass getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnectionClass.class) {
                if (instance == null) {
                    instance = new DatabaseConnectionClass();
                }
            }
        }
        return instance;
    }

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public Connection getConnection() {
        return connection;
    }

    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed() && connection.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }

    public void executeQuery(String sql) throws SQLException {
        if (!isConnected()) {
            throw new SQLException("Połączenie z bazą zostało zerwane! Nie można wykonać: " + sql);
        }
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            System.out.println("[KLASA] Wyniki dla: " + sql);
            int cols = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    System.out.print(rs.getString(i) + (i < cols ? " | " : ""));
                }
                System.out.println();
            }
        }
    }
}