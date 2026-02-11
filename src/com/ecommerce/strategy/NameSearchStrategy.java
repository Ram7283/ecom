package com.ecommerce.strategy;

import com.ecommerce.products.Product;

import java.util.List;
import java.util.stream.Collectors;

/**
 * NameSearchStrategy implements the Strategy Pattern for searching products by
 * name.
 * This strategy performs case-insensitive name matching.
 */
public class NameSearchStrategy implements SearchStrategy {

    /**
     * Search products by name
     * 
     * @param products The list of products to search
     * @param criteria The name to search for
     * @return List of products whose names contain the criteria
     */
    @Override
    public List<Product> search(List<Product> products, String criteria) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(criteria.toLowerCase()))
                .collect(Collectors.toList());
    }
}
