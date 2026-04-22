package com.library.servlet;

import com.library.dao.BookDAO;
import com.library.dao.StudentDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            BookDAO bookDAO = new BookDAO();
            StudentDAO studentDAO = new StudentDAO();
            
            List<Map<String, Object>> books = bookDAO.getAllBooks();
            List<Map<String, Object>> students = studentDAO.getAllStudents();
            
            request.setAttribute("bookCount", books.size());
            request.setAttribute("studentCount", students.size());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        }
    }
}
