package com.codesmells.demo.afraid_to_fails;

import com.codesmells.demo.afraid_to_fails.common.PaymentGateway;

public class AfraidToFailSmelly {

    public boolean processPayment(String cardNumber, double amount) {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        try {
            paymentGateway.charge(cardNumber, amount);
        } catch (Exception e) {
            return false; // silently ignore all failures
        }

        return true;
    }

    private PaymentGateway paymentGateway;
}