package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedStatementInsert {
    public static void main(String[] args) {


        String url= "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        String query = "INSERT INTO students(name, age) VALUES(?, ?)";

        try(
            Connection connection = DriverManager.getConnection(url,username,password);

            PreparedStatement ps =connection.prepareStatement(query))
        {

                ps.setString(1,"Jayanto");
                ps.setInt(2,24);

                int rows = ps.executeUpdate();

                System.out.println(rows + " student insert successfully");
            }

        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
