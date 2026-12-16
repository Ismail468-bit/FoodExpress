
package com.foodexpress.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/foodexpress_db";

    private static final String USER = "root";

    public static Connection getConnection()
            throws SQLException, ClassNotFoundException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isEmpty()) {
            throw new SQLException(
                "DB_PASSWORD environment variable is missing"
            );
        }

        return DriverManager.getConnection(
            URL, USER, password
        );
    }
}