
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.foodexpress.model.MenuItem" %>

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
    List<MenuItem> menuItems =
        (List<MenuItem>) request.getAttribute("menuItems");

    if (menuItems == null) {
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

    <title>Food Menu - FoodExpress</title>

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

            <a href="${pageContext.request.contextPath}/login.jsp">
                Login
            </a>

            <a href="${pageContext.request.contextPath}/signup.jsp">
                Register
            </a>

            <a href="${pageContext.request.contextPath}/cart">
    Cart
</a>

        </div>

    </nav>

    <!-- Food Menu Section -->

    <section class="menu-page">

        <h1>Our Food Menu</h1>

        <p>Choose your favourite food and enjoy!</p>

        <div class="menu-container">

            <% if (menuItems.isEmpty()) { %>

                <p>No food items available at the moment.</p>

            <% } else { %>

                <% for (MenuItem item : menuItems) { %>

                    <div class="food-card">

                        <h2>
                            <%= escapeHtml(item.getItemName()) %>
                        </h2>

                        <p>
                            <%= escapeHtml(item.getDescription()) %>
                        </p>

                        <h3>
                            ₹<%= item.getPrice().stripTrailingZeros().toPlainString() %>
                        </h3>

                        
<% if (session.getAttribute("userId") != null) { %>

    <form action="${pageContext.request.contextPath}/cart"
          method="post">

        <input type="hidden" name="action" value="add">

        <input type="hidden"
               name="itemId"
               value="<%= item.getItemId() %>">

        <input type="hidden"
               name="csrfToken"
               value="${sessionScope.csrfToken}">

        <button type="submit">
            Add to Cart
        </button>

    </form>

<% } else { %>

    <a href="${pageContext.request.contextPath}/login.jsp">
        Login to Add to Cart
    </a>

<% } %>


                    </div>

                <% } %>

            <% } %>

        </div>

    </section>

    <!-- JavaScript File -->

    <script src="${pageContext.request.contextPath}/js/script.js">
    </script>

</body>

</html>
