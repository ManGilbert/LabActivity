package com.mycompany.clientregistrationapp.model;

public class Patient {
    private int id;
    private String fullName;
    private String gender;
    private int age;
    private String phone;

    // Constructors
    public Patient() {}

    public Patient(String fullName, String gender, int age, String phone) {
        this.fullName = fullName;
        this.gender = gender;
        this.age = age;
        this.phone = phone;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
