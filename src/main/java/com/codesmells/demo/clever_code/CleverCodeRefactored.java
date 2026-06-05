package com.codesmells.demo.clever_code;

public class CleverCodeRefactored {

    public static int calculateDiscount(int price) {
        return price / 2;
    }

    public static void main(String[] args) {
        System.out.println(calculateDiscount(100)); // 50
    }
}
