package org.key0.singleton.PolaczenieBD;

import java.sql.SQLException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Demo {
    public static void main(String[] args) {
        DatabaseConnectionClass dbClass1 = DatabaseConnectionClass.getInstance();
        DatabaseConnectionClass dbClass2 = DatabaseConnectionClass.getInstance();
        System.out.println("Czy dbClass1 == dbClass2? " + (dbClass1 == dbClass2));

        DatabaseConnectionEnum dbEnum1 = DatabaseConnectionEnum.INSTANCE;
        DatabaseConnectionEnum dbEnum2 = DatabaseConnectionEnum.INSTANCE;
        System.out.println("Czy dbEnum1 == dbEnum2? " + (dbEnum1 == dbEnum2));

        System.out.println("--------------------------------------------------");

        pobierzUzytkownikow(dbClass1.getConnection());

        System.out.println("--------------------------------------------------");

        pobierzZamowienia(dbEnum1.getConnection());
    }

    private static void pobierzUzytkownikow(Connection conn) {
        String sql = "SELECT id, login, email, rola FROM uzytkownicy";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            System.out.println("TABELA UZYTKOWNICY:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " + rs.getString("login") + " | "
                        + rs.getString("email") + " | " + rs.getString("rola"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void pobierzZamowienia(Connection conn) {
        String sql = "SELECT id, uzytkownik_id, produkt, kwota FROM zamowienia";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            System.out.println("TABELA ZAMOWIENIA:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | User ID: " + rs.getInt("uzytkownik_id")
                        + " | " + rs.getString("produkt") + " | " + rs.getBigDecimal("kwota") + " PLN");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
