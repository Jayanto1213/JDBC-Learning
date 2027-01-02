package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementDynamicInsert {
    public static void main(String[] args) {


        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        String query = "INSERT INTO students(name , age ) VALUES(?, ?)";

        try(
                Scanner sc =new Scanner(System.in);
                Connection connection = DriverManager.getConnection(url, username,password);
                PreparedStatement ps =connection.prepareStatement(query)

                ){
            System.out.println("Enter the name of the student: ");
            String name = sc.nextLine();

            System.out.println("Enter the age of the student: ");
            int age = sc.nextInt();

            ps.setString(1,name);
            ps.setInt(2,age);

            int rows = ps.executeUpdate();

            System.out.println("1 data added successfully");

        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
    }
}
