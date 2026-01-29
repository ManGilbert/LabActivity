package com.mycompany.clientregistrationapp.util;

import java.sql.Connection;
import java.sql.DriverManager;

/*
 * SB (Single Base / Simple Bean) for DB connection
 * Handles database connection logic
 */
public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/client_registration_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // your MySQL password

    // Method to get database connection
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("DB Connected Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
