
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.foodexpress.model.Restaurant" %>

<%!
    private String escapeHtml(String value) {
        if (value == null) return "";

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    List<Restaurant> restaurants =
        (List<Restaurant>) request.getAttribute("restaurants");

    if (restaurants == null) {
        response.sendRedirect(
            request.getContextPath() + "/restaurants"
        );
        return;
    }
%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Restaurants - FoodExpress</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<!-- Navigation Bar -->


<nav class="navbar">

    <div class="logo">FoodExpress</div>

    <div>

        <a href="${pageContext.request.contextPath}/index.jsp">
            Home
        </a>

        <a href="${pageContext.request.contextPath}/restaurants">
            Restaurants
        </a>

        <% if (session.getAttribute("userId") == null) { %>

            <a href="${pageContext.request.contextPath}/login.jsp">
                Login
            </a>

            <a href="${pageContext.request.contextPath}/signup.jsp">
                Register
            </a>

        <% } else { %>

            <span>
                Welcome, <%= escapeHtml(
                    (String) session.getAttribute("fullName")
                ) %>
            </span>

            <a href="${pageContext.request.contextPath}/cart">
    Cart
</a>

            <form action="${pageContext.request.contextPath}/logout"
                  method="post"
                  style="display: inline;">

                <input type="hidden"
                       name="csrfToken"
                       value="${sessionScope.csrfToken}">

                <button type="submit">Logout</button>

            </form>

        <% } %>

    </div>

</nav>

<!-- Restaurant Section -->

<section class="restaurant-page">

    <h1>Explore Restaurants</h1>

    <p>
        Discover delicious food from your favourite restaurants.
    </p>

    <div class="restaurant-container">

        <% if (restaurants.isEmpty()) { %>

            <p>No restaurants available at the moment.</p>

        <% } else { %>

            <% for (Restaurant r : restaurants) { %>

                <div class="restaurant-card">

                    <h2>
                        <%= escapeHtml(r.getRestaurantName()) %>
                    </h2>

                    <p>
                        <%= escapeHtml(r.getDescription()) %>
                    </p>

                    <p>
                        📍 <%= escapeHtml(r.getAddress()) %>
                    </p>

                    <p>
                        ⭐ <%= r.getRating() %> Rating
                    </p>

                    
<a href="${pageContext.request.contextPath}/menu?restaurantId=<%= r.getRestaurantId() %>"
   class="restaurant-btn">
    View Menu
</a>


                </div>

            <% } %>

        <% } %>

    </div>

</section>

</body>

</html>
