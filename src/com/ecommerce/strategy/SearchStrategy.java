package com.ecommerce.strategy;

import com.ecommerce.products.Product;

import java.util.List;

/**
 * SearchStrategy interface implements the Strategy Pattern.
 * This allows different search algorithms to be used interchangeably.
 * Follows the Open/Closed Principle and Dependency Inversion Principle.
 */
public interface SearchStrategy {
    /**
     * Search for products based on the strategy's criteria
     * 
     * @param products The list of products to search
     * @param criteria The search criteria
     * @return List of matching products
     */
    List<Product> search(List<Product> products, String criteria);
}
