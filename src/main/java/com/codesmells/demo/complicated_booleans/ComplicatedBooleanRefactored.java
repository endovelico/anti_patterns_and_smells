package com.codesmells.demo.complicated_booleans;

import com.codesmells.demo.complicated_booleans.common.User;

public class ComplicatedBooleanRefactored {

        public boolean canAccess(User user) {
            if (user == null) {
                return false;
            }

            if (!user.isActive() || user.isLocked()) {
                return false;
            }

            return isAuthorized(user);
        }

        private boolean isAuthorized(User user) {
            return user.isAdmin()
                    || (user.hasPermission("READ")
                    && !user.isSuspended());
        }

}
