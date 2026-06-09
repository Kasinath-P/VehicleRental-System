package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database details
	
    private static final String URL = "jdbc:mysql://localhost:3306/vrs_db";
    private static final String USER = "root";
    private static final String PASSWORD = "passsql123"; 
    
    // Static variable to hold connection
    private static Connection connection = null;

    // Get connection method
    public static Connection getConnection() {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Creating connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✓ Connected to Database!");
            return connection;
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver Error: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.out.println("❌ Connection Error: " + e.getMessage());
            return null;
        }
    }

    // Closing connection 
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Connection Closed!");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error closing connection: " + e.getMessage());
        }
    }
}