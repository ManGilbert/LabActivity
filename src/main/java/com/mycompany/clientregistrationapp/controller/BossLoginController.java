package com.mycompany.clientregistrationapp.controller;

import com.mycompany.clientregistrationapp.model.Boss;
import com.mycompany.clientregistrationapp.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/bossLogin")
public class BossLoginController extends HttpServlet {

    // SHOW login page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("view/login.jsp")
                .forward(request, response);
    }

    // HANDLE login submit
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Boss boss = null;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM boss WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                boss = new Boss(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("full_name")
                );

                HttpSession session = request.getSession();
                session.setAttribute("boss", boss);

                response.sendRedirect("view/home.jsp");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("error", "Invalid username or password");
        request.getRequestDispatcher("view/login.jsp")
                .forward(request, response);
    }
}
