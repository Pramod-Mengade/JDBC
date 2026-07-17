import java.sql.*;
public class SelectJdbc{
    public static void main(String[]args){
        try{

            Connection con = ConnectionProvider.getConnection();

            String query = "Select * from table1";

            Statement stmt = con.createStatement();
           ResultSet set = stmt.executeQuery(query);

            while(set.next()){
               int id = set.getInt(1);
               String Name = set.getString(2);
               String City = set.getString(3);

               System.out.println(id + ":" + Name +":" + City); 
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}