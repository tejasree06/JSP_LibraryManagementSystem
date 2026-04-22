package com.library.dao;

import com.library.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class IssueDAO {
    
    public void issueBook(int bookId, int studentId) throws SQLException {
        String sql = "INSERT INTO issues (book_id, student_id, issue_date, status) VALUES (?, ?, CURDATE(), 'Issued')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, bookId);
            pstmt.setInt(2, studentId);
            pstmt.executeUpdate();
        }
    }
    
    public List<Map<String, Object>> getAllIssues() throws SQLException {
        List<Map<String, Object>> issues = new ArrayList<>();
        String sql = """
            SELECT i.id, i.issue_date, i.return_date, i.status,
                   b.id as book_id, b.title, b.author,
                   s.id as student_id, s.name, s.email
            FROM issues i 
            JOIN books b ON i.book_id = b.id
            JOIN students s ON i.student_id = s.id 
            ORDER BY i.issue_date DESC
            """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Map<String, Object> issue = new HashMap<>();
                issue.put("id", rs.getInt("id"));
                issue.put("issueDate", rs.getDate("issue_date"));
                issue.put("returnDate", rs.getDate("return_date"));
                issue.put("status", rs.getString("status"));
                issue.put("bookId", rs.getInt("book_id"));
                issue.put("bookTitle", rs.getString("title"));
                issue.put("bookAuthor", rs.getString("author"));
                issue.put("studentId", rs.getInt("student_id"));
                issue.put("studentName", rs.getString("name"));
                issue.put("studentEmail", rs.getString("email"));
                issues.add(issue);
            }
        }
        return issues;
    }
}
