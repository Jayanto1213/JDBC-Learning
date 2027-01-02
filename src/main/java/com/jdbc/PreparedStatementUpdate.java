package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementUpdate {
    public static void main(String[] args) {

        String url ="jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        String query = "UPDATE students SET age = ? WHERE id= ?";

        try(
                Scanner sc = new Scanner(System.in);
                Connection connection = DriverManager.getConnection(url,username,password);
                PreparedStatement ps = connection.prepareStatement(query)
                ){
            System.out.println("Enter the student ID: ");
            int id = sc.nextInt();

            System.out.println("Enter new age : ");
            int age = sc.nextInt();

            ps.setInt(1,age);
            ps.setInt(2,id);

            int rows = ps.executeUpdate();

            if (rows>0){
                System.out.println(rows+" updated successfully");
            }
            else {
                System.out.println("Student id not found!!");
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }
}
