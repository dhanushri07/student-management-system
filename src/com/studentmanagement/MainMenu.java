package com.studentmanagement;

import java.util.Scanner;

public class MainMenu {

    public static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n============================");
            System.out.println(" STUDENT MANAGEMENT SYSTEM");
            System.out.println("============================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                System.out.println("Invalid choice!");
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    AddStudent.main(args);
                    break;

                case 2:
                    ViewStudents.main(args);
                    break;

                case 3:
                    UpdateStudent.main(args);
                    break;

                case 4:
                    DeleteStudent.main(args);
                    break;

                case 5:
                    SearchStudent.main(args);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}