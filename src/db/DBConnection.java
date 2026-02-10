package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * This class handles MySQL database connection
 * using JDBC.
 */
public class DBConnection {

    // CHANGE these according to your MySQL setup
    private static final String URL = "jdbc:mysql://localhost:3306/bank_system";
    private static final String USER = "root";
    private static final String PASSWORD = "Sneka@138";

    // Method to get database connection
    public static Connection getConnection() {
        Connection con = null;

        try {
            // Load MySQL JDBC Driver (optional for newer Java)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            con = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
        }

        return con;
    }
}
