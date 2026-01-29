package com.mycompany.clientregistrationapp.controller;

import com.mycompany.clientregistrationapp.dao.PatientDAO;
import com.mycompany.clientregistrationapp.model.Patient;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "PatientController", urlPatterns = {"/PatientController"})
public class PatientController extends HttpServlet {

    private PatientDAO patientDAO = new PatientDAO();

    // LOAD DATA AND DISPLAY TABLE
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get all patients from database
        List<Patient> patients = patientDAO.getAllPatients();

        // Send data to JSP
        request.setAttribute("patients", patients);

        // Forward to View
        request.getRequestDispatcher("patients/patients.jsp").forward(request, response);
    }

    // SAVE DATA FROM FORM
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String fullName = request.getParameter("fullName");
        String gender = request.getParameter("gender");
        int age = Integer.parseInt(request.getParameter("age"));
        String phone = request.getParameter("phone");

        // Create Patient object
        Patient patient = new Patient();
        patient.setFullName(fullName);
        patient.setGender(gender);
        patient.setAge(age);
        patient.setPhone(phone);

        // Save to database
        patientDAO.addPatient(patient);

        // Redirect to controller to reload table
        response.sendRedirect("PatientController");
    }
}
