package com.codesmells.demo.refused_bequest;

public class RefusedBequestSmell {

    // Base class
    static abstract class Bird {

        public void fly() {
            System.out.println("Flying in the sky");
        }

        public void eat() {
            System.out.println("Eating food");
        }
    }

    // ❌ Problem: Penguin inherits but cannot fly
    static class Penguin extends Bird {

        @Override
        public void fly() {
            // refuses inherited behavior
            throw new UnsupportedOperationException("Penguins can't fly");
        }

        @Override
        public void eat() {
            System.out.println("Eating fish");
        }
    }

    public static void main(String[] args) {
        Bird bird = new Penguin();

        bird.eat();
        bird.fly(); // ❌ runtime failure
    }
}
