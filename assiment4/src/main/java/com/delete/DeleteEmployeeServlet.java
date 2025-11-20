package com.delete;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteEmployeeServlet")
public class DeleteEmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String empId = request.getParameter("employeeId");

        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb", 
                    "root", 
                    "root"
            );

            String sql = "DELETE FROM employees WHERE EmployeeID = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, empId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                request.setAttribute("message", "Employee with ID " + empId + " has been successfully deleted.");
                request.getRequestDispatcher("success.jsp").forward(request, response);
            } else {
                request.setAttribute("message", "Error: No employee found with ID " + empId);
                request.getRequestDispatcher("error.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Server Error: " + e.getMessage());
            request.getRequestDispatcher("error.jsp").forward(request, response);
        } 
    }
}
