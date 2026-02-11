package com.ecommerce.strategy;

import com.ecommerce.products.Product;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CategorySearchStrategy implements the Strategy Pattern for searching products
 * by category.
 * This strategy performs case-insensitive category matching.
 */
public class CategorySearchStrategy implements SearchStrategy {

    /**
     * Search products by category
     * 
     * @param products The list of products to search
     * @param criteria The category to search for
     * @return List of products whose categories match the criteria
     */
    @Override
    public List<Product> search(List<Product> products, String criteria) {
        return products.stream()
                .filter(p -> p.getCategory().toLowerCase().contains(criteria.toLowerCase()))
                .collect(Collectors.toList());
    }
}
