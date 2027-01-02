package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementDelete {
    public static void main(String[] args) {
        String url ="jdbc:mysql://localhost:3306/jdbc_learning";
        String username ="jdbc_user";
        String password = "Jdbc@2026";

        String query = "DELETE FROM students WHERE id = ?";

        try(
                Scanner sc = new Scanner(System.in);
                Connection connection = DriverManager.getConnection(url,username,password);
                PreparedStatement ps = connection.prepareStatement(query) )
        {
            System.out.println("Enter the Id to delete the data:");
            int id = sc.nextInt();

            ps.setInt(1,id);

            int rows = ps.executeUpdate();

            if (rows>0){
                System.out.println(rows+"student record deleted successfully. ID: "+id);
            }
            else {
                System.out.println("ID not present");
            }

        }
        catch (SQLException e){
                    e.printStackTrace();
        }

    }
}
