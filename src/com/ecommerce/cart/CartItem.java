package com.ecommerce.cart;

import com.ecommerce.products.Product;

/**
 * CartItem represents a single item in the shopping cart.
 * It contains a product and the quantity of that product.
 */
public class CartItem {
    private Product product;
    private int quantity;

    /**
     * Constructor to create a cart item
     * @param product The product to add to cart
     * @param quantity The quantity of the product
     */
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getters and Setters
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Calculate the subtotal for this cart item
     * @return The total price (product price * quantity)
     */
    public double calculateSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "product=" + product.getName() +
                ", quantity=" + quantity +
                ", subtotal=" + String.format("%.2f", calculateSubtotal()) +
                '}';
    }
}
