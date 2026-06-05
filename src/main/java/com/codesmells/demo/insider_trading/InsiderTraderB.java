package com.codesmells.demo.insider_trading;

public class InsiderTraderB {

    public double calculateFinalPrice(InsiderTraderA order) {
        // Using internal knowledge of how discount + status works together
        if (order.getInternalStatus().equals("VIP_PENDING_OVERRIDE")) {
            return order.getPrice() * 0.5; // special hidden rule
        }

        return order.getPrice() * (1 - order.getDiscountRate());
    }
}
