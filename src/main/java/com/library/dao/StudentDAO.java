package com.library.dao;

import com.library.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class StudentDAO {
    
    // ADD STUDENT
    public void addStudent(String name, String email, String phone) throws SQLException {
        String sql = "INSERT INTO students (name, email, phone) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone != null ? phone : "");
            pstmt.executeUpdate();
        }
    }
    
    // GET ALL STUDENTS (DISPLAY)
    public List<Map<String, Object>> getAllStudents() throws SQLException {
        List<Map<String, Object>> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Map<String, Object> student = new HashMap<>();
                student.put("id", rs.getInt("id"));
                student.put("name", rs.getString("name"));
                student.put("email", rs.getString("email"));
                student.put("phone", rs.getString("phone"));
                students.add(student);
            }
        }
        return students;
    }
}
