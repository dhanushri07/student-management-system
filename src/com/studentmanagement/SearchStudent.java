package com.studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchStudent {

    public static void main(String[] args) {

    	Scanner sc = MainMenu.sc;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management",
                "root",
                "your_password")) {

            System.out.print("Enter student ID to search: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM students WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("Marks: " + rs.getDouble("marks"));

                } else {
                    System.out.println("Student not found!");
                }

                rs.close();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}