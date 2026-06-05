package com.codesmells.demo.afraid_to_fails;

import com.codesmells.demo.afraid_to_fails.common.PaymentGateway;

public class AfraidToFailRefactored {

    public void processPayment(String cardNumber, double amount) {
        validateInput(cardNumber, amount);
        paymentGateway.charge(cardNumber, amount);
    }

    private void validateInput(String cardNumber, double amount) {
        if (cardNumber == null || cardNumber.isEmpty()) {
            throw new IllegalArgumentException("Card number is required");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    private PaymentGateway paymentGateway;
}