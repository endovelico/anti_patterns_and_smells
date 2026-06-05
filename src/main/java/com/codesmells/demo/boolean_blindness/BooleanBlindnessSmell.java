package com.codesmells.demo.boolean_blindness;

public class BooleanBlindnessSmell {

    public void generateReport(boolean detailed) {
        if (detailed) {
            System.out.println("Generating detailed report...");
        } else {
            System.out.println("Generating summary report...");
        }
    }
}
