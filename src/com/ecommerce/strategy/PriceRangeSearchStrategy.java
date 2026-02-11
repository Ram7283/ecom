package com.ecommerce.strategy;

import com.ecommerce.products.Product;

import java.util.List;
import java.util.stream.Collectors;

/**
 * PriceRangeSearchStrategy implements the Strategy Pattern for searching
 * products by price range.
 * This strategy filters products within a specified price range.
 */
public class PriceRangeSearchStrategy implements SearchStrategy {
    private double minPrice;
    private double maxPrice;

    /**
     * Constructor to set the price range
     * 
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     */
    public PriceRangeSearchStrategy(double minPrice, double maxPrice) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
    }

    /**
     * Search products by price range
     * The criteria parameter is not used in this strategy as the range is set in
     * constructor
     * 
     * @param products The list of products to search
     * @param criteria Not used in this strategy
     * @return List of products within the price range
     */
    @Override
    public List<Product> search(List<Product> products, String criteria) {
        return products.stream()
                .filter(p -> p.getPrice() >= minPrice && p.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    /**
     * Search products by price range (alternative method with explicit parameters)
     * 
     * @param products The list of products to search
     * @return List of products within the price range
     */
    public List<Product> searchByRange(List<Product> products) {
        return search(products, "");
    }
}
