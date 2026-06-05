package com.codesmells.demo.lazy_element;

import com.codesmells.demo.lazy_element.common.Order;

public class LazyElementSmell {

    public double calculateTotal(Order order) {
        return computeTotal(order);
    }

    private double computeTotal(Order order) {
        return order.getPrice();
    }
}
