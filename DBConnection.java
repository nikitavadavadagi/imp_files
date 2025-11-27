import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bakery", // URL
                    "root", // your username
                    "HEMAbasu75$" // your password
            );
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
            Connection connection = DBConnection.getConnection();

            if (connection != null) {
                System.out.println("✅ Connection to the database was successful!");
                try {
                    connection.close(); // Always close the connection when done
                } catch (Exception e) {
                    System.err.println("⚠️ Failed to close the connection: " + e.getMessage());
                }
            } else {
                System.out.println("❌ Failed to connect to the database.");
            }
        }
    }


