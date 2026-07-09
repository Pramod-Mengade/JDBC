import java.sql.*;
class ConnectionDemo {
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

            //close the connection
            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}