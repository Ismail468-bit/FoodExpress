 
package com.foodexpress.servlet;

import java.io.IOException;
import java.util.Locale;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.foodexpress.model.User;
import com.foodexpress.dao.UserDAO;
import com.foodexpress.daoimpl.UserDAOImpl;
import com.foodexpress.util.PasswordUtil;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword =
            request.getParameter("confirmPassword");

        // Validate required fields
        if (fullName == null || fullName.isBlank() ||
            email == null || email.isBlank() ||
            phone == null || phone.isBlank() ||
            password == null ||
            confirmPassword == null) {

            showError(request, response,
                      "Please fill all the fields.");
            return;
        }

        fullName = fullName.trim();
        email = email.trim().toLowerCase(Locale.ROOT);
        phone = phone.trim();

        // Validate name
        if (fullName.length() > 100) {

            showError(request, response, "Name is too long.");
            return;
        }

        // Validate email
        if (email.length() > 100 ||
            !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            showError(request, response,
                      "Enter a valid email address.");
            return;
        }

        // Validate phone number
        if (!phone.matches("[0-9]{10}")) {

            showError(request, response,
                      "Enter a valid 10-digit phone number.");
            return;
        }

        // Validate password length
        if (password.length() < 15 ||
            password.length() > 128) {

            showError(request, response,
                      "Password must contain 15 to 128 characters.");
            return;
        }

        // Check password confirmation
        if (!password.equals(confirmPassword)) {

            showError(request, response,
                      "Passwords do not match.");
            return;
        }

        // Create User object
        User user = new User();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setPasswordHash(
            PasswordUtil.hashPassword(password)
        );
        user.setRole("CUSTOMER");

        // Insert user into database
        boolean registered = userDAO.registerUser(user);

        if (registered) {

            response.sendRedirect(
                request.getContextPath() +
                "/login.jsp?registered=true"
            );

        } else {

            showError(request, response,
                      "Email is already registered.");
        }
    }

    private void showError(HttpServletRequest request,
                           HttpServletResponse response,
                           String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);

        request.getRequestDispatcher("/signup.jsp")
               .forward(request, response);
    }
}
