package org.key0.singleton.PolaczenieBD;

import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;

public class MockConnectionFactory {

    public static Connection createMockConnection(AtomicBoolean isBroken) {
        ResultSetMetaData mockMetaData = (ResultSetMetaData) Proxy.newProxyInstance(
                ResultSetMetaData.class.getClassLoader(),
                new Class<?>[]{ResultSetMetaData.class},
                (proxy, method, args) -> "getColumnCount".equals(method.getName()) ? 0 : null
        );

        ResultSet mockResultSet = (ResultSet) Proxy.newProxyInstance(
                ResultSet.class.getClassLoader(),
                new Class<?>[]{ResultSet.class},
                (proxy, method, args) -> switch (method.getName()) {
                    case "next" -> false;
                    case "getMetaData" -> mockMetaData;
                    default -> null;
                }
        );

        PreparedStatement mockStatement = (PreparedStatement) Proxy.newProxyInstance(
                PreparedStatement.class.getClassLoader(),
                new Class<?>[]{PreparedStatement.class},
                (proxy, method, args) -> {
                    if (isBroken.get() && !"close".equals(method.getName())) {
                        throw new SQLException("Symulowany błąd sieci w PreparedStatement");
                    }
                    return "executeQuery".equals(method.getName()) ? mockResultSet : null;
                }
        );

        return (Connection) Proxy.newProxyInstance(
                Connection.class.getClassLoader(),
                new Class<?>[]{Connection.class},
                (proxy, method, args) -> {
                    String methodName = method.getName();

                    if ("isClosed".equals(methodName)) {
                        return isBroken.get();
                    }
                    if ("isValid".equals(methodName)) {
                        return !isBroken.get();
                    }
                    if ("close".equals(methodName)) {
                        isBroken.set(true);
                        return null;
                    }
                    if (isBroken.get()) {
                        throw new SQLException("Symulowany błąd sieci: Socket closed / Connection reset");
                    }
                    if ("prepareStatement".equals(methodName)) {
                        return mockStatement;
                    }
                    return null;
                }
        );
    }
}