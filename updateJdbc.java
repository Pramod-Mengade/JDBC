import java.io.*;
import java.sql.*;

public class updateJdbc{
    public static void main(String[] args) {
            try{
                //Connection
                Connection con = ConnectionProvider.getConnection();

                // Querry

                String querry = "Update table1 set tName = ? , tCity = ? where tId = ?";

                PreparedStatement pstmt =  con.prepareStatement(querry);

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter New tName");

                String Name = br.readLine();

                System.out.println("Enter New tCity");

                String City = br.readLine();

                System.out.println("Enter Id");

                int id = Integer.parseInt(br.readLine());

                pstmt.setString(1, Name);
                pstmt.setString(2, City);
                pstmt.setInt(3, id);

                pstmt.executeUpdate();

            }catch(Exception e){
                e.printStackTrace();
            }
    }
}