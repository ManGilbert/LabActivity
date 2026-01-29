package com.mycompany.clientregistrationapp.controller;

import com.mycompany.clientregistrationapp.model.Client;
import com.mycompany.clientregistrationapp.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/*
 * Controller to fetch all clients and show in view
 */
@WebServlet("/viewClients")
public class ViewClientsController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("boss") == null) {
            response.sendRedirect("bossLogin");
            return;
        }

        List<Client> clientList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM client ORDER BY created_at DESC";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Client client = new Client(
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address")
                );
                clientList.add(client);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Pass list to JSP
        request.setAttribute("clients", clientList);
        request.getRequestDispatcher("view/clients.jsp")
               .forward(request, response);
    }
}
