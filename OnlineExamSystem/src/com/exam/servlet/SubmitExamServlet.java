package com.exam.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import com.exam.dao.DBConnection;

@WebServlet("/submitExam")
public class SubmitExamServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int score = 0;


        try {

            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM questions";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                int id = rs.getInt("id");

                String correct =
                        rs.getString("correct_answer");

                String userAnswer =
                        request.getParameter("q" + id);

                if(correct.equals(userAnswer)) {

                    score++;

                }
            }

            String insert =
                    "INSERT INTO results(user_id, score) VALUES(?,?)";

            PreparedStatement ps2 =
                    conn.prepareStatement(insert);

            ps2.setInt(1, 1);

            ps2.setInt(2, score);

            ps2.executeUpdate();
            request.setAttribute("score", score);

            try {

                request.getRequestDispatcher("result.jsp")
                        .forward(request, response);

            } catch (Exception e) {

                e.printStackTrace();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}