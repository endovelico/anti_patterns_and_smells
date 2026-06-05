package com.codesmells.demo.dry;

import com.codesmells.demo.dry.common.User;

public class NonDryExample {

    public void registerUser(User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
    }

    public void updateUser(User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
    }
}
