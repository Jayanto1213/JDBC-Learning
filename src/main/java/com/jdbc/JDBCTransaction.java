package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBCTransaction {
    public static void main(String[] args) {

        String url ="jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "jdbc_user";
        String password = "Jdbc@2026";

        String debitQuery = "UPDATE bank_account " +
                "SET balance = balance-? " +
                "WHERE id =? " +
                "AND balance>=?";

        String creditQuery = "UPDATE bank_account " +
                "SET balance = balance+ ? " +
                "WHERE id =?";

        try(
                Connection connection = DriverManager.getConnection(url,username,password)
                ){
            //disable auto commit
            connection.setAutoCommit(false);

            try(
                    PreparedStatement debit = connection.prepareStatement(debitQuery);
                    PreparedStatement credit = connection.prepareStatement(creditQuery)
                    ){

                double amount = 1000.00;

                //deduct money from account A
                debit.setDouble(1,amount);
                debit.setInt(2,1);
                debit.setDouble(3,amount);

                int debitRows = debit.executeUpdate();

                if (debitRows!=1){
                    throw new SQLException("Insufficient balance or account not found");
                }

                //add money to account B

                credit.setDouble(1,amount);
                credit.setDouble(2,9);

                int creditRows = credit.executeUpdate();

                if (creditRows!=1){
                    throw new SQLException("Receiver account not found");
                }

                connection.commit();

                System.out.println("Transaction successful");
                System.out.println("₹" + amount + " transferred successfully");

            }
            catch (SQLException e){
                connection.rollback();

                System.out.println("Transaction failed !!");
                System.out.println("All changes rollback");

                e.printStackTrace();
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }


    }
}
