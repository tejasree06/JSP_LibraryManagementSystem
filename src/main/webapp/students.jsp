<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Students</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }
        .container { max-width: 1000px; margin: 0 auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 0 20px rgba(0,0,0,0.1); }
        h1 { color: #333; text-align: center; margin-bottom: 30px; }
        .nav { text-align: center; margin-bottom: 30px; }
        .nav a { margin: 0 15px; padding: 10px 20px; background: #2196F3; color: white; text-decoration: none; border-radius: 5px; }
        .nav a:hover { background: #1976D2; }
        .form-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 30px; padding: 20px; background: #f8f9fa; border-radius: 8px; }
        input[type="text"], input[type="email"] { width: 100%; padding: 12px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        input[type="submit"] { background: #FF9800; color: white; padding: 12px 30px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; grid-column: 1/-1; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #2196F3; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        tr:hover { background-color: #e8f4f8; }
        .message { padding: 15px; margin: 20px 0; border-radius: 5px; font-weight: bold; }
        .success { background: #d4edda; color: #155724; }
        .error { background: #f8d7da; color: #721c24; }
    </style>
</head>
<body>
    <div class="container">
        <h1>👥 Student Management</h1>
        
        <div class="nav">
            <a href="dashboard">🏠 Dashboard</a>
            <a href="books">📚 Books</a>
            <a href="students">👥 Students</a>
            <a href="issues">📋 Issues</a>
        </div>
        
        <!-- SUCCESS/ERROR MESSAGES -->
        <c:if test="${param.msg != null}">
            <div class="message success">✅ ${param.msg}</div>
        </c:if>
        <c:if test="${param.error != null}">
            <div class="message error">❌ ${param.error}</div>
        </c:if>
        <c:if test="${error != null}">
            <div class="message error">❌ ${error}</div>
        </c:if>
        
        <!-- ADD STUDENT FORM -->
        <h2>➕ Add New Student</h2>
        <form action="addStudent" method="post" class="form-grid">
            <div>
                <label>Student Name:</label>
                <input type="text" name="name" required>
            </div>
            <div>
                <label>Email:</label>
                <input type="email" name="email" required>
            </div>
            <div>
                <label>Phone (Optional):</label>
                <input type="text" name="phone">
            </div>
            <input type="submit" value="Add Student">
        </form>
        
        <!-- STUDENTS TABLE -->
        <h2>📋 All Students (${studentList != null ? studentList.size() : 0})</h2>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
            </tr>
            <c:choose>
                <c:when test="${studentList != null && !empty studentList}">
                    <c:forEach var="student" items="${studentList}">
                        <tr>
                            <td>${student.id}</td>
                            <td>${student.name}</td>
                            <td>${student.email}</td>
                            <td>${student.phone}</td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="4" style="text-align:center; color:#666; padding:40px;">
                            No students registered. Add some above! 👆
                        </td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </table>
    </div>
</body>
</html>
