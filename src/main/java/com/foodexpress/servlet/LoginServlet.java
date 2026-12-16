 
package com.foodexpress.servlet;

import java.io.IOException;
import java.util.Locale;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.foodexpress.model.User;
import com.foodexpress.dao.UserDAO;
import com.foodexpress.daoimpl.UserDAOImpl;
import com.foodexpress.util.PasswordUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.isBlank() ||
            password == null || password.isBlank() ||
            email.length() > 100 ||
            password.length() > 128) {

            showError(request, response,
                      "Please enter valid login details.");
            return;
        }

        email = email.trim().toLowerCase(Locale.ROOT);

        User user = userDAO.getUserByEmail(email);

        if (user != null &&
            PasswordUtil.verifyPassword(
                password, user.getPasswordHash())) {

            HttpSession oldSession =
                request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession session = request.getSession(true);

            session.setAttribute("userId",
                                 user.getUserId());

            session.setAttribute("fullName",
                                 user.getFullName());

            session.setAttribute("email",
                                 user.getEmail());

            session.setAttribute("role",
                                 user.getRole());

            session.setAttribute("csrfToken",
                                 UUID.randomUUID().toString());

            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(
                request.getContextPath() + "/restaurants"
            );

        } else {

            showError(request, response,
                      "Invalid email or password.");
        }
    }

    private void showError(HttpServletRequest request,
                           HttpServletResponse response,
                           String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);

        request.getRequestDispatcher("/login.jsp")
               .forward(request, response);
    }
}