package com.fashion.service;

import com.fashion.model.Product;
import java.util.*;

public class ProductService {
    private Map<String, Product> products = new HashMap<>();

    public Product addProduct(String name, double price, int stock, String category) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name required");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        if (products.containsKey(name)) {
            throw new IllegalArgumentException("Product already exists");
        }
        Product p = new Product(name, price, stock, category);
        products.put(name, p);
        return p;
    }

    public void deleteProduct(String name) {
        if (!products.containsKey(name)) {
            throw new IllegalArgumentException("Product not found");
        }
        products.remove(name);
    }

    public List<Product> searchByName(String keyword) {
        List<Product> result = new ArrayList<>();
        for (Product p : products.values()) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public Product getProduct(String name) {
        return products.get(name);
    }
}