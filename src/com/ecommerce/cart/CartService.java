package com.ecommerce.cart;

import com.ecommerce.products.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CartService manages shopping cart operations for all users.
 * Uses Java 8 features: Optional, Stream API, and Lambda Expressions.
 */
public class CartService {
    // Map to store carts for each user (userId -> Cart)
    private Map<Integer, Cart> userCarts = new HashMap<>();

    // Functional interface instance for price calculation
    private PriceCalculator priceCalculator = items -> items.stream()
            .mapToDouble(CartItem::calculateSubtotal)
            .sum();

    /**
     * Get or create a cart for a user
     * 
     * @param userId The user's ID
     * @return The user's cart
     */
    private Cart getOrCreateCart(int userId) {
        return userCarts.computeIfAbsent(userId, Cart::new);
    }

    /**
     * Add an item to the user's cart
     * 
     * @param userId   The user's ID
     * @param product  The product to add
     * @param quantity The quantity to add
     */
    public void addItemToCart(int userId, Product product, int quantity) {
        Cart cart = getOrCreateCart(userId);

        // Check if product already exists in cart
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId() == product.getId())
                .findFirst();

        if (existingItem.isPresent()) {
            // Update quantity if product already in cart
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            System.out.println("Updated quantity for " + product.getName() +
                    " to " + item.getQuantity());
        } else {
            // Add new item to cart
            CartItem newItem = new CartItem(product, quantity);
            cart.addItem(newItem);
            System.out.println("Added " + quantity + "x " + product.getName() +
                    " to cart");
        }
    }

    /**
     * Remove an item from the user's cart
     * 
     * @param userId    The user's ID
     * @param productId The ID of the product to remove
     */
    public void removeItemFromCart(int userId, int productId) {
        Optional<Cart> cartOpt = Optional.ofNullable(userCarts.get(userId));

        if (cartOpt.isPresent()) {
            Cart cart = cartOpt.get();

            // Find and remove the item with matching product ID
            Optional<CartItem> itemToRemove = cart.getItems().stream()
                    .filter(item -> item.getProduct().getId() == productId)
                    .findFirst();

            if (itemToRemove.isPresent()) {
                cart.removeItem(itemToRemove.get());
                System.out.println("Removed product ID " + productId + " from cart");
            } else {
                System.out.println("Product ID " + productId + " not found in cart");
            }
        } else {
            System.out.println("Cart not found for user ID " + userId);
        }
    }

    /**
     * View the contents of the user's cart
     * 
     * @param userId The user's ID
     */
    public void viewCart(int userId) {
        Optional<Cart> cartOpt = Optional.ofNullable(userCarts.get(userId));

        if (cartOpt.isPresent() && !cartOpt.get().isEmpty()) {
            Cart cart = cartOpt.get();
            System.out.println("\n--- Shopping Cart ---");

            // Display each item using Stream API
            cart.getItems().forEach(item -> {
                System.out.println(item.getProduct().getName() +
                        " | Qty: " + item.getQuantity() +
                        " | Price: $" + item.getProduct().getPrice() +
                        " | Subtotal: $" + String.format("%.2f", item.calculateSubtotal()));
            });

            System.out.println("---------------------");
            System.out.println("Total: $" + String.format("%.2f", calculateTotal(userId)));
        } else {
            System.out.println("Your cart is empty");
        }
    }

    /**
     * Calculate the total price of items in the user's cart
     * Uses the functional interface and Stream API
     * 
     * @param userId The user's ID
     * @return The total price
     */
    public double calculateTotal(int userId) {
        return Optional.ofNullable(userCarts.get(userId))
                .map(cart -> priceCalculator.calculate(cart.getItems()))
                .orElse(0.0);
    }

    /**
     * Get the user's cart
     * 
     * @param userId The user's ID
     * @return Optional containing the cart if it exists
     */
    public Optional<Cart> getCart(int userId) {
        return Optional.ofNullable(userCarts.get(userId));
    }

    /**
     * Clear the user's cart (typically after order placement)
     * 
     * @param userId The user's ID
     */
    public void clearCart(int userId) {
        Optional<Cart> cartOpt = Optional.ofNullable(userCarts.get(userId));
        cartOpt.ifPresent(cart -> {
            cart.clear();
            System.out.println("Cart cleared for user ID " + userId);
        });
    }
}
