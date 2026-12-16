
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="com.foodexpress.model.CartItem" %>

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
    List<CartItem> cartItems =
        (List<CartItem>) request.getAttribute("cartItems");

    if (cartItems == null) {
        response.sendRedirect(
            request.getContextPath() + "/cart"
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

    <title>My Cart - FoodExpress</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <style>

        .cart-item {
            background: white;
            padding: 20px;
            margin-bottom: 15px;
            border-radius: 10px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.08);
        }

        .cart-item form {
            display: inline-block;
            margin: 10px 5px;
        }

        .cart-item input[type="number"] {
            width: 65px;
            padding: 8px;
        }

        .cart-item button {
            background: #e53935;
            color: white;
            border: none;
            padding: 10px 15px;
            border-radius: 5px;
            cursor: pointer;
        }

    </style>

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

        <a href="${pageContext.request.contextPath}/cart">
            Cart
        </a>

        <span>
            Welcome, <%= escapeHtml(
                (String) session.getAttribute("fullName")
            ) %>
        </span>

        <form action="${pageContext.request.contextPath}/logout"
              method="post" style="display:inline;">

            <input type="hidden"
                   name="csrfToken"
                   value="${sessionScope.csrfToken}">

            <button type="submit">Logout</button>

        </form>

    </div>

</nav>

<!-- Shopping Cart Section -->

<section class="cart-page">

    <h1>My Shopping Cart</h1>

    <% if ("true".equals(request.getParameter("success"))) { %>

        <p style="color:green;">
            Cart updated successfully!
        </p>

    <% } %>

    <% if ("true".equals(request.getParameter("error"))) { %>

        <p style="color:red;">
            Unable to update cart. Please try again.
        </p>

    <% } %>

    <div id="cart-items">

        <% if (cartItems.isEmpty()) { %>

            <h2>Your cart is empty!</h2>

            <p>Add your favourite food to get started.</p>

            <a href="${pageContext.request.contextPath}/restaurants"
               class="checkout-btn">

                Explore Restaurants

            </a>

        <% } else { %>

            <% for (CartItem item : cartItems) { %>

                <div class="cart-item">

                    <h2>
                        <%= escapeHtml(item.getItemName()) %>
                    </h2>

                    <p>
                        <%= escapeHtml(item.getRestaurantName()) %>
                    </p>

                    <p>
                        Price: ₹<%= item.getPrice().toPlainString() %>
                    </p>

                    <% if (!item.isAvailable()) { %>

                        <p style="color:red;">
                            This item is currently unavailable.
                        </p>

                    <% } %>

                    <!-- Update Quantity -->

                    <form action="${pageContext.request.contextPath}/cart"
                          method="post">

                        <input type="hidden"
                               name="action"
                               value="update">

                        <input type="hidden"
                               name="itemId"
                               value="<%= item.getItemId() %>">

                        <input type="hidden"
                               name="csrfToken"
                               value="${sessionScope.csrfToken}">

                        <label>Quantity:</label>

                        <input type="number"
                               name="quantity"
                               min="1"
                               max="99"
                               value="<%= item.getQuantity() %>"
                               required>

                        <button type="submit">
                            Update
                        </button>

                    </form>

                    <!-- Remove Item -->

                    <form action="${pageContext.request.contextPath}/cart"
                          method="post">

                        <input type="hidden"
                               name="action"
                               value="remove">

                        <input type="hidden"
                               name="itemId"
                               value="<%= item.getItemId() %>">

                        <input type="hidden"
                               name="csrfToken"
                               value="${sessionScope.csrfToken}">

                        <button type="submit">
                            Remove
                        </button>

                    </form>

                    <h3>
                        Total:
                        ₹<%= item.getTotalPrice().toPlainString() %>
                    </h3>

                </div>

            <% } %>

        <% } %>

    </div>

    <!-- Order Summary -->

    <div class="cart-summary">

        <h2>Order Summary</h2>

        <p id="subtotal">
            Subtotal: ₹${subtotal}
        </p>

        <p>
            Delivery Fee: ₹${deliveryFee}
        </p>

        <h3 id="total">
            Total Amount: ₹${totalAmount}
        </h3>

        <% if (!cartItems.isEmpty()) { %>

            <% if (!Boolean.TRUE.equals(
                    request.getAttribute("allAvailable"))) { %>

                <p style="color:red;">
                    Remove unavailable items before checkout.
                </p>

            <% } %>

            <button type="button"
                    class="checkout-btn"
                    disabled
                    style="opacity:0.6; cursor:not-allowed;">

                Proceed to Checkout

            </button>

        <% } %>

    </div>

</section>

</body>

</html>
