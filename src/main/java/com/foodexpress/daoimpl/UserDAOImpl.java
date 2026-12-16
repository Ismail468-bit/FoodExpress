
package com.foodexpress.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.foodexpress.dao.UserDAO;
import com.foodexpress.model.User;
import com.foodexpress.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    // Register a new customer
    @Override
    public boolean registerUser(User user) {

        String sql = "INSERT INTO users "
                   + "(full_name, email, phone, password_hash, role) "
                   + "VALUES (?, ?, ?, ?, 'CUSTOMER')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.setString(4, user.getPasswordHash());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            // Duplicate email
            if (e.getErrorCode() == 1062) {
                return false;
            }

            throw new IllegalStateException(
                "Unable to register user", e
            );

        } catch (ClassNotFoundException e) {

            throw new IllegalStateException(
                "Database driver not found", e
            );
        }
    }

    // Retrieve user by email
    @Override
    public User getUserByEmail(String email) {

        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new User(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("password_hash"),
                        rs.getString("role")
                    );
                }
            }

        } catch (Exception e) {

            throw new IllegalStateException(
                "Unable to retrieve user", e
            );
        }

        return null;
    }
}
