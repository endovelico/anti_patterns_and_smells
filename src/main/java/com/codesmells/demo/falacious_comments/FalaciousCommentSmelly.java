package com.codesmells.demo.falacious_comments;

public class FalaciousCommentSmelly {

    /**
     * Applies a 10% discount to the price.
     */
    public double calculatePrice(double price) {
        return price * 1.20; // code now adds 20% tax
    }
}