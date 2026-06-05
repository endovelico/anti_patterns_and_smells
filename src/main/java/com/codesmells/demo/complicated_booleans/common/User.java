package com.codesmells.demo.complicated_booleans.common;

public class User {
    public boolean isActive() {
        return false;
    }

    public boolean isLocked() {
        return false;
    }

    public boolean isAdmin() {
        return false;
    }

    public boolean hasPermission(String read) {
        return false;
    }

    public boolean isSuspended() {
        return false;
    }
}
