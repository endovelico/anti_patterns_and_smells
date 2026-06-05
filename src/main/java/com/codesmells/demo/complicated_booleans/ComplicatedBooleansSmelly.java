package com.codesmells.demo.complicated_booleans;

import com.codesmells.demo.complicated_booleans.common.User;

public class ComplicatedBooleansSmelly {

    public boolean canAccess(User user) {
        return user != null
                && user.isActive()
                && !user.isLocked()
                && (user.isAdmin()
                || (user.hasPermission("READ")
                && !user.isSuspended()));
    }
}
