package com.school;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = "jbc:mysql://localhost:3306/school_db";
                String user = "root";
                String password = "Promise#06";
                return DriverManager.getConnection(url, user, password);
            } catch (Exception e) {
                System.out.println("Connection failed: " + e.getMessage());
                return null;
            }
        }
    }


