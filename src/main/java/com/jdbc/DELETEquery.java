package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DELETEquery {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "JayJdbc@2026";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement statement = connection.createStatement();
            String query = "DELETE FROM students WHERE id IN(3,4,5,6,7,8)";

            int rows = statement.executeUpdate(query);

            System.out.println(rows+" Data deleted of Id : 3,4,5,6,7,8");
            statement.close();
            connection.close();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }
}
