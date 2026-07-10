import java.io.*;
import java.sql.*;
public class InsertDataDynamically {
    public static void main (String[]args) throws IOException{
        try{
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create Connection 

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc" ,"root" , "Pramod@2302");

            //create a Querry

            String querry = "INSERT INTO table2(tName ,tCity) values(? ,?)";

            String tName = br.readLine();
            String tCity = br.readLine();

            // Create a PreaparedStatement 

            PreparedStatement pstmt = con.prepareStatement(querry);

            System.out.println("Enter Name");
            pstmt.setString(1, tName);
            System.out.println("Enter City");
            pstmt.setString(2, tCity);

            pstmt.executeUpdate();

            System.out.println("Data Inserted Sucessfully");

            con.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}