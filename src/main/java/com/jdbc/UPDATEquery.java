package com.jdbc;

import java.sql.*;

public class UPDATEquery {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "JayJdbc@2026";

        String query = "UPDATE students " +
                "SET age =24 " +
                "WHERE id=1";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement statement = connection.createStatement();

            int rowsAffected = statement.executeUpdate(query);

            System.out.println(rowsAffected+ " student updated successfully");

            statement.close();
            connection.close();
        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }
}
