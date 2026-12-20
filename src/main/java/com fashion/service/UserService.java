package com.fashion.service;

import com.fashion.model.User;
import java.util.*;

public class UserService {
    private Map<String, User> users = new HashMap<>();
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";

    public User register(String name, String email, String password) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (email == null || !email.matches(EMAIL_REGEX)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters");
        }
        if (users.containsKey(email)) {
            throw new IllegalArgumentException("Email already registered");
        }
        User user = new User(name, email, password, "CUSTOMER");
        users.put(email, user);
        return user;
    }

    public User login(String email, String password) {
        if (!users.containsKey(email)) {
            throw new IllegalArgumentException("User not found");
        }
        User user = users.get(email);
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid password");
        }
        return user;
    }

    public User getUser(String email) {
        return users.get(email);
    }

    public void addBalance(String email, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        User user = users.get(email);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }
        user.setBalance(user.getBalance() + amount);
    }
}