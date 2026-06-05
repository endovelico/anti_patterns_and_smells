package com.codesmells.demo.insider_trading;

public class InsiderTraderA {

    private double price;
    private double discountRate;
    private String internalStatus;

    public double getPrice() {
        return price;
    }

    public double getDiscountRate() {
        return discountRate;
    }

    // ⚠️ exposes internal state that should not be used externally
    public String getInternalStatus() {
        return internalStatus;
    }
}
