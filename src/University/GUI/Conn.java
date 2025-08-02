package University.GUI;
import com.mysql.cj.protocol.Resultset;

import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    Conn(){
        String url = "jdbc:mysql://localhost:3306/universitydatabase";
        String user = "root";
        String password = "Rudra164@";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(url,user,password);
            s = c.createStatement();
            System.out.println("connection successfully!");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) throws SQLException {
        Conn obj = new Conn();
    }
}
