package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/jdbc_learning";
    private static final String USERNAME = "jdbc_user";
    private static final String PASSWORD = "JayJdbc@2026";
    public static Connection getConnection()throws SQLException{
        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }
}
