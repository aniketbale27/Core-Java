package login.com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/RegistrationFrom")
public class RegistrationFrom extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userId = request.getParameter("UserId");
        String name = request.getParameter("Name");
        String email = request.getParameter("Email");
        String password = request.getParameter("Password");

        String url = "jdbc:mysql://localhost:3306/VPKBIET_Database";
        String dbUser = "root";
        String dbPassword = "Aniket@27";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, dbUser, dbPassword)) {
                PreparedStatement preparedStatement = connection.prepareStatement(
                        "INSERT INTO EntcDatabase (User_Id, User_Name, Email, Password) VALUES (?, ?, ?, ?)");
                preparedStatement.setString(1, userId);
                preparedStatement.setString(2, name);
                preparedStatement.setString(3, email);
                preparedStatement.setString(4, password);

                int rows = preparedStatement.executeUpdate();

                if (rows > 0) {
                    request.setAttribute("message", "Registered Successfully. Please Login.");
                } else {
                    request.setAttribute("message", "Failed To Register!");
                }

                request.getRequestDispatcher("index.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Internal Error: " + e.getMessage());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }
}
