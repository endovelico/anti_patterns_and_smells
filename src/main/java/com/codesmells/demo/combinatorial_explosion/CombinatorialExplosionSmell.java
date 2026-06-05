package com.codesmells.demo.combinatorial_explosion;

public class CombinatorialExplosionSmell {


    public void sendEmail() {
        System.out.println("Sending email");
    }

    public void sendSms() {
        System.out.println("Sending SMS");
    }

    public void sendPush() {
        System.out.println("Sending push notification");
    }

    public void sendEmailAndSms() {
        sendEmail();
        sendSms();
    }

    public void sendEmailAndPush() {
        sendEmail();
        sendPush();
    }

    public void sendSmsAndPush() {
        sendSms();
        sendPush();
    }

    public void sendEmailSmsAndPush() {
        sendEmail();
        sendSms();
        sendPush();
    }
}
