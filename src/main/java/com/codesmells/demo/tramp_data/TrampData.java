package com.codesmells.demo.tramp_data;

public class TrampData {

    static class Controller {
        Service service = new Service();

        void handleRequest(int userId) {
            service.process(userId);
        }
    }

    static class Service {
        Repository repository = new Repository();

        void process(int userId) {
            repository.load(userId);
        }
    }

    static class Repository {

        void load(int userId) {
            System.out.println("Loading user " + userId);
        }
    }

    public static void main(String[] args) {
        new Controller().handleRequest(42);
    }
}
