package com.codesmells.demo.duplicated_code;

public class DuplicatedCodeSmelly {

    public double calculateOnlineOrderTotal(double price, int quantity) {
        double subtotal = price * quantity;
        double tax = subtotal * 0.20;
        return subtotal + tax;
    }

    public double calculateStoreOrderTotal(double price, int quantity) {
        double subtotal = price * quantity;
        double tax = subtotal * 0.20;
        return subtotal + tax;
    }
}