
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Login - FoodExpress</title>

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

            <a href="${pageContext.request.contextPath}/signup.jsp">
                Register
            </a>

        </div>

    </nav>

    <!-- Login Section -->

    <section class="register-container">

        <div class="register-box">

            <h2>Welcome Back!</h2>

            <p>Login to continue ordering delicious food.</p>

            <!-- Registration Success Message -->

            <% if ("true".equals(request.getParameter("registered"))) { %>

                <p style="color: green; text-align: center;">
                    Registration successful! Please login.
                </p>

            <% } %>

            <!-- Logout Success Message -->

            <% if ("true".equals(request.getParameter("logout"))) { %>

                <p style="color: green; text-align: center;">
                    Logged out successfully.
                </p>

            <% } %>

            <!-- Login Error Message -->

            <% if (request.getAttribute("error") != null) { %>

                <p style="color: red; text-align: center;">
                    Invalid email or password.
                </p>

            <% } %>

            <!-- Login Form -->

            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <label>Email Address</label>

                <input type="email"
                       name="email"
                       placeholder="Enter your email"
                       maxlength="100"
                       autocomplete="email"
                       required>

                <label>Password</label>

                <input type="password"
                       name="password"
                       placeholder="Enter your password"
                       maxlength="128"
                       autocomplete="current-password"
                       required>

                <button type="submit">
                    Login
                </button>

            </form>

            <p class="login-link">

                Don't have an account?

                <a href="${pageContext.request.contextPath}/signup.jsp">
                    Register here
                </a>

            </p>

        </div>

    </section>

</body>

</html>
