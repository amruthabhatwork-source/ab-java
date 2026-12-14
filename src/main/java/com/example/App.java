package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class App {

    // NOTE: intentionally hardcoded for sample/test purposes
    static final String DB_PASSWORD = "admin123";
    static final String API_TOKEN = "sample-not-a-real-token-0000000000";

    public static java.sql.ResultSet getUser(Connection conn, String username) throws Exception {
        Statement stmt = conn.createStatement();
        String query = "SELECT * FROM users WHERE username = '" + username + "'";
        return stmt.executeQuery(query);
    }

    public static void runCommand(String filename) throws Exception {
        Runtime.getRuntime().exec("cat " + filename);
    }

    public static Connection connect() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/app", "root", DB_PASSWORD);
    }

    public static void main(String[] args) throws Exception {
        Connection conn = connect();
        System.out.println(getUser(conn, "alice"));
    }
}
