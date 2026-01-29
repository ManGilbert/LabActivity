package com.mycompany.clientregistrationapp.model;

/*
 * Model class for Boss account
 */
public class Boss {

    private int id;
    private String username;
    private String fullName;

    public Boss() {}

    public Boss(int id, String username, String fullName) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
    }

    // Getters (used by EL)
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }
}
