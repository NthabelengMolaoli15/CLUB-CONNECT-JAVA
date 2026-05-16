package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConn {
    

    private static final String URL = "jdbc:mysql://localhost:3306/NthabelengMolaoli2333784";
    private static final String USER = "root";  // default username in XAMPP
    private static final String PASSWORD = "";  

    // This method tries to connect to MySQL and returns the connection object
    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to MySQL successfully!");
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }
}
