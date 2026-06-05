package com.codesmells.demo.insider_trading;

public class RefactoredInsiderTraderA {

    private double price;
    private double discountRate;
    private boolean vipOverride;

    public double calculateFinalPrice() {
        if (vipOverride) {
            return price * 0.5;
        }
        return price * (1 - discountRate);
    }
}
