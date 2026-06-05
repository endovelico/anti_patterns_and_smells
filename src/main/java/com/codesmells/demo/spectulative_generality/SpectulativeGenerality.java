package com.codesmells.demo.spectulative_generality;

public class SpectulativeGenerality {

    // ❌ Speculative: abstraction for multiple notification types
    interface NotificationSender {
        void send(String message);
    }

    // ❌ Only one implementation exists
    static class EmailSender implements NotificationSender {
        public void send(String message) {
            System.out.println("Email: " + message);
        }
    }

    // ❌ Speculative config wrapper
    static class NotificationConfig {
        boolean enableEmail = true;
        boolean enableSms = false; // never used
        boolean enablePush = false; // never used
    }

    static class NotificationService {

        private NotificationSender sender;

        public NotificationService(NotificationSender sender) {
            this.sender = sender;
        }

        public void notifyUser(String message) {
            sender.send(message);
        }
    }

    public static void main(String[] args) {
        NotificationConfig config = new NotificationConfig();

        // only email is ever used
        NotificationService service =
                new NotificationService(new EmailSender());

        service.notifyUser("Hello!");
    }
}
