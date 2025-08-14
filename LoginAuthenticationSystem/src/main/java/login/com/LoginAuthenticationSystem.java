package login.com;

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
import java.sql.ResultSet;

@WebServlet("/LoginAuthenticationSystem")
public class LoginAuthenticationSystem extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("Username");
        String userpassword = request.getParameter("Password");

        String jdbcUrl = "jdbc:mysql://localhost:3306/VPKBIET_Database";
        String dbUser = "root";
        String dbPassword = "Aniket@27";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(jdbcUrl, dbUser, dbPassword)) {
                PreparedStatement preparedStatement = connection.prepareStatement(
                        "SELECT * FROM EntcDatabase WHERE User_Id = ? AND Password = ?");
                preparedStatement.setString(1, username);
                preparedStatement.setString(2, userpassword);

                ResultSet rs = preparedStatement.executeQuery();

                if (rs.next()) {
                    request.setAttribute("message", "Login Successfully ......");
                } else {
                    request.setAttribute("message", "Invalid Username Or Password !");
                }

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

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }
}
