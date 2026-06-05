package com.codesmells.demo.dry;

public class DryExample {
    public double calculateDeveloperSalary(double baseSalary) {
        return calculateSalary(baseSalary);
    }

    public double calculateManagerSalary(double baseSalary) {
        return calculateSalary(baseSalary);
    }

    public double calculateTesterSalary(double baseSalary) {
        return calculateSalary(baseSalary);
    }

    private double calculateSalary(double baseSalary) {
        double bonus = baseSalary * 0.10;
        return baseSalary + bonus;
    }
}
