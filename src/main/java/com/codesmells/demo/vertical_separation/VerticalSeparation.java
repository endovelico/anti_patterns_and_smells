package com.codesmells.demo.vertical_separation;

public class VerticalSeparation {


        static class OrderService {

            public double calculateTotal(Order order) {
                double tax = calculateTax(order);
                return order.price + tax;
            }

            // lots of unrelated methods in between...

            public void logOrder(Order order) {
                System.out.println("Logging order...");
            }

            public void audit(Order order) {
                System.out.println("Auditing order...");
            }

            public void sendEmail(Order order) {
                System.out.println("Sending email...");
            }

            // ❌ Far away from calculateTotal (hard to find)
            private double calculateTax(Order order) {
                return order.price * 0.2;
            }
        }

        static class Order {
            double price;
        }
    }
