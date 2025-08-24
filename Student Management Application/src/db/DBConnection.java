package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection con;

    public static Connection createConnection() {
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Database credentials
            String user = "root";
            String pass = "toorrrrr";
            String url = "jdbc:mysql://localhost:3306/student"; // Ensure 'student' is your DB name

            // Create the connection
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return con;
    }
}

