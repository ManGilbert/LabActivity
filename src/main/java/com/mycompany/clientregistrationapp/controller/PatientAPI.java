package com.mycompany.clientregistrationapp.controller;

import com.mycompany.clientregistrationapp.dao.PatientDAO;
import com.mycompany.clientregistrationapp.model.Patient;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "PatientAPI", urlPatterns = {"/PatientAPI"})
public class PatientAPI extends HttpServlet {

    private PatientDAO patientDAO = new PatientDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        List<Patient> patients = patientDAO.getAllPatients();
        PrintWriter out = response.getWriter();

        out.print("[");
        for (int i = 0; i < patients.size(); i++) {
            Patient p = patients.get(i);

            out.print("{");
            out.print("\"id\":" + p.getId() + ",");
            out.print("\"fullName\":\"" + p.getFullName() + "\",");
            out.print("\"gender\":\"" + p.getGender() + "\",");
            out.print("\"age\":" + p.getAge() + ",");
            out.print("\"phone\":\"" + p.getPhone() + "\"");
            out.print("}");

            if (i < patients.size() - 1) {
                out.print(",");
            }
        }
        out.print("]");
    }
}
