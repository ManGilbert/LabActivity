package com.mycompany.clientregistrationapp.controller;

import com.mycompany.clientregistrationapp.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

/*
 * Controller Servlet
 * Handles adding a new client by the boss
 * Accessible only when boss session exists
 */
@WebServlet("/addClient")
public class AddClientController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        /* ================= SECURITY CHECK ================= */
        // Get existing session (do not create new one)
        HttpSession session = request.getSession(false);

        // If boss is not logged in, redirect to login
        if (session == null || session.getAttribute("boss") == null) {
            response.sendRedirect("bossLogin");
            return;
        }

        /* ================= READ FORM DATA ================= */
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        /* ================= DATABASE INSERT ================= */
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO client (name, email, phone, address) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, address);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        /* ================= REDIRECT ================= */
        // After saving, go back to boss home page
        // Set success message
        session.setAttribute("successMessage", "Client registered successfully!");

// Redirect back to boss home
        response.sendRedirect("view/home.jsp");

    }
}
