package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BatchInsert {
    public static void main(String[] args) {

        String url= "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        String query = "INSERT INTO students (name, age) VALUES(?, ?)";

        try(
                Connection connection= DriverManager.getConnection(url,username,password);
                PreparedStatement ps = connection.prepareStatement(query);
                ){
            ps.setString(1,"Patel");
            ps.setInt(2,26);
            ps.addBatch();

            ps.setString(1,"Isha");
            ps.setInt(2,23);
            ps.addBatch();

            ps.setString(1,"Manisha");
            ps.setInt(2,31);
            ps.addBatch();

            //execute all operatins
            int[] results =ps.executeBatch();

            System.out.println("Batch executes successfully");
            System.out.println("Total operations : "+results.length);

        }
        catch (SQLException w){
            w.printStackTrace();
        }
    }
}
