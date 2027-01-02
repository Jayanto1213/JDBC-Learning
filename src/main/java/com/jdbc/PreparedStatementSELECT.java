package com.jdbc;

import java.sql.*;
import java.util.Scanner;

public class PreparedStatementSELECT {
    public static void main(String[] args) {

        String url= "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        String query = "SELECT * FROM students WHERE id =?";

        try(
                Scanner sc =new Scanner(System.in);
                Connection connection = DriverManager.getConnection(url, username,password);
                PreparedStatement ps =connection.prepareStatement(query)

        ){
            System.out.println("Enter the id to see student Details :");
            int id= sc.nextInt();

            ps.setInt(1,id);

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    System.out.println("Student found ");

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                }
                else {
                    System.out.println("Student not found");
                }
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
