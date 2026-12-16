 
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Checkout - FoodExpress</title>

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <!-- Navigation Bar -->
    <nav class="navbar">
        <div class="logo">FoodExpress</div>

        <div>
            <a href="index.jsp">Home</a>
            <a href="restaurants.jsp">Restaurants</a>
            <a href="menu.jsp">Menu</a>
            <a href="cart.jsp">Cart</a>
        </div>
    </nav>

    <!-- Checkout Section -->
    <section class="checkout-page">

        <h1>Checkout</h1>
        <p>Enter your delivery details to continue.</p>

        <div class="checkout-container">

            <!-- Customer Details -->
            <div class="checkout-form">

                <h2>Delivery Details</h2>

                <form id="checkout-form">

                    <label for="customerName">Full Name</label>
                    <input type="text" id="customerName"
                        placeholder="Enter your full name" required>

                    <label for="phone">Phone Number</label>
                    <input type="tel" id="phone"
                        placeholder="Enter your phone number"
                        pattern="[0-9]{10}" maxlength="10" required>

                    <label for="address">Delivery Address</label>
                    <textarea id="address"
                        placeholder="Enter your complete delivery address"
                        rows="4" required></textarea>

                    <label for="city">City</label>
                    <input type="text" id="city"
                        placeholder="Enter your city" required>

                    <label>Payment Method</label>

                    <div class="payment-option">
                        <input type="radio" id="cod"
                            name="payment" value="COD" checked>
                        <label for="cod">Cash on Delivery</label>
                    </div>

                    <p class="checkout-note">
                        Online payment will be added in a later phase.
                    </p>

                    <button type="button" class="primary-btn"
                        onclick="validateCheckout()">
                        Continue
                    </button>

                </form>

            </div>

            <!-- Order Summary -->
            <div class="checkout-summary">

                <h2>Order Summary</h2>

                <div id="checkout-items">
                    Loading cart items...
                </div>

                <hr>

                <p id="checkout-subtotal">Subtotal: ₹0</p>
                <p id="checkout-delivery">Delivery Fee: ₹0</p>

                <h3 id="checkout-total">Total: ₹0</h3>

            </div>

        </div>

    </section>

    <script src="${pageContext.request.contextPath}/js/script.js"></script>

</body>
</html>
 