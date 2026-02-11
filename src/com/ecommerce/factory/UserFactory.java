package com.ecommerce.factory;

import com.ecommerce.users.User;

/**
 * UserFactory implements the Factory Pattern for creating User objects.
 * This centralizes user creation logic and ensures consistency.
 */
public class UserFactory {

    /**
     * Create a user with the given parameters
     * 
     * @param id       User ID
     * @param username Username
     * @param email    Email address
     * @param password Password
     * @return A new User instance
     */
    public static User createUser(int id, String username, String email, String password) {
        return new User(id, username, email, password);
    }

    /**
     * Create a user with validation
     * This demonstrates how factory can include business logic
     * 
     * @param id       User ID
     * @param username Username
     * @param email    Email address
     * @param password Password
     * @return A new User instance if validation passes, null otherwise
     */
    public static User createValidatedUser(int id, String username, String email, String password) {
        // Basic validation
        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username cannot be empty");
            return null;
        }
        if (email == null || !email.contains("@")) {
            System.out.println("Invalid email format");
            return null;
        }
        if (password == null || password.length() < 4) {
            System.out.println("Password must be at least 4 characters");
            return null;
        }

        return new User(id, username, email, password);
    }
}
