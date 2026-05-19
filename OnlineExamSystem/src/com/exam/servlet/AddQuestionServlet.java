package com.exam.servlet;
import com.exam.dao.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/addQuestion")
public class AddQuestionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        String question = request.getParameter("question");
        String option1 = request.getParameter("option1");
        String option2 = request.getParameter("option2");
        String option3 = request.getParameter("option3");
        String option4 = request.getParameter("option4");
        String answer = request.getParameter("answer");

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                    "INSERT INTO questions(question,option1,option2,option3,option4,correct_answer) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, question);
            ps.setString(2, option1);
            ps.setString(3, option2);
            ps.setString(4, option3);
            ps.setString(5, option4);
            ps.setString(6, answer);

            int row = ps.executeUpdate();

            if(row > 0) {

                response.getWriter().println("Question Added Successfully");

            } else {

                response.getWriter().println("Failed");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}