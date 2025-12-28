package com.studentapp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
@WebServlet("/show_all")
public class ShowAllServlet extends HttpServlet {
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found!", e);
        }
    }

    // SAME DATABASE DETAILS AS ABOVE
    private static final String DB_URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "eluelham2225"; // ← CHANGE THIS TOO

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Registered Students</title>");
        out.println("<style>");
        out.println("body { background-color: #f0f0f0; font-family: Arial, sans-serif; text-align: center; }");
        out.println("h2 { margin: 40px; }");
        out.println("table { width: 70%; margin: 20px auto; border-collapse: collapse; background: white; }");
        out.println("th, td { border: 1px solid #ccc; padding: 12px; text-align: left; }");
        out.println("th { background-color: #e9e9e9; }");
        out.println("a { display: inline-block; margin: 20px; padding: 10px 20px; background: #007bff; color: white; text-decoration: none; border-radius: 5px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>Registered Students</h2>");

        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT name, email, year FROM students ORDER BY id")) {

            out.println("<table>");
            out.println("<tr><th>Name</th><th>Email</th><th>Year</th></tr>");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getInt("year") + (rs.getInt("year") == 1 ? "st" : rs.getInt("year") == 2 ? "nd" : rs.getInt("year") == 3 ? "rd" : "th") + "</td>");
                out.println("</tr>");
            }

            if (!hasData) {
                out.println("<tr><td colspan='3' style='text-align:center;'>No students registered yet.</td></tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error loading data: " + e.getMessage() + "</p>");
        }

        out.println("<a href='register.html'>Register New Student</a>");
        out.println("</body></html>");
    }
}