package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Database connection utility
public class DBConnection {
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USERNAME = "onlineQiuzSystem";
    private static final String PASSWORD = "2972";

    // Get database connection
    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Connection to Oracle Database successful!");
        } catch (ClassNotFoundException e) {
            System.err.println("Oracle JDBC Driver not found! Ensure ojdbc.jar is added to the lib directory.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Connection failed! Check credentials, URL, or ensure database is running.");
            e.printStackTrace();
        }
        return connection;
    }
}
