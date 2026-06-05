package com.codesmells.demo.primitive_obsession;

public class PrimitiveObsessionSmell {

    public void registerUser(
            String name,
            String email,
            String phone,
            String countryCode,
            int age) {

        if (age >= 18 && email.contains("@") && phone.length() > 6) {
            System.out.println("User registered: " + name);
        }
    }

    public void sendSms(String phone, String countryCode) {
        System.out.println("Sending SMS to +" + countryCode + phone);
    }
}
