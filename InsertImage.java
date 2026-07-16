import java.io.FileInputStream;
import java.sql.*;
public class InsertImage{
    public static void main(String[] args){
        try{
            Class.forName("com.mysql.jdbc.Driver");

            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc", "root", "Pramod@2302");

            String q = "insert into table3(pic) values(?)";

            PreparedStatement pstmt = conn.prepareStatement(q);

            FileInputStream fis = new FileInputStream("stroberry.jpg");

            pstmt.setBinaryStream(1, fis,fis.available());

            pstmt.executeUpdate();

            System.out.println("Done.....");


        }catch(Exception e){
            System.out.println("Error!");
        }
    }
}