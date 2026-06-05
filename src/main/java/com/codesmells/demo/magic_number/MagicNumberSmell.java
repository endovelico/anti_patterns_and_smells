package com.codesmells.demo.magic_number;

public class MagicNumberSmell {

    public double calculateTotal(double price) {
        return price * 1.2;
    }

    public double applyPenalty(double score) {
        return score > 100 ? 100 : score;
    }

    public boolean isEligible(int age) {
        return age >= 18;
    }
}
