package com.jdbc;

import java.sql.*;
import java.util.Scanner;

public class SQLInjectionDemo {
    public static void main(String[] args) {

        String url= "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

//        Vulnerable example — using Statement

        try(
                Scanner sc =new Scanner(System.in);
                Connection connection = DriverManager.getConnection(url, username,password);
                Statement st = connection.createStatement()

        ){
            System.out.print("Enter username: ");
            String user = sc.nextLine();

            System.out.print("Enter password: ");
            String pass = sc.nextLine();


            String query = "SELECT * FROM user WHERE username ='"+user+"' And Password = '"+pass+"'";

            ResultSet rs =st.executeQuery(query);

            if (rs.next()) {
                System.out.println("Login successful!");
            } else {
                System.out.println("Invalid username or password.");
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }
}
