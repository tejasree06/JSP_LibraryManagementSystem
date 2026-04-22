package com.library.servlet;

import com.library.util.DatabaseConnection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/test")
public class TestConnectionServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<h2>🧪 Database Connection Test</h2>");
        try (Connection conn = DatabaseConnection.getConnection()) {
            out.println("<p style='color:green;font-size:20px;'>✅ SUCCESS: Connected to librarydb!</p>");
            out.println("<p>Database ready for Library Management System.</p>");
        } catch (SQLException e) {
            out.println("<p style='color:red;font-size:20px;'>❌ ERROR: " + e.getMessage() + "</p>");
            e.printStackTrace();
        }
        out.close();
    }
}
