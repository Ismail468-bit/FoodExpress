
package com.foodexpress.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection()
            throws SQLException, ClassNotFoundException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        // Local development configuration
        if (url == null || url.isBlank()) {
            url = "jdbc:mysql://localhost:3306/foodexpress_db";
        }

        if (user == null || user.isBlank()) {
            user = "root";
        }

        if (password == null || password.isEmpty()) {
            throw new SQLException("DB_PASSWORD is missing");
        }

        return DriverManager.getConnection(
            url, user, password
        );
    }
}
