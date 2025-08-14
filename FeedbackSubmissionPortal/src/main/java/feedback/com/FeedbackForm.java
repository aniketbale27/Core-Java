package feedback.com;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/FeedbackForm")
public class FeedbackForm extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String StudentName = request.getParameter("StudentName");
        String Course = request.getParameter("Course");
        String Rating = request.getParameter("Rating");
        String Comment = request.getParameter("Comment");

        String url = "jdbc:mysql://localhost:3306/FeedbackData";
        String user = "root";
        String userPassword = "Aniket@27";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, user, userPassword)) {
                PreparedStatement preparedStatement = connection.prepareStatement(
                    "insert into Feedback (Student_Name, Course, Rating, Comment) values (?, ?, ?, ?)");
                preparedStatement.setString(1, StudentName);
                preparedStatement.setString(2, Course);
                preparedStatement.setString(3, Rating);
                preparedStatement.setString(4, Comment);
                preparedStatement.executeUpdate();

                request.setAttribute("message", "Thank you for your feedback!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
                dispatcher.forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Internal error: " + e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
            dispatcher.forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }
}
