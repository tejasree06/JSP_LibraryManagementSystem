package com.library.servlet;

import com.library.dao.BookDAO;
import com.library.dao.StudentDAO;
import com.library.dao.IssueDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@WebServlet("/issues")
public class ListIssuesServlet extends HttpServlet {
    private IssueDAO issueDAO = new IssueDAO();
    private BookDAO bookDAO = new BookDAO();
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            List<Map<String, Object>> issues = issueDAO.getAllIssues();
            List<Map<String, Object>> books = bookDAO.getAllBooks();
            List<Map<String, Object>> students = studentDAO.getAllStudents();

            request.setAttribute("issueList", issues);
            request.setAttribute("bookList", books);
            request.setAttribute("studentList", students);

            request.getRequestDispatcher("/issues.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/issues.jsp").forward(request, response);
        }
    }
}
