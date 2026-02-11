package com.ecommerce.users;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserService {
    private List<User> users = new ArrayList<>();

    // Register a new user
    public void registerUser(User user) {
        users.add(user);
        System.out.println("User registered: " + user);
    }

    // Update user profile
    public void updateUser(int id, String username, String email, String password) {
        Optional<User> userOpt = getUser(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            user.setUsername(username);
            user.setEmail(email);
            user.setPassword(password);
            System.out.println("User updated: " + user);
        } else {
            System.out.println("User with ID " + id + " not found.");
        }
    }

    // Delete a user
    public void deleteUser(int id) {
        Optional<User> userOpt = getUser(id);
        if (userOpt.isPresent()) {
            users.remove(userOpt.get());
            System.out.println("User with ID " + id + " deleted.");
        } else {
            System.out.println("User with ID " + id + " not found.");
        }
    }

    // Get a user by ID
    public Optional<User> getUser(int id) {
        return users.stream()
                .filter(u -> u.getId() == id)
                .findFirst();
    }

    // Authenticate user
    public boolean login(String username, String password) {
        return users.stream()
                .anyMatch(u -> u.getUsername().equals(username) && u.getPassword().equals(password));
    }

    // Get all users
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}
