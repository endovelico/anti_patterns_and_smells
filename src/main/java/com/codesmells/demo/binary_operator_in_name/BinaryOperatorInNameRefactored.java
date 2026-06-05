package com.codesmells.demo.binary_operator_in_name;

import com.codesmells.demo.binary_operator_in_name.common.User;

public class BinaryOperatorInNameRefactored {

    public boolean canAccessSystem(User user) {
        return user.isActive() && user.isVerified();
    }
}
