package com.library.servlet;

import com.library.dao.StudentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        
        try {
            studentDAO.addStudent(name, email, phone);
            response.sendRedirect("students?msg=Student added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            String error = e.getMessage().contains("Duplicate") ? 
                "Email already exists!" : "Database error: " + e.getMessage();
            response.sendRedirect("students?error=" + error.replace(" ", "+"));
        }
    }
}
