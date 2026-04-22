package com.library.dao;

import com.library.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class BookDAO {
    
    // ADD BOOK
    public void addBook(String title, String author, String isbn, int quantity) throws SQLException {
        String sql = "INSERT INTO books (title, author, isbn, quantity) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, isbn);
            pstmt.setInt(4, quantity);
            pstmt.executeUpdate();
        }
    }
    
    // GET ALL BOOKS (DISPLAY)
    public List<Map<String, Object>> getAllBooks() throws SQLException {
        List<Map<String, Object>> books = new ArrayList<>();
        String sql = "SELECT * FROM books ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Map<String, Object> book = new HashMap<>();
                book.put("id", rs.getInt("id"));
                book.put("title", rs.getString("title"));
                book.put("author", rs.getString("author"));
                book.put("isbn", rs.getString("isbn"));
                book.put("quantity", rs.getInt("quantity"));
                books.add(book);
            }
        }
        return books;
    }
}
