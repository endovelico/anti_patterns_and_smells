package com.codesmells.demo.long_method;

import com.codesmells.demo.long_method.common.EmailService;
import com.codesmells.demo.long_method.common.Item;
import com.codesmells.demo.long_method.common.Order;
import com.codesmells.demo.long_method.common.OrderRepository;

public class LongMethodSmell {
    public void processOrder(Order order) {

        // validation
        if (order == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Invalid order");
        }

        for (Item item : order.getItems()) {
            if (item.getQuantity() <= 0) {
                throw new IllegalStateException("Invalid quantity");
            }
        }

        // pricing
        double total = 0;
        for (Item item : order.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }

        double tax = total * 0.20;
        total = total + tax;

        // discount logic
        if (order.isVip()) {
            total *= 0.9;
        }

        // persistence
        OrderRepository repo = new OrderRepository();
        repo.save(order, total);

        // notification
        EmailService emailService = new EmailService();
        emailService.sendConfirmation(order, total);
    }
}
