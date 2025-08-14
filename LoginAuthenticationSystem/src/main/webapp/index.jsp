<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Authentication System</title>
</head>
<body>
    <h2>Welcome to the Login Authentication System</h2>
    <hr>

    <div>
        <h3>Register Here : <button onclick="location.href='Register.jsp'">Register</button></h3>
        <br></br>
         <h3>Login Here : <button onclick="location.href='login.jsp'">Login</button></h3>
        <br></br>
    </div>

    <br><br>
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
