package com.ecommerce.products;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {
    private List<Product> products = new ArrayList<>();

    // Add a new product
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added: " + product);
    }

    // Update product details
    public void updateProduct(int id, String name, double price, String category) {
        Optional<Product> productOpt = getProduct(id);
        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            product.setName(name);
            product.setPrice(price);
            product.setCategory(category);
            System.out.println("Product updated: " + product);
        } else {
            System.out.println("Product with ID " + id + " not found.");
        }
    }

    // Delete a product
    public void deleteProduct(int id) {
        Optional<Product> productOpt = getProduct(id);
        if (productOpt.isPresent()) {
            products.remove(productOpt.get());
            System.out.println("Product with ID " + id + " deleted.");
        } else {
            System.out.println("Product with ID " + id + " not found.");
        }
    }

    // Get a product by ID
    public Optional<Product> getProduct(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    // Search for products by name
    public List<Product> searchProducts(String name) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    // Get all products
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
}
