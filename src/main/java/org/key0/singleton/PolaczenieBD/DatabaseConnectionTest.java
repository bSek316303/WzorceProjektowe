package org.key0.singleton.PolaczenieBD;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;

public class DatabaseConnectionTest {

    public static void main(String[] args) {
        testSingletonUniqueness();
        testConnectionDropOnClassSingleton();
        testConnectionDropOnEnumSingleton();
        System.out.println("\nWSZYSTKIE TESTY ZAKOŃCZONE SUKCESEM!");
    }

    private static void testSingletonUniqueness() {
        DatabaseConnectionClass c1 = DatabaseConnectionClass.getInstance();
        DatabaseConnectionClass c2 = DatabaseConnectionClass.getInstance();
        assertTrue(c1 == c2, "DatabaseConnectionClass powinien zwracać tę samą instancję!");

        DatabaseConnectionEnum e1 = DatabaseConnectionEnum.INSTANCE;
        DatabaseConnectionEnum e2 = DatabaseConnectionEnum.INSTANCE;
        assertTrue(e1 == e2, "DatabaseConnectionEnum powinien zwracać tę samą instancję!");

        System.out.println("[PASS] Test unikalności instancji Singletona.");
    }

    private static void testConnectionDropOnClassSingleton() {
        AtomicBoolean isBroken = new AtomicBoolean(false);
        Connection mockConn = MockConnectionFactory.createMockConnection(isBroken);

        DatabaseConnectionClass db = DatabaseConnectionClass.getInstance();
        db.setConnection(mockConn);

        assertTrue(db.isConnected(), "Połączenie powinno być aktywne na starcie.");
        try {
            db.executeQuery("SELECT 1;");
        } catch (SQLException e) {
            throw new AssertionError("Zapytanie powinno się udać przed zerwaniem!", e);
        }

        isBroken.set(true);
        assertTrue(!db.isConnected(), "isConnected() powinno zwrócić false po zerwaniu.");

        boolean exceptionThrown = false;
        try {
            db.executeQuery("SELECT * FROM klienci;");
        } catch (SQLException e) {
            exceptionThrown = true;
            System.out.println("[INFO] Przechwycono oczekiwany wyjątek zerwania: " + e.getMessage());
        }
        assertTrue(exceptionThrown, "Powinien zostać rzucony SQLException po zerwaniu połączenia!");

        AtomicBoolean isNewConnBroken = new AtomicBoolean(false);
        db.setConnection(MockConnectionFactory.createMockConnection(isNewConnBroken));
        assertTrue(db.isConnected(), "Po odnowieniu połączenie powinno znów działać.");

        System.out.println("[PASS] Test zerwania i przywrócenia połączenia (Klasa).");
    }

    private static void testConnectionDropOnEnumSingleton() {
        AtomicBoolean isBroken = new AtomicBoolean(false);
        Connection mockConn = MockConnectionFactory.createMockConnection(isBroken);

        DatabaseConnectionEnum db = DatabaseConnectionEnum.INSTANCE;
        db.setConnection(mockConn);

        assertTrue(db.isConnected(), "Połączenie enum powinno być aktywne.");

        try {
            mockConn.close();
        } catch (SQLException ignored) {}

        assertTrue(!db.isConnected(), "Połączenie enum powinno być oznaczone jako zerwane.");

        boolean exceptionThrown = false;
        try {
            db.executeQuery("UPDATE konta SET saldo = 100;");
        } catch (SQLException e) {
            exceptionThrown = true;
        }
        assertTrue(exceptionThrown, "Enum Singleton powinien rzucić SQLException przy zerwanym połączeniu!");

        System.out.println("[PASS] Test zerwania połączenia (Enum).");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("BŁĄD TESTU: " + message);
        }
    }
}
