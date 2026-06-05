package com.codesmells.demo.obscured_intent;

public class ObscuredIntent {

    public double c(double b, double r, int h) {
        return b * r + Math.max(0, h - 40) * r * 1.5;
    }
}
