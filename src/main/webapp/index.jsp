 <%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 	 <!DOCTYPE html>
 	 <html>
 	 <head>
 	 <meta charset = "UTF-8">
 	 <meta name= "viewport" content="width=device-width, initial-scale=1.0">
 	 
 	 <title>Food Ordering System</title>
 	  <link rel="stylesheet"
      href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <!-- Navigation Bar -->
    <nav class="navbar">

        <div class="logo">
            FoodExpress
        </div>

        <div>
            <a href="index.jsp">Home</a>
            <a href="${pageContext.request.contextPath}/restaurants">Restaurants</a>
            <a href="login.jsp">Login</a>
            <a href="signup.jsp">Register</a>
        </div>

    </nav>

    <!-- Hero Section -->
    <section class="hero">

        <h1>Delicious Food Delivered To Your Door</h1>

        <p>Discover the best restaurants around you.</p>

        <input type="text" placeholder="Search restaurants or food">

        <button type="button">Search</button>

    </section>
    <a href="restaurants.jsp" class="restaurant-btn">
    Explore Restaurants
</a>

    <!-- Restaurant Section -->
    <section class="restaurants">

        <h2>Popular Restaurants</h2>

        <div class="restaurant-container">

            <div class="restaurant-card">
                <h3>Pizza Palace</h3>
                <p>Italian Food | 4.5 ⭐</p>
            </div>

            <div class="restaurant-card">
                <h3>Spice Garden</h3>
                <p>Indian Food | 4.3 ⭐</p>
            </div>

            <div class="restaurant-card">
                <h3> Burger House</h3>
                <p>Fast Food | 4.2 ⭐</p>
            </div>

        </div>

    </section>
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>
 	 