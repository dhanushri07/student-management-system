package com.studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

    	Scanner sc = MainMenu.sc;

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management",
                "root",
                "your_password")) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter new marks: ");
            double marks = sc.nextDouble();

            String sql = "UPDATE students SET marks = ? WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setDouble(1, marks);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student updated successfully!");
                } else {
                    System.out.println("Student ID not found!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}