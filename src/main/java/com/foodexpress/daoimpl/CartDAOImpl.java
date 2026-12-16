
package com.foodexpress.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodexpress.dao.CartDAO;
import com.foodexpress.model.CartItem;
import com.foodexpress.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    // Add food to cart
    @Override
    public boolean addItem(int userId, int itemId) {

        String checkItem =
            "SELECT m.item_id FROM menu_items m "
            + "JOIN restaurants r "
            + "ON m.restaurant_id = r.restaurant_id "
            + "WHERE m.item_id = ? "
            + "AND m.is_available = TRUE "
            + "AND r.is_active = TRUE";

        String createCart =
            "INSERT INTO carts (user_id) VALUES (?) "
            + "ON DUPLICATE KEY UPDATE cart_id = cart_id";

        String getCart =
            "SELECT cart_id FROM carts "
            + "WHERE user_id = ? FOR UPDATE";

        String checkQuantity =
            "SELECT quantity FROM cart_items "
            + "WHERE cart_id = ? AND item_id = ? "
            + "FOR UPDATE";

        String addItem =
            "INSERT INTO cart_items "
            + "(cart_id, item_id, quantity) VALUES (?, ?, 1) "
            + "ON DUPLICATE KEY UPDATE quantity = quantity + 1";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Check food availability
                try (PreparedStatement ps =
                         con.prepareStatement(checkItem)) {

                    ps.setInt(1, itemId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }
                    }
                }

                // Create cart if it doesn't exist
                try (PreparedStatement ps =
                         con.prepareStatement(createCart)) {

                    ps.setInt(1, userId);
                    ps.executeUpdate();
                }

                // Retrieve customer's cart ID
                int cartId;

                try (PreparedStatement ps =
                         con.prepareStatement(getCart)) {

                    ps.setInt(1, userId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        cartId = rs.getInt("cart_id");
                    }
                }

                // Prevent excessive quantities
                try (PreparedStatement ps =
                         con.prepareStatement(checkQuantity)) {

                    ps.setInt(1, cartId);
                    ps.setInt(2, itemId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next() &&
                            rs.getInt("quantity") >= 99) {

                            con.rollback();
                            return false;
                        }
                    }
                }

                // Insert item or increase quantity
                try (PreparedStatement ps =
                         con.prepareStatement(addItem)) {

                    ps.setInt(1, cartId);
                    ps.setInt(2, itemId);
                    ps.executeUpdate();
                }

                con.commit();
                return true;

            } catch (SQLException | RuntimeException e) {

                con.rollback();
                throw e;
            }

        } catch (Exception e) {

            throw new IllegalStateException(
                "Unable to add item to cart", e
            );
        }
    }

    // Retrieve all cart items
    @Override
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> items = new ArrayList<>();

        String sql =
            "SELECT m.item_id, m.item_name, "
            + "r.restaurant_name, m.price, ci.quantity, "
            + "(m.is_available AND r.is_active) AS available "
            + "FROM carts c "
            + "JOIN cart_items ci ON c.cart_id = ci.cart_id "
            + "JOIN menu_items m ON ci.item_id = m.item_id "
            + "JOIN restaurants r "
            + "ON m.restaurant_id = r.restaurant_id "
            + "WHERE c.user_id = ? "
            + "ORDER BY ci.cart_item_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    CartItem item = new CartItem(
                        rs.getInt("item_id"),
                        rs.getString("item_name"),
                        rs.getString("restaurant_name"),
                        rs.getBigDecimal("price"),
                        rs.getInt("quantity"),
                        rs.getBoolean("available")
                    );

                    items.add(item);
                }
            }

        } catch (Exception e) {

            throw new IllegalStateException(
                "Unable to retrieve cart items", e
            );
        }

        return items;
    }

    // Update item quantity
    @Override
    public boolean updateQuantity(int userId,
                                  int itemId,
                                  int quantity) {

        if (quantity < 1 || quantity > 99) {
            return false;
        }

        String sql =
            "UPDATE cart_items SET quantity = ? "
            + "WHERE item_id = ? AND cart_id = "
            + "(SELECT cart_id FROM carts WHERE user_id = ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, itemId);
            ps.setInt(3, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            throw new IllegalStateException(
                "Unable to update quantity", e
            );
        }
    }

    // Remove item from cart
    @Override
    public boolean removeItem(int userId, int itemId) {

        String sql =
            "DELETE FROM cart_items "
            + "WHERE item_id = ? AND cart_id = "
            + "(SELECT cart_id FROM carts WHERE user_id = ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, itemId);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            throw new IllegalStateException(
                "Unable to remove cart item", e
            );
        }
    }
}
