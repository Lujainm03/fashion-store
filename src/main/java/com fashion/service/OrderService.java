package com.fashion.service;

import com.fashion.model.*;
import java.util.*;

public class OrderService {
    private List<Order> orders = new ArrayList<>();
    private UserService userService;

    public OrderService(UserService userService) {
        this.userService = userService;
    }

    public Order checkout(String email, double total) {
        User user = userService.getUser(email);
        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }
        if (user.getBalance() < total) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        user.setBalance(user.getBalance() - total);
        Order order = new Order(email, total, "PAID");
        orders.add(order);
        return order;
    }

    public void cancelOrder(Order order) {
        if (!"PAID".equals(order.getStatus())) {
            throw new IllegalArgumentException("Only paid orders can be cancelled");
        }
        order.setStatus("CANCELLED");
        User user = userService.getUser(order.getCustomerEmail());
        if (user != null) {
            user.setBalance(user.getBalance() + order.getTotal());
        }
    }

    public List<Order> getOrders() { return orders; }
}