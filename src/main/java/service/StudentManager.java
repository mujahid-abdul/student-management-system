package service;

import java.util.ArrayList;
import model.Student;

public class StudentManager {

    // List to store students
    private ArrayList<Student> students;

    // Constructor
    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add a new student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("\nStudent added successfully!");
    }

    // Display all students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search student by ID
    public Student searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    // Update student information
    public boolean updateStudent(int id, String name, int age, String course) {
        Student student = searchStudent(id);

        if (student != null) {
            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            return true;
        }

        return false;
    }

    // Delete student
    public boolean deleteStudent(int id) {
        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }

    // Check if a student ID already exists
    public boolean studentExists(int id) {
        return searchStudent(id) != null;
    }

    // Get total number of students
    public int getTotalStudents() {
        return students.size();
    }
}