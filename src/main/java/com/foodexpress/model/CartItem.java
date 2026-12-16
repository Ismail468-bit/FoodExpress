
package com.foodexpress.model;

import java.math.BigDecimal;

public class CartItem {

    private int itemId;
    private String itemName;
    private String restaurantName;
    private BigDecimal price;
    private int quantity;
    private boolean available;

    public CartItem() {
    }

    public CartItem(int itemId, String itemName,
                    String restaurantName,
                    BigDecimal price, int quantity,
                    boolean available) {

        this.itemId = itemId;
        this.itemName = itemName;
        this.restaurantName = restaurantName;
        this.price = price;
        this.quantity = quantity;
        this.available = available;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public BigDecimal getTotalPrice() {
        return price.multiply(
            BigDecimal.valueOf(quantity)
        );
    }
}
