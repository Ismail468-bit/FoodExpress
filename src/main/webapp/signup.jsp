
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Register - FoodExpress</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <nav class="navbar">

        <div class="logo">
            FoodExpress
        </div>

        <div>

            <a href="${pageContext.request.contextPath}/index.jsp">
                Home
            </a>

            <a href="${pageContext.request.contextPath}/login.jsp">
                Login
            </a>

        </div>

    </nav>

    <section class="register-container">

        <div class="register-box">

            <h2>Create Your Account</h2>

            <p>Join FoodExpress and order your favourite food.</p>

            <!-- Display Registration Error -->

            <% if (request.getAttribute("error") != null) { %>

                <p style="color: red; text-align: center;">
                    <%= request.getAttribute("error") %>
                </p>

            <% } %>

            <!-- Registration Form -->

            <form action="${pageContext.request.contextPath}/register"
                  method="post">

                <label>Full Name</label>

                <input type="text"
                       name="fullName"
                       placeholder="Enter your full name"
                       maxlength="100"
                       autocomplete="name"
                       required>

                <label>Email Address</label>

                <input type="email"
                       name="email"
                       placeholder="Enter your email"
                       maxlength="100"
                       autocomplete="email"
                       required>

                <label>Phone Number</label>

                <input type="tel"
                       name="phone"
                       placeholder="Enter your phone number"
                       pattern="[0-9]{10}"
                       maxlength="10"
                       autocomplete="tel"
                       required>

                <label>Password</label>

                <input type="password"
                       name="password"
                       placeholder="Create password"
                       minlength="15"
                       maxlength="128"
                       autocomplete="new-password"
                       required>

                <small>Use at least 15 characters.</small>

                <label>Confirm Password</label>

                <input type="password"
                       name="confirmPassword"
                       placeholder="Confirm password"
                       minlength="15"
                       maxlength="128"
                       autocomplete="new-password"
                       required>

                <button type="submit">
                    Create Account
                </button>

            </form>

            <p class="login-link">

                Already have an account?

                <a href="${pageContext.request.contextPath}/login.jsp">
                    Login here
                </a>

            </p>

        </div>

    </section>

</body>

</html>
