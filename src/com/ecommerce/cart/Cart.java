package com.ecommerce.cart;

import java.util.ArrayList;
import java.util.List;

/**
 * Cart represents a user's shopping cart.
 * Each user has their own cart containing multiple cart items.
 */
public class Cart {
    private int userId;
    private List<CartItem> items;

    /**
     * Constructor to create a cart for a specific user
     * 
     * @param userId The ID of the user who owns this cart
     */
    public Cart(int userId) {
        this.userId = userId;
        this.items = new ArrayList<>();
    }

    // Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items); // Return a copy to maintain encapsulation
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    /**
     * Add an item to the cart
     * 
     * @param item The cart item to add
     */
    public void addItem(CartItem item) {
        items.add(item);
    }

    /**
     * Remove an item from the cart
     * 
     * @param item The cart item to remove
     */
    public void removeItem(CartItem item) {
        items.remove(item);
    }

    /**
     * Clear all items from the cart
     */
    public void clear() {
        items.clear();
    }

    /**
     * Check if the cart is empty
     * 
     * @return true if cart has no items, false otherwise
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public String toString() {
        return "Cart{" +
                "userId=" + userId +
                ", itemCount=" + items.size() +
                '}';
    }
}
