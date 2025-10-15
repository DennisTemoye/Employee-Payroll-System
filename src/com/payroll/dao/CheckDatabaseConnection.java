package com.payroll.dao;

import java.sql.Connection;

public class CheckDatabaseConnection {
    public Connection conn;
    public CheckDatabaseConnection() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                System.out.println("Connection failed!");
                return;
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}
