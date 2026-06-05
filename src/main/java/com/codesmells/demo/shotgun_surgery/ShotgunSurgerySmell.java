package com.codesmells.demo.shotgun_surgery;

public class ShotgunSurgerySmell {

    static class OrderService {
        double calculateTotal(double price) {
            return price + (price * 0.20); // tax duplicated logic
        }
    }

    static class InvoiceService {
        double calculateInvoice(double amount) {
            return amount + (amount * 0.20); // same tax logic again
        }
    }

    static class CheckoutService {
        double finalPrice(double price) {
            return price + (price * 0.20); // again duplicated
        }
    }

    public static void main(String[] args) {
        System.out.println(new OrderService().calculateTotal(100));
        System.out.println(new InvoiceService().calculateInvoice(100));
        System.out.println(new CheckoutService().finalPrice(100));
    }
}
