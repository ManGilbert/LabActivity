package com.mycompany.clientregistrationapp.model;

/*
 * Model class for Client
 */
public class Client {

    private int id;
    private String name;
    private String email;
    private String phone;
    private String address;

    public Client() {}

    public Client(String name, String email, String phone, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    // Getters (used by EL)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
    
    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }
}
