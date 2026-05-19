package com.exam.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import com.exam.dao.DBConnection;


@WebServlet("/adminLogin")
public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        try {

            Connection conn =
            DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE email=? AND password=? AND role='admin'";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                response.sendRedirect("addQuestion.html");

            } else {

                response.getWriter()
                        .println("Invalid Admin Login");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}