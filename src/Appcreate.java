import java.sql.*;
import java.util.Scanner;

public class AppCreate {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/";
        String user = "root";
        String password = "root";
        String sql = "CREATE TABLE IF NOT EXISTS data (" + "id INT AUTO_INCREMENT PRIMARY KEY," + "name VARCHAR(100) NOT NULL," +"value VARCHAR(100)"+")";
        try (Connection conn = DriverManager.getconnection(url,user,password);
        statement sint = conn.createstatement()) {
            System.out.println("Table 'data' created successfully.");
        }
         catch (Exception e) {
            e.printstackTrace();
         }
        }
    }
         
    

        
    


