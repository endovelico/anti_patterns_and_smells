package com.codesmells.demo.clever_code;

public class CleverCodeSandbox {

    public static int calculateDiscount(int price) {
        // Clever bitwise trick to divide by 2
        return price >> 1;
    }

    public static void main(String[] args) {
        System.out.println(calculateDiscount(100)); // 50
    }
}
