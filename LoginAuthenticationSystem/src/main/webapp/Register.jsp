<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
</head>
<body>
    <h2>Student Registration Form</h2>
    <form action="RegistrationFrom" method="post">
        <label for="UserId">UserId:</label>
        <input type="text" id="UserId" name="UserId" placeholder="UserId" required><br><br>

        <label for="Name">Name:</label>
        <input type="text" id="Name" name="Name" placeholder="Name" required><br><br>

        <label for="Email">Email:</label>
        <input type="email" id="Email" name="Email" placeholder="Email" required><br><br>

        <label for="Password">Password:</label>
        <input type="password" id="Password" name="Password" placeholder="Password" required><br><br>

        <input type="submit" value="Register"><br><br>
    </form>
</body>
</html>
