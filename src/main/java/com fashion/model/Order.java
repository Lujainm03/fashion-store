package com.fashion.model;

public class Order {
    private String customerEmail;
    private double total;
    private String status; // PAID, PENDING, CANCELLED

    public Order(String customerEmail, double total, String status) {
        this.customerEmail = customerEmail;
        this.total = total;
        this.status = status;
    }

    public String getCustomerEmail() { return customerEmail; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}