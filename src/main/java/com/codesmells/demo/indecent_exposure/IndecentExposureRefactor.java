package com.codesmells.demo.indecent_exposure;

public class IndecentExposureRefactor {

    private double balance;
    private String accountNumber;
    private String ownerName;

    public IndecentExposureRefactor(double balance, String accountNumber, String ownerName) {
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }
}
