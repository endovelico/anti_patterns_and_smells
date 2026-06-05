package com.codesmells.demo.callback_hell;


import java.util.concurrent.CompletableFuture;

public class CallBackHellRefactor {

    public void registerUser() {
        validate(this::saveUser);
    }

    private void saveUser(String user) {
        save(user, this::sendEmail);
    }

    private void sendEmail(String user) {
        sendWelcomeEmail(user, success -> logUser(user));
    }

    private void logUser(String user) {
        logRegistration(user, result ->
                System.out.println("User registered successfully"));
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
