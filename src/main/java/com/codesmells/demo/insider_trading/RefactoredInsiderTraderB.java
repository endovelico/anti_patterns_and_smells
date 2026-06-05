package com.codesmells.demo.insider_trading;

public class RefactoredInsiderTraderB {

    public double calculateFinalPrice(RefactoredInsiderTraderA order) {
        return order.calculateFinalPrice();
    }
}
