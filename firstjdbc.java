import java.sql.*;

class firstjdbc {

    public static void main( String []  args){
        try{
        //Load The Driver Class

        Class.forName("com.mysql.jdbc.Driver");

        // Create A Connection 
      Connection con = DriverManager.getConnection("jdbc:mysql://Localhost:3306/jdbc", "root", "Pramod@2302");
        

        if(con.isClosed()){
            System.out.println("Connection is Closed");
        }
        else{
            System.out.println("Connection is Opened");
        }

        //create a Querry Statement 

        String querry = "select * from jdbc";

        //create Statement 

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(querry);

        //Process The Result Set
        while(rs.next()){
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));
        }

        //close the connection
        con.close();
    }
    

        catch(Exception e){
            System.out.println(e);
    }

    }
}


