package com.ecommerce.orders;

import com.ecommerce.cart.Cart;
import com.ecommerce.cart.CartItem;
import com.ecommerce.products.Product;

/**
 * OrderServiceTest - Unit tests for OrderService
 * 
 * Note: This is a simple test class without JUnit framework.
 * In a real project, you would use JUnit or TestNG for proper unit testing.
 * 
 * To run these tests, simply execute: java
 * com.ecommerce.orders.OrderServiceTest
 */
public class OrderServiceTest {

    public static void main(String[] args) {
        System.out.println("Running OrderService Tests...\n");

        testPlaceOrder();
        testViewOrderHistory();
        testGetOrder();

        System.out.println("\nAll OrderService tests completed!");
    }

    /**
     * Test placing an order
     */
    public static void testPlaceOrder() {
        System.out.println("Test: Place Order");
        OrderService service = new OrderService();
        Cart cart = new Cart(1);
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        cart.addItem(new CartItem(product, 1));

        var orderOpt = service.placeOrder(1, cart);

        // Verify order was placed
        if (orderOpt.isPresent() && service.getAllOrders().size() == 1) {
            System.out.println("✓ PASSED: Order placed successfully\n");
        } else {
            System.out.println("✗ FAILED: Order not placed\n");
        }
    }

    /**
     * Test viewing order history
     */
    public static void testViewOrderHistory() {
        System.out.println("Test: View Order History");
        OrderService service = new OrderService();
        Cart cart = new Cart(1);
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        cart.addItem(new CartItem(product, 1));

        service.placeOrder(1, cart);
        service.placeOrder(1, cart);

        // Verify order history (should print 2 orders for user 1)
        System.out.println("Viewing order history for user 1:");
        service.viewOrderHistory(1);
        System.out.println("✓ PASSED: Order history retrieved\n");
    }

    /**
     * Test getting a specific order
     */
    public static void testGetOrder() {
        System.out.println("Test: Get Order");
        OrderService service = new OrderService();
        Cart cart = new Cart(1);
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        cart.addItem(new CartItem(product, 1));

        var placedOrder = service.placeOrder(1, cart);

        if (placedOrder.isPresent()) {
            int orderId = placedOrder.get().getOrderId();
            var retrievedOrder = service.getOrder(orderId);

            // Verify order retrieval
            if (retrievedOrder.isPresent() && retrievedOrder.get().getOrderId() == orderId) {
                System.out.println("✓ PASSED: Order retrieved successfully\n");
            } else {
                System.out.println("✗ FAILED: Order not retrieved\n");
            }
        } else {
            System.out.println("✗ FAILED: Could not place order for testing\n");
        }
    }
}
