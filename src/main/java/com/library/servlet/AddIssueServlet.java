package com.library.servlet;

import com.library.dao.IssueDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/addIssue")
public class AddIssueServlet extends HttpServlet {
    private IssueDAO issueDAO = new IssueDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        try {
            int bookId = Integer.parseInt(request.getParameter("bookId"));
            int studentId = Integer.parseInt(request.getParameter("studentId"));
            
            issueDAO.issueBook(bookId, studentId);
            response.sendRedirect("issues?success=Book issued successfully!");
        } catch (NumberFormatException | SQLException e) {
            e.printStackTrace();
            response.sendRedirect("issues?error=" + e.getMessage().replace(" ", "+"));
        }
    }
}
