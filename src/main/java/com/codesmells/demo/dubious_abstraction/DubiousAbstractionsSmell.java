package com.codesmells.demo.dubious_abstraction;

public class DubiousAbstractionsSmell {

    public void sendNotification(Notification notification) {
        notification.send();
    }

    interface Notification {
        void send();
    }

    class EmailNotification implements Notification {
        @Override
        public void send() {
            System.out.println("Sending email");
        }
    }
}
