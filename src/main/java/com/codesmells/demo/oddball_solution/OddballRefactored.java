package com.codesmells.demo.oddball_solution;

public class OddballRefactored {

    static class User {
        String firstName;
        String lastName;

        User(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }
    }

    // Single source of truth
    static class UserNameFormatter {

        public String normal(User user) {
            return user.firstName + " " + user.lastName;
        }

        public String reversed(User user) {
            return user.lastName + ", " + user.firstName;
        }
    }

    public static void main(String[] args) {
        User user = new User("John", "Doe");
        UserNameFormatter formatter = new UserNameFormatter();

        System.out.println(formatter.normal(user));
        System.out.println(formatter.reversed(user));
    }
}