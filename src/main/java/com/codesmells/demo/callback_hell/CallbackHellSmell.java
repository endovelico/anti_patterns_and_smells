package com.codesmells.demo.callback_hell;

public class CallbackHellSmell {


    public void registerUser() {
        validate(user -> {

            save(user, savedUser -> {

                sendWelcomeEmail(savedUser, result -> {

                    logRegistration(savedUser, logResult -> {

                        System.out.println("User registered successfully");

                    });

                });

            });

        });
    }

    private void validate(Callback<String> callback) {
        callback.call("John");
    }

    private void save(String user, Callback<String> callback) {
        callback.call(user);
    }

    private void sendWelcomeEmail(String user, Callback<Boolean> callback) {
        callback.call(true);
    }

    private void logRegistration(String user, Callback<Boolean> callback) {
        callback.call(true);
    }

    interface Callback<T> {
        void call(T value);
    }
}
