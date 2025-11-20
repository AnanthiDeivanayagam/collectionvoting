package com.vote;
import java.sql.*;

public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/voting_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Proteious@123";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
