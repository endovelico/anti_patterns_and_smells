package com.codesmells.demo.binary_operator_in_name;

import com.codesmells.demo.binary_operator_in_name.common.User;

public class BinaryOperatorInNameSmell {

    public boolean isActiveAndVerified(User user) {
        return user.isActive() && user.isVerified();
    }
}
