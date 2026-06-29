package hua.dit.web.project.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Database {
    private Database() {
    }

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = buildUrl();
        String user = getConfig("DB_USER", "root");
        String password = getConfig("DB_PASSWORD", "");

        return DriverManager.getConnection(url, user, password);
    }

    private static String getConfig(String name, String fallback) {
        String value = System.getenv(name);
        System.out.println(name + System.getenv(name));
        if (value == null || value.isBlank()) {
            return fallback;
        }
        return value;
    }

    private static String buildUrl() {
        String host = getConfig("DB_URL_HOST", "jdbc:mysql://localhost:3306");
        String dbName = getConfig("DB_NAME", "projectdb");
        String useSSL = getConfig("USE_SSL", "false");
        String allowPublicKeyRetrieval = getConfig("ALLOW_PUBLIC_KEY_RETRIEVAL", "true");
        String serverTimezone = getConfig("SERVER_TIMEZONE", "UTC");

        return "%s/%s?useSSL=%s&allowPublicKeyRetrieval=%s&serverTimezone=%s"
                .formatted(host, dbName, useSSL, allowPublicKeyRetrieval, serverTimezone);
    }


}
