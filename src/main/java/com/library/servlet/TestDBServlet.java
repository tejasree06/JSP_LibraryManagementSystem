package com.library.servlet;

import com.library.util.DatabaseConnection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/testdb")
public class TestDBServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html><html><head><title>DB Test</title>");
        out.println("<style>body{font-family:Arial;padding:20px;} .success{color:green;} .error{color:red;}</style>");
        out.println("</head><body><h2>🧪 DATABASE TEST</h2>");
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            out.println("<p class='success'>✅ CONNECTION OK! DB: " + conn.getCatalog() + "</p>");
            
            // Check tables
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet tables = meta.getTables(null, null, "BOOKS", new String[]{"TABLE"});
            boolean booksExists = tables.next();
            out.println(booksExists ? "<p class='success'>✅ BOOKS table OK</p>" : "<p class='error'>❌ BOOKS table MISSING!</p>");
            
            // Count books
            if (booksExists) {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM books");
                rs.next();
                out.println("<p>📚 Books count: <b>" + rs.getInt("count") + "</b></p>");
            }
            
        } catch (SQLException e) {
            out.println("<p class='error'>❌ DB ERROR: " + e.getMessage() + "</p>");
            out.println("<pre>" + e.toString() + "</pre>");
        }
        
        out.println("</body></html>");
    }
}
