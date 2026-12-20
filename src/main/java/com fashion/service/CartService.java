package com.fashion.service;

import com.fashion.model.*;

public class CartService {
    private Cart cart = new Cart();
    private ProductService productService;

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public void addToCart(String productName, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        Product product = productService.getProduct(productName);
        if (product == null) {
            throw new IllegalArgumentException("Product not found");
        }
        if (product.getStock() < quantity) {
            throw new IllegalArgumentException("Insufficient stock");
        }
        cart.addItem(product, quantity);
    }

    public void removeFromCart(String productName) {
        cart.removeItem(productName);
    }

    public double getTotal() {
        return cart.getTotal();
    }

    public Cart getCart() { return cart; }
}