package com.codesmells.demo.data_clump;

public class DataClumpRefactor {

    private final String street;
    private final String city;
    private final String postalCode;
    private final String country;

    public DataClumpRefactor(
            String street,
            String city,
            String postalCode,
            String country) {

        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.country = country;
    }
}
