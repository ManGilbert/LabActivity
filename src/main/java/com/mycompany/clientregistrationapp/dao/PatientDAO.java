package com.mycompany.clientregistrationapp.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.clientregistrationapp.model.Patient;
import com.mycompany.clientregistrationapp.util.DBConnection;

public class PatientDAO {

    // Insert patient
    public void addPatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO patients(full_name, gender, age, phone) VALUES (?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getFullName());
            ps.setString(2, p.getGender());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getPhone());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get all patients (for REST)
    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patients");

            while (rs.next()) {
                Patient p = new Patient();
                p.setId(rs.getInt("id"));
                p.setFullName(rs.getString("full_name"));
                p.setGender(rs.getString("gender"));
                p.setAge(rs.getInt("age"));
                p.setPhone(rs.getString("phone"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
