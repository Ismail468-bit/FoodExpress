package com.foodexpress.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.foodexpress.dao.RestaurantDAO;
import com.foodexpress.model.Restaurant;
import com.foodexpress.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        String sql = "SELECT * FROM restaurants "
                   + "WHERE is_active = TRUE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Restaurant restaurant = new Restaurant(
                    rs.getInt("restaurant_id"),
                    rs.getString("restaurant_name"),
                    rs.getString("description"),
                    rs.getString("address"),
                    rs.getDouble("rating"),
                    rs.getBoolean("is_active")
                );

                restaurants.add(restaurant);
            }

        } catch (Exception e) {
            throw new IllegalStateException(
                "Unable to fetch restaurants", e
            );
        }

        return restaurants;
    }
}
