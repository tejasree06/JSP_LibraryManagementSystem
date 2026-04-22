package com.library.servlet;

import com.library.dao.BookDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {
    private BookDAO bookDAO = new BookDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String isbn = request.getParameter("isbn");
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        try {
            bookDAO.addBook(title, author, isbn, quantity);
            response.sendRedirect("books?msg=Book added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            String error = e.getMessage().contains("Duplicate") ? 
                "ISBN already exists!" : "Database error";
            response.sendRedirect("books?error=" + error.replace(" ", "+"));
        }
    }
}
