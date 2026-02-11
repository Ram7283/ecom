package com.ecommerce.factory;

import com.ecommerce.products.Product;

/**
 * ProductFactory implements the Factory Pattern for creating Product objects.
 * This centralizes product creation logic and makes it easier to extend.
 */
public class ProductFactory {

    /**
     * Create a product with the given parameters
     * 
     * @param id       Product ID
     * @param name     Product name
     * @param price    Product price
     * @param category Product category
     * @return A new Product instance
     */
    public static Product createProduct(int id, String name, double price, String category) {
        return new Product(id, name, price, category);
    }

    /**
     * Create a product with a specific type/category
     * This method demonstrates how factory can handle different product types
     * 
     * @param id    Product ID
     * @param name  Product name
     * @param price Product price
     * @param type  Product type (Electronics, Clothing, Books, etc.)
     * @return A new Product instance
     */
    public static Product createProductByType(int id, String name, double price, String type) {
        // In a real application, this could create different product subclasses
        // For now, we'll just create a standard product with the type as category
        return new Product(id, name, price, type);
    }
}
