package com.codesmells.demo.data_clump;

public class DataClumpSmell {

    public void shipOrder(
            String street,
            String city,
            String postalCode,
            String country) {

        System.out.println(
                "Shipping to " + street + ", " + city);
    }

    public void calculateShippingCost(
            String street,
            String city,
            String postalCode,
            String country) {

        System.out.println(
                "Calculating shipping cost");
    }
}
