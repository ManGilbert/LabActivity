package com.mycompany.clientregistrationapp.util;

public class TestDB {

    public static void main(String[] args) {
        if (DBConnection.getConnection() != null) {
            System.out.println("Connection TEST PASSED ✅");
        } else {
            System.out.println("Connection TEST FAILED ❌");
        }
    }
}
