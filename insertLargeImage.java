import java.io.File;
import java.io.FileInputStream;
import java.sql.*;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
class insertLargeImage{
    public static void main(String[]args){
        try{
            Connection c = ConnectionProvider.getConnection();
            // Querry 

            String q = "INSERT INTO table3(pic) values(?)";

            PreparedStatement pstmt = c.prepareStatement(q);

            JFileChooser  jfc = new JFileChooser();

            jfc.showOpenDialog(null);

           File file = jfc.getSelectedFile();

           FileInputStream fis = new FileInputStream(file);

           pstmt.setBinaryStream(1, fis,fis.available());

           pstmt.executeUpdate();

           //System.out.println("done..");

           JOptionPane.showMessageDialog(null,"Sucess");
            


        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
