package com.ecommerce.products;

/**
 * ProductServiceTest - Unit tests for ProductService
 * 
 * Note: This is a simple test class without JUnit framework.
 * In a real project, you would use JUnit or TestNG for proper unit testing.
 * 
 * To run these tests, simply execute: java
 * com.ecommerce.products.ProductServiceTest
 */
public class ProductServiceTest {

    public static void main(String[] args) {
        System.out.println("Running ProductService Tests...\n");

        testAddProduct();
        testUpdateProduct();
        testDeleteProduct();
        testSearchProducts();
        testGetProduct();

        System.out.println("\nAll ProductService tests completed!");
    }

    /**
     * Test adding a product
     */
    public static void testAddProduct() {
        System.out.println("Test: Add Product");
        ProductService service = new ProductService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");

        service.addProduct(product);

        // Verify product was added
        if (service.getAllProducts().size() == 1) {
            System.out.println("✓ PASSED: Product added successfully\n");
        } else {
            System.out.println("✗ FAILED: Product not added\n");
        }
    }

    /**
     * Test updating a product
     */
    public static void testUpdateProduct() {
        System.out.println("Test: Update Product");
        ProductService service = new ProductService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        service.addProduct(product);

        service.updateProduct(1, "Gaming Laptop", 1299.99, "Electronics");

        // Verify product was updated
        Product updated = service.getProduct(1).orElse(null);
        if (updated != null && updated.getName().equals("Gaming Laptop") && updated.getPrice() == 1299.99) {
            System.out.println("✓ PASSED: Product updated successfully\n");
        } else {
            System.out.println("✗ FAILED: Product not updated correctly\n");
        }
    }

    /**
     * Test deleting a product
     */
    public static void testDeleteProduct() {
        System.out.println("Test: Delete Product");
        ProductService service = new ProductService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        service.addProduct(product);

        service.deleteProduct(1);

        // Verify product was deleted
        if (service.getAllProducts().isEmpty()) {
            System.out.println("✓ PASSED: Product deleted successfully\n");
        } else {
            System.out.println("✗ FAILED: Product not deleted\n");
        }
    }

    /**
     * Test searching for products
     */
    public static void testSearchProducts() {
        System.out.println("Test: Search Products");
        ProductService service = new ProductService();
        service.addProduct(new Product(1, "Laptop", 999.99, "Electronics"));
        service.addProduct(new Product(2, "Mouse", 29.99, "Electronics"));
        service.addProduct(new Product(3, "Desk Lamp", 49.99, "Furniture"));

        var results = service.searchProducts("Laptop");

        // Verify search results
        if (results.size() == 1 && results.get(0).getName().equals("Laptop")) {
            System.out.println("✓ PASSED: Search returned correct results\n");
        } else {
            System.out.println("✗ FAILED: Search did not return correct results\n");
        }
    }

    /**
     * Test getting a product by ID
     */
    public static void testGetProduct() {
        System.out.println("Test: Get Product by ID");
        ProductService service = new ProductService();
        Product product = new Product(1, "Laptop", 999.99, "Electronics");
        service.addProduct(product);

        var result = service.getProduct(1);

        // Verify product retrieval
        if (result.isPresent() && result.get().getName().equals("Laptop")) {
            System.out.println("✓ PASSED: Product retrieved successfully\n");
        } else {
            System.out.println("✗ FAILED: Product not retrieved\n");
        }
    }
}
