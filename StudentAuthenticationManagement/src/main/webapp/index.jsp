<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Login</title>
</head>
<body>
    <h1>Student Login</h1>
    <form action="LoginServlet" method="post">
        Username : <input type="text" name="Username" placeholder="Username" required><br><br>
        Password : <input type="password" name="Password" placeholder="Password" required><br><br>
        <input type="submit" value="Login"><br><br>
    </form>
    
    
    <% 
        String message = (String) request.getAttribute("message");
        if (message != null) {
    %>
        <p style="color: blue;"><%= message %></p>
    <%
        }
    %>
    
</body>
</html>
