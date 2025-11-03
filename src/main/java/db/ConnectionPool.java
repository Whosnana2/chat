package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {
    private static final String URL = "jdbc:mysql://host.docker.internal:3306/chatapp?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "1379513Dima";

    private static final int POOL_SIZE = 5;
    private static final List<Connection> pool = new ArrayList<>();

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            for (int i = 0; i < POOL_SIZE; i++) {
                pool.add(DriverManager.getConnection(URL, USER, PASS));
            }
            System.out.println("Connected to LOCAL MySQL from Docker!");
        } catch (Exception e) {
            throw new RuntimeException("Failed to init connection pool: " + e.getMessage(), e);
        }
    }

    public synchronized static Connection getConnection() throws SQLException {
        if (pool.isEmpty()) {
            return DriverManager.getConnection(URL, USER, PASS);
        }
        return pool.remove(pool.size() - 1);
    }

    public synchronized static void returnConnection(Connection conn) {
        if (conn != null && pool.size() < POOL_SIZE) {
            pool.add(conn);
        }
    }
}
