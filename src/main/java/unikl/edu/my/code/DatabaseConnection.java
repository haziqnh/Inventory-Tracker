package unikl.edu.my.code;
import java.sql.*;  

/**
 *
 * @author haziq
 * 
 * - AHMAD HAZIQ BIN NOR HASSAN
 * - ADAM HAIQAL BIN JAFFAR
 */
public class DatabaseConnection {
    
    private Connection connection;
    
    public DatabaseConnection(String dbName) {
        String url = "jdbc:sqlite:" + dbName; // Using SQLite
        
        try {
            Class.forName("org.sqlite.JDBC");   // Register JDBC driver

            connection = DriverManager.getConnection(url);  // Establish connection to DB
            System.out.println("Connected to the database.");
        } catch (Exception e) {
            System.err.println("Error connecting to the database: " + e.getMessage());
        }
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    public void closeConnection() {
        try {
            if (connection != null)
                connection.close();
            System.out.println("Connection closed.");
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
}
