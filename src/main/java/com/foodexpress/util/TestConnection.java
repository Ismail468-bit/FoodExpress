
package com.foodexpress.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestConnection {

    public static void main(String[] args) {

        String sql = "SELECT * FROM restaurants";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("Database connected successfully!");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("restaurant_id") + " - " +
                    rs.getString("restaurant_name")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
