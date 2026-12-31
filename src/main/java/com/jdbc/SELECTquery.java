package com.jdbc;

import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class SELECTquery {
    public static void main(String[] args) {

        String url= "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);

            Statement statement = connection.createStatement();

            String query = "SELECT * FROM students";

            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()){

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");

                System.out.println("ID: "+id);
                System.out.println("Name: "+name);
                System.out.println("Age: "+age);
                System.out.println("----------------------------------------------------");
            }

            resultSet.close();
            statement.close();
            connection.close();

        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }
}
