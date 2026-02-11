package com.ecommerce.decorator;

import com.ecommerce.products.Product;

/**
 * ProductDecorator implements the Decorator Pattern.
 * This abstract class wraps a Product and allows adding features dynamically.
 * Follows the Open/Closed Principle - open for extension, closed for
 * modification.
 */
public abstract class ProductDecorator {
    protected Product product;

    /**
     * Constructor that wraps a product
     * 
     * @param product The product to decorate
     */
    public ProductDecorator(Product product) {
        this.product = product;
    }

    /**
     * Get the product ID
     * 
     * @return Product ID
     */
    public int getId() {
        return product.getId();
    }

    /**
     * Get the product name
     * 
     * @return Product name
     */
    public String getName() {
        return product.getName();
    }

    /**
     * Get the product price (to be overridden by decorators)
     * 
     * @return Product price
     */
    public abstract double getPrice();

    /**
     * Get the product category
     * 
     * @return Product category
     */
    public String getCategory() {
        return product.getCategory();
    }

    /**
     * Get the wrapped product
     * 
     * @return The original product
     */
    public Product getProduct() {
        return product;
    }
}
