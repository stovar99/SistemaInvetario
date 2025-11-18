package com.DAO;
import java.sql.*;
public class DBUtil {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=InventarioDB;encrypt=false;";
    private static final String USER = "admin";
    private static final String PASS = "admin";

    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
