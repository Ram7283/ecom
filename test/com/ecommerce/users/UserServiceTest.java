package com.ecommerce.users;

/**
 * UserServiceTest - Unit tests for UserService
 * 
 * Note: This is a simple test class without JUnit framework.
 * In a real project, you would use JUnit or TestNG for proper unit testing.
 * 
 * To run these tests, simply execute: java com.ecommerce.users.UserServiceTest
 */
public class UserServiceTest {

    public static void main(String[] args) {
        System.out.println("Running UserService Tests...\n");

        testRegisterUser();
        testLogin();
        testUpdateUser();
        testDeleteUser();

        System.out.println("\nAll UserService tests completed!");
    }

    /**
     * Test registering a user
     */
    public static void testRegisterUser() {
        System.out.println("Test: Register User");
        UserService service = new UserService();
        User user = new User(1, "john_doe", "john@example.com", "password123");

        service.registerUser(user);

        // Verify user was registered
        if (service.getAllUsers().size() == 1) {
            System.out.println("✓ PASSED: User registered successfully\n");
        } else {
            System.out.println("✗ FAILED: User not registered\n");
        }
    }

    /**
     * Test user login
     */
    public static void testLogin() {
        System.out.println("Test: User Login");
        UserService service = new UserService();
        User user = new User(1, "john_doe", "john@example.com", "password123");
        service.registerUser(user);

        boolean loginSuccess = service.login("john_doe", "password123");
        boolean loginFail = service.login("john_doe", "wrongpassword");

        // Verify login functionality
        if (loginSuccess && !loginFail) {
            System.out.println("✓ PASSED: Login works correctly\n");
        } else {
            System.out.println("✗ FAILED: Login not working correctly\n");
        }
    }

    /**
     * Test updating a user
     */
    public static void testUpdateUser() {
        System.out.println("Test: Update User");
        UserService service = new UserService();
        User user = new User(1, "john_doe", "john@example.com", "password123");
        service.registerUser(user);

        service.updateUser(1, "john_updated", "john_new@example.com", "newpass456");

        // Verify user was updated
        User updated = service.getUser(1).orElse(null);
        if (updated != null && updated.getUsername().equals("john_updated")) {
            System.out.println("✓ PASSED: User updated successfully\n");
        } else {
            System.out.println("✗ FAILED: User not updated correctly\n");
        }
    }

    /**
     * Test deleting a user
     */
    public static void testDeleteUser() {
        System.out.println("Test: Delete User");
        UserService service = new UserService();
        User user = new User(1, "john_doe", "john@example.com", "password123");
        service.registerUser(user);

        service.deleteUser(1);

        // Verify user was deleted
        if (service.getAllUsers().isEmpty()) {
            System.out.println("✓ PASSED: User deleted successfully\n");
        } else {
            System.out.println("✗ FAILED: User not deleted\n");
        }
    }
}
