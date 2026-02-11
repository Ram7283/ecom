package com.ecommerce.orders;

import com.ecommerce.cart.Cart;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * OrderService manages order operations.
 * Uses Java 8 features: Optional, Stream API, and Lambda Expressions.
 */
public class OrderService {
    private List<Order> orders = new ArrayList<>();
    private int orderIdCounter = 1;

    /**
     * Place an order from a user's cart
     * 
     * @param userId The user's ID
     * @param cart   The user's cart
     * @return Optional containing the created order, or empty if cart is empty
     */
    public Optional<Order> placeOrder(int userId, Cart cart) {
        if (cart == null || cart.isEmpty()) {
            System.out.println("Cannot place order: Cart is empty");
            return Optional.empty();
        }

        // Calculate total amount
        double totalAmount = cart.getItems().stream()
                .mapToDouble(item -> item.calculateSubtotal())
                .sum();

        // Create the order
        Order order = new Order(orderIdCounter++, userId, cart.getItems(), totalAmount);
        orders.add(order);

        System.out.println("Order placed successfully!");
        System.out.println(order);

        return Optional.of(order);
    }

    /**
     * View order history for a specific user
     * Uses Stream API to filter orders by user ID
     * 
     * @param userId The user's ID
     */
    public void viewOrderHistory(int userId) {
        List<Order> userOrders = orders.stream()
                .filter(order -> order.getUserId() == userId)
                .collect(Collectors.toList());

        if (userOrders.isEmpty()) {
            System.out.println("No orders found for user ID " + userId);
        } else {
            System.out.println("\n--- Order History for User ID " + userId + " ---");
            userOrders.forEach(order -> System.out.println(order));
            System.out.println("Total orders: " + userOrders.size());
        }
    }

    /**
     * Get a specific order by ID
     * Uses Optional for null-safe retrieval
     * 
     * @param orderId The order ID
     * @return Optional containing the order if found
     */
    public Optional<Order> getOrder(int orderId) {
        return orders.stream()
                .filter(order -> order.getOrderId() == orderId)
                .findFirst();
    }

    /**
     * View detailed information about a specific order
     * 
     * @param orderId The order ID
     */
    public void viewOrderDetails(int orderId) {
        Optional<Order> orderOpt = getOrder(orderId);

        if (orderOpt.isPresent()) {
            System.out.println(orderOpt.get().getDetailedInfo());
        } else {
            System.out.println("Order ID " + orderId + " not found");
        }
    }

    /**
     * Get all orders
     * 
     * @return List of all orders
     */
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    /**
     * Get total number of orders
     * 
     * @return The count of all orders
     */
    public long getOrderCount() {
        return orders.size();
    }

    /**
     * Get total revenue from all orders
     * Uses Stream API to sum all order amounts
     * 
     * @return The total revenue
     */
    public double getTotalRevenue() {
        return orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();
    }
}
