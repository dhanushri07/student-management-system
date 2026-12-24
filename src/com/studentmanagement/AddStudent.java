package com.studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddStudent {

    public static void main(String[] args) {

    	Scanner sc = MainMenu.sc;
    	
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management",
                "root",
                "your_password")) {

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            System.out.print("Enter marks: ");
            double marks = sc.nextDouble();

            String sql = "INSERT INTO students (name, email, course, marks) VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, course);
                ps.setDouble(4, marks);

                ps.executeUpdate();

                System.out.println("Student added successfully!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}