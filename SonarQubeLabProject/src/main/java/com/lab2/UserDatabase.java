package com.lab2;
import java.sql.Connection; 
import java.sql.DriverManager; 
import java.sql.ResultSet; 
import java.sql.Statement; 
 
public class UserDatabase { 
 
    private String url = "jdbc:mysql://localhost:3306/users"; 
    private String user = "root"; 
    private String password = "password"; 
 
    public void getUserData(String username) { 
        try (Connection conn = DriverManager.getConnection(url, 
user, password); 
             Statement stmt = conn.createStatement()) { 
 
            String query = "SELECT * FROM users WHERE username = 
'" + username + "'"; 
            ResultSet rs = stmt.executeQuery(query); 
            while (rs.next()) { 
                System.out.println("User: " + 
rs.getString("username")); 
            } 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
}