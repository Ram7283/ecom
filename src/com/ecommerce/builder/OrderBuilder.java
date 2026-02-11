package com.ecommerce.builder;

import com.ecommerce.cart.CartItem;
import com.ecommerce.orders.Order;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * OrderBuilder implements the Builder Pattern for constructing Order objects.
 * This provides a fluent API for creating complex Order objects step by step.
 * Useful when an object has many optional parameters.
 */
public class OrderBuilder {
    private int orderId;
    private int userId;
    private List<CartItem> items;
    private double totalAmount;
    private LocalDateTime orderDate;
    private String status;

    /**
     * Default constructor
     */
    public OrderBuilder() {
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
        this.status = "PLACED";
    }

    /**
     * Set the order ID
     * 
     * @param orderId The order ID
     * @return This builder for method chaining
     */
    public OrderBuilder setOrderId(int orderId) {
        this.orderId = orderId;
        return this;
    }

    /**
     * Set the user ID
     * 
     * @param userId The user ID
     * @return This builder for method chaining
     */
    public OrderBuilder setUserId(int userId) {
        this.userId = userId;
        return this;
    }

    /**
     * Set the items
     * 
     * @param items The list of cart items
     * @return This builder for method chaining
     */
    public OrderBuilder setItems(List<CartItem> items) {
        this.items = new ArrayList<>(items);
        return this;
    }

    /**
     * Add a single item
     * 
     * @param item The cart item to add
     * @return This builder for method chaining
     */
    public OrderBuilder addItem(CartItem item) {
        this.items.add(item);
        return this;
    }

    /**
     * Set the total amount
     * 
     * @param totalAmount The total amount
     * @return This builder for method chaining
     */
    public OrderBuilder setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
        return this;
    }

    /**
     * Set the order date
     * 
     * @param orderDate The order date
     * @return This builder for method chaining
     */
    public OrderBuilder setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    /**
     * Set the order status
     * 
     * @param status The order status
     * @return This builder for method chaining
     */
    public OrderBuilder setStatus(String status) {
        this.status = status;
        return this;
    }

    /**
     * Build and return the Order object
     * 
     * @return A new Order instance with the configured parameters
     */
    public Order build() {
        Order order = new Order(orderId, userId, items, totalAmount);
        if (orderDate != null) {
            order.setOrderDate(orderDate);
        }
        if (status != null) {
            order.setStatus(status);
        }
        return order;
    }
}
