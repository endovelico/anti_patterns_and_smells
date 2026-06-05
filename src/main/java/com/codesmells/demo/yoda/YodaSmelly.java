package com.codesmells.demo.yoda;

public class YodaSmelly {

    private int count;
    private String status;
    private boolean enabled;

    public YodaSmelly(int count, String status, boolean enabled) {
        this.count = count;
        this.status = status;
        this.enabled = enabled;
    }

    public void printState() {

        if (0 == count) {
            System.out.println("Count is zero");
        }

        if ("READY".equals(status)) {
            System.out.println("Ready");
        }

        if (true == enabled) {
            System.out.println("Enabled");
        }

        if (10 < count) {
            System.out.println("Count is greater than ten");
        }

        if (100 != count) {
            System.out.println("Count is not one hundred");
        }
    }
}