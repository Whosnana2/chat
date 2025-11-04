package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {

    private static final String DB_HOST = System.getenv().getOrDefault("DB_HOST", "localhost");
    private static final String DB_PORT = System.getenv().getOrDefault("DB_PORT", "3306");
    private static final String DB_NAME = System.getenv().getOrDefault("DB_NAME", "chatapp");
    private static final String DB_USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String DB_PASS = System.getenv().getOrDefault("DB_PASS", "1379513Dima");

    private static final String URL =
            "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME +
                    "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8";

    private static final int POOL_SIZE = 5;
    private static final List<Connection> pool = new ArrayList<>();

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            for (int i = 0; i < POOL_SIZE; i++) {
                pool.add(DriverManager.getConnection(URL, DB_USER, DB_PASS));
            }
            System.out.println("✅ DB connection initialized: " + URL);
        } catch (Exception e) {
            throw new RuntimeException("❌ DB init error: " + e.getMessage(), e);
        }
    }

    public synchronized static Connection getConnection() throws SQLException {
        if (pool.isEmpty()) {
            return DriverManager.getConnection(URL, DB_USER, DB_PASS);
        }
        return pool.remove(pool.size() - 1);
    }

    public synchronized static void returnConnection(Connection conn) {
        if (conn != null && pool.size() < POOL_SIZE) pool.add(conn);
    }
}
