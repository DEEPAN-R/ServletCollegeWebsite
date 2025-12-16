package servlet.listener;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;

import java.sql.*;

@WebListener
public class DBContextListener implements ServletContextListener {

    private Connection connection;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college", "root", "root"
            );
            sce.getServletContext().setAttribute("DBConnection", connection);
            System.out.println("Database connection initialized.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            if (connection != null && !connection.isClosed())
                connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}