package com.jdbc;

import java.sql.*;

public class ACIDExample {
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

        double amount =1000.00;

        try(
                Connection connection= DriverManager.getConnection(url,username,password);
                ){
            //isolation
            connection.setTransactionIsolation(
                    connection.TRANSACTION_SERIALIZABLE
            );

            connection.setAutoCommit(false);



            try(
                    PreparedStatement debit = connection.prepareStatement(debitQuery);
                    PreparedStatement credit = connection.prepareStatement(creditQuery)
                    ){
                if (!accountExists(connection,1)||
                !accountExists(connection,2)){
                    throw new SQLException("Account not found");
                }

                debit.setDouble(1,amount);
                debit.setInt(2,1);
                debit.setDouble(3,amount);

                int debitResult = debit.executeUpdate();
                if (debitResult!=1){
                    throw new SQLException("Insufficient balance");
                }

                credit.setDouble(1,amount);
                credit.setInt(2,2);

                int creditResult = credit.executeUpdate();
                if (creditResult!=1){
                    throw new SQLException("Credit operation failed.");
                }
                // CONSISTENCY: Both operations succeeded
                // DURABILITY: Commit saves the transaction
                connection.commit();
                System.out.println("Transaction successful!");


            }
            catch (SQLException e){
                connection.rollback();

                System.out.println("Transaction failed. amount returned to sender account.");
                System.out.println(e.getMessage());
            }
            System.out.println("\n Final account balance : ");
            String selectQuery = "SELECT id,name,balance FROM bank_account";
            try(
                    PreparedStatement ps = connection.prepareStatement(selectQuery);
                    ResultSet rs = ps.executeQuery()
                    ){

                while(rs.next()){

                    System.out.println(
                            rs.getInt("id")+"|"+
                                    rs.getString("name")+"| ₹"+
                                    rs.getDouble("balance")
                    );
                }
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    private static boolean accountExists(
            Connection connection,int id)throws SQLException{

        String query ="SELECT id FROM bank_account WHERE id= ?";

        try(
                PreparedStatement ps = connection.prepareStatement(query)
                ){
            ps.setInt(1,id);

            try(ResultSet rs = ps.executeQuery())
            {
                return rs.next();
            }
        }
    }
}
