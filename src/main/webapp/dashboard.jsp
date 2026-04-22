<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management Navigation</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f9f9f9;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .nav-container {
            background: white;
            padding: 40px 60px;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.1);
            text-align: center;
        }
        h1 {
            margin-bottom: 30px;
            color: #333;
        }
        .nav-links {
            display: flex;
            gap: 40px;
            justify-content: center;
        }
        .nav-links a {
            text-decoration: none;
            color: #2196F3;
            font-size: 1.5em;
            font-weight: 600;
            padding: 15px 25px;
            border: 2px solid #2196F3;
            border-radius: 8px;
            transition: background-color 0.3s, color 0.3s;
        }
        .nav-links a:hover {
            background-color: #2196F3;
            color: white;
        }
    </style>
</head>
<body>
    <div class="nav-container">
        <h1>Library Management System</h1>
        <div class="nav-links">
            <a href="books">Manage Books</a>
            <a href="students">Manage Students</a>
            <a href="issues">Manage Issues</a>
        </div>
    </div>
</body>
</html>
