 
package com.foodexpress.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.foodexpress.dao.MenuItemDAO;
import com.foodexpress.model.MenuItem;
import com.foodexpress.util.DBConnection;

public class MenuItemDAOImpl implements MenuItemDAO {

    @Override
    public List<MenuItem> getMenuByRestaurantId(int restaurantId) {

        List<MenuItem> menuItems = new ArrayList<>();

        String sql = "SELECT m.* FROM menu_items m "
                   + "JOIN restaurants r "
                   + "ON m.restaurant_id = r.restaurant_id "
                   + "WHERE m.restaurant_id = ? "
                   + "AND m.is_available = TRUE "
                   + "AND r.is_active = TRUE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    MenuItem item = new MenuItem(
                        rs.getInt("item_id"),
                        rs.getInt("restaurant_id"),
                        rs.getString("item_name"),
                        rs.getString("description"),
                        rs.getBigDecimal("price"),
                        rs.getBoolean("is_available")
                    );

                    menuItems.add(item);
                }
            }

        } catch (Exception e) {

            throw new IllegalStateException(
                "Unable to fetch menu items", e
            );
        }

        return menuItems;
    }
}
