package com.codesmells.demo.duplicated_code;

public class DuplicatedCodeRefactored {

    public double calculateOnlineOrderTotal(double price, int quantity) {
        return calculateTotal(price, quantity);
    }

    public double calculateStoreOrderTotal(double price, int quantity) {
        return calculateTotal(price, quantity);
    }

    private double calculateTotal(double price, int quantity) {
        double subtotal = price * quantity;
        double tax = subtotal * 0.20;
        return subtotal + tax;
    }
}