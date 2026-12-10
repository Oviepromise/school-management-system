package com.school;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;


public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("Connected to school_db successfully");
            try {
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT id, full_name, class, teacher_id, FROM students");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " - " + rs.getString("full_name")
                            + " - " + rs.getString("class") + " - Teacher: " + rs.getString("teacher_id"));
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Failed to connect");
        }
    }
}
