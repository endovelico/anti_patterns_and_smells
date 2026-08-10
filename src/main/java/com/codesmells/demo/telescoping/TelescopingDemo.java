/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.codesmells.demo.telescoping;

/**
 *
 * @author endovelico
 */
public class TelescopingDemo {
    
    private String name;
    private String email;
    private int age;
    private String phone;
    private String address;

    public TelescopingDemo(String name) {
        this(name, null);
    }

    public TelescopingDemo(String name, String email) {
        this(name, email, 0);
    }

    public TelescopingDemo(String name, String email, int age) {
        this(name, email, age, null);
    }

    public TelescopingDemo(String name, String email, int age, String phone) {
        this(name, email, age, phone, null);
    }

    public TelescopingDemo(String name, String email, int age, String phone, String address) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.phone = phone;
        this.address = address;
    }

    public static void main(String[] args) {
        TelescopingDemo user = new TelescopingDemo(
            "Alice",
            "alice@example.com",
            30,
            "555-1234",
            "123 Main St"
        );
    }
}
