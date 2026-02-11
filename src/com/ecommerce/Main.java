package com.ecommerce;

import com.ecommerce.products.Product;
import com.ecommerce.products.ProductService;
import com.ecommerce.users.User;
import com.ecommerce.users.UserService;
import com.ecommerce.cart.Cart;
import com.ecommerce.cart.CartService;
import com.ecommerce.orders.Order;
import com.ecommerce.orders.OrderService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static ProductService productService = new ProductService();
    private static UserService userService = new UserService();
    private static CartService cartService = new CartService();
    private static OrderService orderService = new OrderService();
    private static Scanner scanner = new Scanner(System.in);
    private static int productIdCounter = 1;
    private static int userIdCounter = 1;
    private static Integer currentUserId = null; // Track logged-in user

    public static void main(String[] args) {
        System.out.println("E-Commerce Platform");
        System.out.println("===================");

        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    productManagementMenu();
                    break;
                case 2:
                    userManagementMenu();
                    break;
                case 3:
                    shoppingCartMenu();
                    break;
                case 4:
                    orderManagementMenu();
                    break;
                case 5:
                    System.out.println("\nThank you for using E-Commerce Platform!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMainMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Product Management");
        System.out.println("2. User Management");
        System.out.println("3. Shopping Cart");
        System.out.println("4. Order Management");
        System.out.println("5. Exit");
        if (currentUserId != null) {
            System.out.println("[Logged in as User ID: " + currentUserId + "]");
        }
    }

    // ==================== PRODUCT MANAGEMENT ====================
    private static void productManagementMenu() {
        while (true) {
            System.out.println("\n--- Product Management ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Back to Main Menu");
            System.out.println("---------------------------");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewAllProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addProduct() {
        System.out.println("\n--- Add New Product ---");
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        double price = getDoubleInput("Enter product price: ");

        System.out.print("Enter product category: ");
        String category = scanner.nextLine();

        Product product = new Product(productIdCounter++, name, price, category);
        productService.addProduct(product);
    }

    private static void viewAllProducts() {
        System.out.println("\n--- All Products ---");
        List<Product> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products available.");
        } else {
            products.forEach(System.out::println);
        }
    }

    private static void searchProduct() {
        System.out.print("\nEnter product name to search: ");
        String name = scanner.nextLine();
        List<Product> results = productService.searchProducts(name);

        if (results.isEmpty()) {
            System.out.println("No products found.");
        } else {
            System.out.println("\n--- Search Results ---");
            results.forEach(System.out::println);
        }
    }

    private static void updateProduct() {
        int id = getIntInput("\nEnter product ID to update: ");

        if (!productService.getProduct(id).isPresent()) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter new product name: ");
        String name = scanner.nextLine();

        double price = getDoubleInput("Enter new price: ");

        System.out.print("Enter new category: ");
        String category = scanner.nextLine();

        productService.updateProduct(id, name, price, category);
    }

    private static void deleteProduct() {
        int id = getIntInput("\nEnter product ID to delete: ");
        productService.deleteProduct(id);
    }

    // ==================== USER MANAGEMENT ====================
    private static void userManagementMenu() {
        while (true) {
            System.out.println("\n--- User Management ---");
            System.out.println("1. Register User");
            System.out.println("2. View All Users");
            System.out.println("3. Login");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Back to Main Menu");
            System.out.println("---------------------------");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    viewAllUsers();
                    break;
                case 3:
                    loginUser();
                    break;
                case 4:
                    updateUser();
                    break;
                case 5:
                    deleteUser();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void registerUser() {
        System.out.println("\n--- Register New User ---");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = new User(userIdCounter++, username, email, password);
        userService.registerUser(user);
    }

    private static void viewAllUsers() {
        System.out.println("\n--- All Users ---");
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users registered.");
        } else {
            users.forEach(System.out::println);
        }
    }

    private static void loginUser() {
        System.out.println("\n--- User Login ---");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean success = userService.login(username, password);
        if (success) {
            // Find and set the current user ID
            userService.getAllUsers().stream()
                    .filter(u -> u.getUsername().equals(username))
                    .findFirst()
                    .ifPresent(u -> currentUserId = u.getId());

            System.out.println("Login successful! Welcome, " + username);
        } else {
            System.out.println("Login failed. Invalid credentials.");
        }
    }

    // ==================== SHOPPING CART ====================
    private static void shoppingCartMenu() {
        if (currentUserId == null) {
            System.out.println("\nPlease login first to access shopping cart.");
            return;
        }

        while (true) {
            System.out.println("\n--- Shopping Cart ---");
            System.out.println("1. Add Product to Cart");
            System.out.println("2. View Cart");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Back to Main Menu");
            System.out.println("---------------------");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addToCart();
                    break;
                case 2:
                    viewCart();
                    break;
                case 3:
                    removeFromCart();
                    break;
                case 4:
                    placeOrderFromCart();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addToCart() {
        // First show available products
        List<Product> products = productService.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n--- Available Products ---");
        products.forEach(System.out::println);

        int productId = getIntInput("\nEnter product ID to add to cart: ");
        Optional<Product> productOpt = productService.getProduct(productId);

        if (productOpt.isPresent()) {
            int quantity = getIntInput("Enter quantity: ");
            if (quantity > 0) {
                cartService.addItemToCart(currentUserId, productOpt.get(), quantity);
            } else {
                System.out.println("Quantity must be greater than 0.");
            }
        } else {
            System.out.println("Product not found.");
        }
    }

    private static void viewCart() {
        cartService.viewCart(currentUserId);
    }

    private static void removeFromCart() {
        cartService.viewCart(currentUserId);
        int productId = getIntInput("\nEnter product ID to remove: ");
        cartService.removeItemFromCart(currentUserId, productId);
    }

    private static void placeOrderFromCart() {
        Optional<Cart> cartOpt = cartService.getCart(currentUserId);

        if (cartOpt.isPresent() && !cartOpt.get().isEmpty()) {
            cartService.viewCart(currentUserId);
            System.out.print("\nConfirm order? (yes/no): ");
            String confirm = scanner.nextLine();

            if (confirm.equalsIgnoreCase("yes")) {
                Optional<Order> orderOpt = orderService.placeOrder(currentUserId, cartOpt.get());
                if (orderOpt.isPresent()) {
                    cartService.clearCart(currentUserId);
                    System.out.println("Order placed successfully! Order ID: " + orderOpt.get().getOrderId());
                }
            } else {
                System.out.println("Order cancelled.");
            }
        } else {
            System.out.println("Your cart is empty. Add items before placing an order.");
        }
    }

    // ==================== ORDER MANAGEMENT ====================
    private static void orderManagementMenu() {
        if (currentUserId == null) {
            System.out.println("\nPlease login first to view orders.");
            return;
        }

        while (true) {
            System.out.println("\n--- Order Management ---");
            System.out.println("1. View Order History");
            System.out.println("2. View Order Details");
            System.out.println("3. Back to Main Menu");
            System.out.println("------------------------");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    viewOrderHistory();
                    break;
                case 2:
                    viewOrderDetails();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void viewOrderHistory() {
        orderService.viewOrderHistory(currentUserId);
    }

    private static void viewOrderDetails() {
        int orderId = getIntInput("\nEnter order ID to view details: ");
        orderService.viewOrderDetails(orderId);
    }

    private static void updateUser() {
        int id = getIntInput("\nEnter user ID to update: ");

        if (!userService.getUser(id).isPresent()) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter new username: ");
        String username = scanner.nextLine();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        System.out.print("Enter new password: ");
        String password = scanner.nextLine();

        userService.updateUser(id, username, email, password);
    }

    private static void deleteUser() {
        int id = getIntInput("\nEnter user ID to delete: ");
        userService.deleteUser(id);
    }

    // ==================== UTILITY METHODS ====================
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
