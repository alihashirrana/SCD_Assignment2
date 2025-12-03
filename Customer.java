package com.scd.refactored;

public class Customer {
    private String name;
    private String address;
    private UserType type;

    public Customer(String name, String address, UserType type) {
        this.name = name;
        this.address = address;
        this.type = type;
    }

    // Getters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public UserType getType() { return type; }
}
