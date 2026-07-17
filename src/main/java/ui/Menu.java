package ui;

import java.util.Scanner;
import model.Student;
import service.StudentManager;

public class Menu {

    private StudentManager manager;
    private Scanner scanner;

    // Constructor
    public Menu() {
        manager = new StudentManager();
        scanner = new Scanner(System.in);
    }

    // Start the application
    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Total Students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("\nTotal Students: " + manager.getTotalStudents());
                    break;

                case 7:
                    running = false;
                    System.out.println("\nThank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }

    // Add Student
    private void addStudent() {

        System.out.println("\n----- Add Student -----");

        System.out.print("Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (manager.studentExists(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Course: ");
        String course = scanner.nextLine();

        Student student = new Student(id, name, age, course);

        manager.addStudent(student);
    }

    // Search Student
    private void searchStudent() {

        System.out.print("\nEnter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        Student student = manager.searchStudent(id);

        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found.");
        }
    }

    // Update Student
    private void updateStudent() {

        System.out.print("\nEnter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        Student student = manager.searchStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("New Name: ");
        String name = scanner.nextLine();

        System.out.print("New Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("New Course: ");
        String course = scanner.nextLine();

        boolean updated = manager.updateStudent(id, name, age, course);

        if (updated) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Update failed.");
        }
    }

    // Delete Student
    private void deleteStudent() {

        System.out.print("\nEnter Student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        boolean deleted = manager.deleteStudent(id);

        if (deleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }
}