package com.codesmells.demo.combinatorial_explosion;

public class CombinatorialExplosionRefactor {

    // Usage
    // sendNotifications(
    //    "Hello!",
    //    "EMAIL",
    //    "SMS",
    //    "PUSH"
    //);
    public void sendNotifications(String message, String... channels) {
        for (String channel : channels) {
            System.out.println("Sending via " + channel);
        }
    }
}
