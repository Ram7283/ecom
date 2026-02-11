package com.ecommerce.cart;

import com.ecommerce.products.Product;

/**
 * CartServiceTest - Unit tests for CartService
 * 
 * Note: This is a simple test class without JUnit framework.
 * In a real project, you would use JUnit or TestNG for proper unit testing.
 * 
 * To run these tests, simply execute: java com.ecommerce.cart.CartServiceTest
 */
public class CartServiceTest {

    public static void main(String[] args) {
        System.out.println("Running CartService Tests...\n");

        testAddToCart();
        testRemoveFromCart();
        testCalculateTotal();
        testClearCart();

        System.out.println("\nAll CartService tests completed!");
    }

    /**
     * Test adding items to cart
     */
    public static void testAddToCart() {
        System.out.println("Test: Add to Cart");
        CartService service = new CartService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");

        service.addItemToCart(1, product, 2);

        // Verify item was added
        var cart = service.getCart(1);
        if (cart.isPresent() && cart.get().getItems().size() == 1) {
            System.out.println("✓ PASSED: Item added to cart successfully\n");
        } else {
            System.out.println("✗ FAILED: Item not added to cart\n");
        }
    }

    /**
     * Test removing items from cart
     */
    public static void testRemoveFromCart() {
        System.out.println("Test: Remove from Cart");
        CartService service = new CartService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        service.addItemToCart(1, product, 2);

        service.removeItemFromCart(1, 1);

        // Verify item was removed
        var cart = service.getCart(1);
        if (cart.isPresent() && cart.get().getItems().isEmpty()) {
            System.out.println("✓ PASSED: Item removed from cart successfully\n");
        } else {
            System.out.println("✗ FAILED: Item not removed from cart\n");
        }
    }

    /**
     * Test calculating cart total
     */
    public static void testCalculateTotal() {
        System.out.println("Test: Calculate Total");
        CartService service = new CartService();
        Product product1 = new Product(1, "Laptop", 999.99, "Electronics");
        Product product2 = new Product(2, "Mouse", 29.99, "Electronics");

        service.addItemToCart(1, product1, 1);
        service.addItemToCart(1, product2, 2);

        double total = service.calculateTotal(1);
        double expected = 999.99 + (29.99 * 2); // 1059.97

        // Verify total calculation
        if (Math.abs(total - expected) < 0.01) {
            System.out.println("✓ PASSED: Total calculated correctly: $" + String.format("%.2f", total) + "\n");
        } else {
            System.out.println(
                    "✗ FAILED: Total not calculated correctly. Expected: $" + expected + ", Got: $" + total + "\n");
        }
    }

    /**
     * Test clearing cart
     */
    public static void testClearCart() {
        System.out.println("Test: Clear Cart");
        CartService service = new CartService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        service.addItemToCart(1, product, 2);

        service.clearCart(1);

        // Verify cart was cleared
        var cart = service.getCart(1);
        if (cart.isPresent() && cart.get().getItems().isEmpty()) {
            System.out.println("✓ PASSED: Cart cleared successfully\n");
        } else {
            System.out.println("✗ FAILED: Cart not cleared\n");
        }
    }
}
