package com.studentapp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found!", e);
        }
    }

    // UPDATE THESE WITH YOUR OWN MySQL DETAILS
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String DB_USER = "root";          // Change if different
    private static final String DB_PASS = "eluelham2225"; // ← CHANGE THIS TO YOUR ACTUAL MYSQL PASSWORD

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String yearStr = request.getParameter("year");

        // Basic validation
        if (name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                yearStr == null || yearStr.trim().isEmpty()) {

            sendError(response, "All fields are required!");
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearStr);
            if (year < 1 || year > 4) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            sendError(response, "Year must be a number between 1 and 4.");
            return;
        }

        // Insert into database
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO students (name, email, year) VALUES (?, ?, ?)")) {

            stmt.setString(1, name.trim());
            stmt.setString(2, email.trim().toLowerCase());
            stmt.setInt(3, year);
            stmt.executeUpdate();

            // Success → redirect to view all students
            response.sendRedirect(request.getContextPath() + "/show_all");



        } catch (SQLException e) {
            // Common error: duplicate email
            if (e.getMessage().contains("Duplicate entry")) {
                sendError(response, "This email is already registered!");
            } else {
                sendError(response, "Database error: " + e.getMessage());
            }
        }
    }

    private void sendError(HttpServletResponse response, String message) throws IOException {
        response.setContentType("text/html");
        response.getWriter().println(
                "<h3 style='color:red; text-align:center;'>" + message + "</h3>" +
                        "<p><a href='register.html'>← Back to Registration</a></p>");
    }
}