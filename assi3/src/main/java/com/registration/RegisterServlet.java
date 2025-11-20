package com.registration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int roll = Integer.parseInt(request.getParameter("roll_no"));
        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");
        String acYear = request.getParameter("ac_year");
        String gender = request.getParameter("gender");

        // Get multiple checkbox values
        String[] qualArray = request.getParameterValues("qualification[]");
        String qualifications = "";
        if (qualArray != null) {
            qualifications = String.join(",", qualArray);   // store as comma-separated
        }

        try {
            Connection con = DBConnection.getConnection();

            // Check if student already exists
            PreparedStatement check = con.prepareStatement(
                    "SELECT roll_no FROM student WHERE roll_no = ?"
            );
            check.setInt(1, roll);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                out.println("<h3 style='color:red; text-align:center;'>This student is already registered!</h3>");
            } else {

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO student (roll_no, fname, lname, ac_year, gender, qualification) VALUES (?, ?, ?, ?, ?, ?)"
                );

                ps.setInt(1, roll);
                ps.setString(2, fname);
                ps.setString(3, lname);
                ps.setString(4, acYear);
                ps.setString(5, gender);
                ps.setString(6, qualifications);

                int row = ps.executeUpdate();

                if (row > 0) {
                    out.println("<h3 style='color:green; text-align:center;'>Successfully Registered!</h3>");
                }
            }

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
