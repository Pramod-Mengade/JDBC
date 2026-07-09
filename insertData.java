import java.sql.*;
class insertData {
    public static void main(String[] args) {
        try {
            // Load the Driver Class
            Class.forName("com.mysql.jdbc.Driver");

            // Create a Connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Pramod@2302");

            if (con.isClosed()) {
                System.out.println("Connection is Closed");
            } else {
                System.out.println("Connection is Opened");
            }

            // Create a Query Statement
            String query = "INSERT INTO table1 ( tName, tCity) VALUES (?, ?)";

            // Create PreparedStatement
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setString(1, "Pramod");
            pstmt.setString(2, "Mumbai");

            // Execute the Update
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected + " row(s) inserted.");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
            