package com.ecommerce.orders;

import com.ecommerce.cart.CartItem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Order represents a placed order in the e-commerce system.
 * Contains order details, items, and order status.
 */
public class Order {
    private int orderId;
    private int userId;
    private List<CartItem> items;
    private double totalAmount;
    private LocalDateTime orderDate;
    private String status;

    /**
     * Constructor to create an order
     * 
     * @param orderId     The unique order ID
     * @param userId      The ID of the user who placed the order
     * @param items       The list of items in the order
     * @param totalAmount The total amount of the order
     */
    public Order(int orderId, int userId, List<CartItem> items, double totalAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.items = new ArrayList<>(items); // Create a copy
        this.totalAmount = totalAmount;
        this.orderDate = LocalDateTime.now();
        this.status = "PLACED";
    }

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items); // Return a copy
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Order{" +
                "orderId=" + orderId +
                ", userId=" + userId +
                ", itemCount=" + items.size() +
                ", totalAmount=$" + String.format("%.2f", totalAmount) +
                ", orderDate=" + orderDate.format(formatter) +
                ", status='" + status + '\'' +
                '}';
    }

    /**
     * Get detailed order information
     * 
     * @return Formatted string with order details
     */
    public String getDetailedInfo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- Order #").append(orderId).append(" ---\n");
        sb.append("User ID: ").append(userId).append("\n");
        sb.append("Order Date: ").append(orderDate.format(formatter)).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("Items:\n");

        items.forEach(item -> {
            sb.append("  - ").append(item.getProduct().getName())
                    .append(" x").append(item.getQuantity())
                    .append(" = $").append(String.format("%.2f", item.calculateSubtotal()))
                    .append("\n");
        });

        sb.append("Total Amount: $").append(String.format("%.2f", totalAmount)).append("\n");
        sb.append("-------------------");

        return sb.toString();
    }
}
