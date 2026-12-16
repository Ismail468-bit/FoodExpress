 
package com.foodexpress.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.foodexpress.dao.MenuItemDAO;
import com.foodexpress.daoimpl.MenuItemDAOImpl;
import com.foodexpress.model.MenuItem;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final MenuItemDAO menuDAO =
            new MenuItemDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantId;

        try {
            restaurantId = Integer.parseInt(
                request.getParameter("restaurantId")
            );

            if (restaurantId <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            response.sendRedirect(
                request.getContextPath() + "/restaurants"
            );

            return;
        }

        List<MenuItem> menuItems =
            menuDAO.getMenuByRestaurantId(restaurantId);

        request.setAttribute("menuItems", menuItems);
        request.setAttribute("restaurantId", restaurantId);

        request.getRequestDispatcher("/menu.jsp")
               .forward(request, response);
    }
}
