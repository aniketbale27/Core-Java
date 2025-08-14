<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
</head>
<body>
    <h1>Welcome to the Login Page</h1>
    <form action="LoginAuthenticationSystem" method="post">
        <label for="Username">Username:</label>
        <input type="text" id="Username" name="Username" placeholder="Username" required><br><br>

        <label for="Password">Password:</label>
        <input type="password" id="Password" name="Password" placeholder="Password" required><br><br>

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
