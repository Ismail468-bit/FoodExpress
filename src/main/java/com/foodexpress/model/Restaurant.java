
package com.foodexpress.model;

public class Restaurant {

    private int restaurantId;
    private String restaurantName;
    private String description;
    private String address;
    private double rating;
    private boolean active;

    // Default Constructor
    public Restaurant() {
    }

    // Parameterized Constructor
    public Restaurant(int restaurantId, String restaurantName,
                      String description, String address,
                      double rating, boolean active) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.description = description;
        this.address = address;
        this.rating = rating;
        this.active = active;
    }

    // Getters and Setters

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
