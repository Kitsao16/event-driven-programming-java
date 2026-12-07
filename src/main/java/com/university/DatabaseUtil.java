package com.university;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseUtil {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/university_db";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private DatabaseUtil() {
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("UNIVERSITY_DB_URL", DEFAULT_URL);
        String user = System.getenv().getOrDefault("UNIVERSITY_DB_USER", DEFAULT_USER);
        String password = System.getenv().getOrDefault("UNIVERSITY_DB_PASSWORD", DEFAULT_PASSWORD);
        return DriverManager.getConnection(url, user, password);
    }
}

