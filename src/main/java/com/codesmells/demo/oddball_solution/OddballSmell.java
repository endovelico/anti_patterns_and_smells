package com.codesmells.demo.oddball_solution;

public class OddballSmell {

    // Inner domain object
    static class User {
        String firstName;
        String lastName;

        User(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }
    }

    // ❌ Solution 1: manual concatenation
    public String formatForUI(User user) {
        return user.firstName + " " + user.lastName;
    }

    // ❌ Solution 2: String.format style
    public String formatForEmail(User user) {
        return String.format("%s %s", user.firstName, user.lastName);
    }

    // ❌ Solution 3: reversed custom rule
    public String formatForInvoice(User user) {
        return user.lastName + ", " + user.firstName;
    }

    public static void main(String[] args) {
        OddballSmell ex = new OddballSmell();
        User user = new User("John", "Doe");

        System.out.println(ex.formatForUI(user));
        System.out.println(ex.formatForEmail(user));
        System.out.println(ex.formatForInvoice(user));
    }
}
