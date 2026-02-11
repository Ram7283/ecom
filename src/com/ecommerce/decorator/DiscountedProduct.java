package com.ecommerce.decorator;

import com.ecommerce.products.Product;

/**
 * DiscountedProduct is a concrete decorator that adds discount functionality.
 * This demonstrates the Decorator Pattern by adding features without modifying
 * the original Product class.
 */
public class DiscountedProduct extends ProductDecorator {
    private double discountPercentage;

    /**
     * Constructor to create a discounted product
     * 
     * @param product            The product to apply discount to
     * @param discountPercentage The discount percentage (e.g., 10 for 10% off)
     */
    public DiscountedProduct(Product product, double discountPercentage) {
        super(product);
        this.discountPercentage = discountPercentage;
    }

    /**
     * Get the discounted price
     * 
     * @return The price after applying discount
     */
    @Override
    public double getPrice() {
        double originalPrice = product.getPrice();
        double discount = originalPrice * (discountPercentage / 100.0);
        return originalPrice - discount;
    }

    /**
     * Get the discount percentage
     * 
     * @return The discount percentage
     */
    public double getDiscountPercentage() {
        return discountPercentage;
    }

    /**
     * Get the original price before discount
     * 
     * @return The original price
     */
    public double getOriginalPrice() {
        return product.getPrice();
    }

    /**
     * Get the amount saved
     * 
     * @return The discount amount
     */
    public double getSavings() {
        return getOriginalPrice() - getPrice();
    }

    @Override
    public String toString() {
        return "DiscountedProduct{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", originalPrice=" + String.format("%.2f", getOriginalPrice()) +
                ", discountedPrice=" + String.format("%.2f", getPrice()) +
                ", discount=" + discountPercentage + "%" +
                ", savings=" + String.format("%.2f", getSavings()) +
                ", category='" + getCategory() + '\'' +
                '}';
    }
}
