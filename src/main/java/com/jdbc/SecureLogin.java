package com.jdbc;

import java.sql.*;
import java.util.Scanner;

public class SecureLogin {
    public static void main(String[] args) {

        String url= "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";


        String query = "SELECT * FROM user WHERE username =? AND password =?";

        try(
                Scanner sc = new Scanner(System.in);
                Connection connection = DriverManager.getConnection(url,username,password);

                PreparedStatement ps = connection.prepareStatement(query)
                )
        {

            System.out.print("Enter username: ");
            String user = sc.nextLine();

            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            ps.setString(1,user);
            ps.setString(2,pass);


            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    System.out.println("Login successful");
                }
                else {
                    System.out.println("Invalid username or password");
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
