import java.sql.*;
public class CreateTable {
    public static void main(String[] args) {
        try {
            // Load the Driver Class 
            Class.forName("com.mysql.jdbc.Driver");

            // Establish the Connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Pramod@2302");   

            if (con.isClosed()) {
                System.out.println("Connection is Closed");
            } else {
                System.out.println("Connection is Opened");
            }   

            // Create a Query Statement
            String query = "CREATE TABLE table2 (tId INT PRIMARY KEY AUTO_INCREMENT, tName VARCHAR(50), tCity VARCHAR(50))";

            // Create Statement
            Statement stmt = con.createStatement();
            // Execute the Update
            stmt.executeUpdate(query);
            System.out.println("Table created successfully.");  

            // Close the connection
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}