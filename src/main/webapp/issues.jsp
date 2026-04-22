<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Issues - Library Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .navbar-brand { font-weight: bold; font-size: 1.5rem; }
        .nav-link { transition: color 0.3s; }
        .nav-link:hover { color: #0d6efd !important; }
        .active-nav { background-color: #e7f1ff; border-radius: 8px; }
        .card { box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
    </style>
</head>
<body>
    <!-- 🏠 NAVIGATION BAR -->
    <nav class="navbar navbar-expand-lg navbar-light bg-light sticky-top shadow-sm">
        <div class="container">
            <a class="navbar-brand text-primary" href="dashboard">
                <i class="fas fa-book me-2"></i>Library Management
            </a>
            
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link ${param.page == 'dashboard' ? 'active fw-bold' : ''}" href="dashboard">
                            <i class="fas fa-tachometer-alt me-1"></i>Dashboard
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link ${param.page == 'books' ? 'active fw-bold' : ''}" href="books">
                            <i class="fas fa-book me-1"></i>Books
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link ${param.page == 'students' ? 'active fw-bold' : ''}" href="students">
                            <i class="fas fa-users me-1"></i>Students
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active fw-bold ${param.page == 'issues' ? 'active-nav' : ''}" href="issues">
                            <i class="fas fa-exchange-alt me-1"></i>Issues
                        </a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- 📊 MAIN CONTENT -->
    <div class="container mt-4">
        <h2 class="mb-4">
            <i class="fas fa-exchange-alt text-primary me-2"></i>Book Issues Management
        </h2>
        
        <!-- SUCCESS/ERROR MESSAGES -->
        <c:if test="${not empty param.success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle me-2"></i>${param.success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        <c:if test="${not empty param.error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-triangle me-2"></i>${param.error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-triangle me-2"></i>${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- ➕ ISSUE FORM -->
        <div class="card mb-4">
            <div class="card-header bg-primary text-white">
                <h5 class="mb-0"><i class="fas fa-plus-circle me-2"></i>Issue New Book</h5>
            </div>
            <div class="card-body">
                <form action="addIssue" method="post">
                    <div class="row g-3">
                        <div class="col-md-5">
                            <label class="form-label fw-bold">📚 Book:</label>
                            <select name="bookId" class="form-select" required>
                                <option value="">-- Select Book --</option>
                                <c:forEach var="book" items="${bookList}">
                                    <option value="${book.id}">
                                        ${book.title} by ${book.author}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-5">
                            <label class="form-label fw-bold">👤 Student:</label>
                            <select name="studentId" class="form-select" required>
                                <option value="">-- Select Student --</option>
                                <c:forEach var="student" items="${studentList}">
                                    <option value="${student.id}">
                                        ${student.name} (${student.email})
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-2 d-flex align-items-end">
                            <button type="submit" class="btn btn-primary w-100">
                                <i class="fas fa-paper-plane me-2"></i>Issue Book
                            </button>
                        </div>
                    </div>
                </form>
            </div>
        </div>

        <!-- 📋 ISSUES TABLE -->
        <div class="card">
            <div class="card-header d-flex justify-content-between align-items-center">
                <h5 class="mb-0">
                    <i class="fas fa-list me-2"></i>Issued Books 
                    <span class="badge bg-primary ms-2">${issueList != null ? issueList.size() : 0}</span>
                </h5>
            </div>
            <div class="card-body">
                <c:choose>
                    <c:when test="${empty issueList}">
                        <div class="text-center py-5 text-muted">
                            <i class="fas fa-inbox fa-3x mb-3 opacity-50"></i>
                            <h5>No issues found</h5>
                            <p>Issue some books using the form above!</p>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead class="table-dark">
                                    <tr>
                                        <th>ID</th>
                                        <th>Book</th>
                                        <th>Student</th>
                                        <th>Issue Date</th>
                                        <th>Status</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="issue" items="${issueList}">
                                        <tr>
                                            <td><strong>#${issue.id}</strong></td>
                                            <td>
                                                <strong>${issue.bookTitle}</strong><br>
                                                <small class="text-muted">by ${issue.bookAuthor}</small>
                                            </td>
                                            <td>
                                                <strong>${issue.studentName}</strong><br>
                                                <small class="text-muted">${issue.studentEmail}</small>
                                            </td>
                                            <td>${issue.issueDate}</td>
                                            <td>
                                                <span class="badge bg-${issue.status == 'Issued' ? 'primary' : 'success'} fs-6 px-3 py-2">
                                                    ${issue.status}
                                                </span>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
