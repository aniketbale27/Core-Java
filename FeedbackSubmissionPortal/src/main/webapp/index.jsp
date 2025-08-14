<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Login</title>
</head>
<body>
    <h1>Student Login</h1>
    <form action="FeedbackForm" method="post">
        Student Name : <input type="text" name="StudentName" placeholder="Student Name" required><br><br>
        Course : <input type="text" name="Course" placeholder="Course" required><br><br>
        Rating : <input type="text" name="Rating" placeholder="Rating (0-10)"> <br><br>
        Comment : <br>
        <textarea name="Comment" placeholder="Write your comment here..." rows="4" cols="60"></textarea><br><br>
        <input type="submit" value="Submit"><br><br>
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
