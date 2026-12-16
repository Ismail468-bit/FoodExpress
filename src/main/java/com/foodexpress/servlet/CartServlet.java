
package com.foodexpress.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.foodexpress.dao.CartDAO;
import com.foodexpress.daoimpl.CartDAOImpl;
import com.foodexpress.model.CartItem;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final CartDAO cartDAO = new CartDAOImpl();

    // Display shopping cart
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        response.setHeader("Cache-Control", "no-store");

        int userId = (Integer) session.getAttribute("userId");

        List<CartItem> cartItems =
            cartDAO.getCartItems(userId);

        BigDecimal subtotal = BigDecimal.ZERO;
        boolean allAvailable = true;

        for (CartItem item : cartItems) {

            subtotal = subtotal.add(item.getTotalPrice());

            if (!item.isAvailable()) {
                allAvailable = false;
            }
        }

        BigDecimal deliveryFee = cartItems.isEmpty()
            ? BigDecimal.ZERO
            : new BigDecimal("30.00");

        BigDecimal totalAmount =
            subtotal.add(deliveryFee);

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("subtotal", subtotal);
        request.setAttribute("deliveryFee", deliveryFee);
        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("allAvailable", allAvailable);

        request.getRequestDispatcher("/cart.jsp")
               .forward(request, response);
    }

    // Add, update or remove cart items
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );
            return;
        }

        // Validate CSRF token
        String token =
            (String) session.getAttribute("csrfToken");

        if (token == null ||
            !token.equals(request.getParameter("csrfToken"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String action = request.getParameter("action");

        if (action == null) {
            response.sendError(400);
            return;
        }

        boolean success;

        try {

            int itemId = Integer.parseInt(
                request.getParameter("itemId")
            );

            if (itemId <= 0) {
                response.sendError(400);
                return;
            }

            switch (action) {

                case "add":

                    success = cartDAO.addItem(
                        userId, itemId
                    );

                    break;

                case "update":

                    int quantity = Integer.parseInt(
                        request.getParameter("quantity")
                    );

                    success = cartDAO.updateQuantity(
                        userId, itemId, quantity
                    );

                    break;

                case "remove":

                    success = cartDAO.removeItem(
                        userId, itemId
                    );

                    break;

                default:

                    response.sendError(400);
                    return;
            }

        } catch (NumberFormatException e) {

            response.sendError(400);
            return;
        }

        response.sendRedirect(
            request.getContextPath() + "/cart"
            + (success ? "?success=true" : "?error=true")
        );
    }
}
