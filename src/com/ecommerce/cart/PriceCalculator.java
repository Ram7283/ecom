package com.ecommerce.cart;

import java.util.List;

/**
 * PriceCalculator is a functional interface for calculating prices.
 * This demonstrates Java 8 Functional Interface usage.
 */
@FunctionalInterface
public interface PriceCalculator {
    /**
     * Calculate the total price from a list of cart items
     * 
     * @param items The list of cart items
     * @return The total calculated price
     */
    double calculate(List<CartItem> items);
}
