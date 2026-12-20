package com.fashion.model;

import java.util.*;

public class Cart {
    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getName().equals(product.getName())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    public void removeItem(String productName) {
        items.removeIf(item -> item.getProduct().getName().equals(productName));
    }

    public void updateQuantity(String productName, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getName().equals(productName)) {
                item.setQuantity(quantity);
                return;
            }
        }
    }

    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }

    public List<CartItem> getItems() { return items; }
    public void clear() { items.clear(); }
}