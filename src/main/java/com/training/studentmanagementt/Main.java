package com.training.studentmanagementt;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.studentmanagement.config.AppConfig;
import com.training.studentmanagement.model.Student;
import com.training.studentmanagement.service.StudentService;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
             Scanner sc = new Scanner(System.in)) {

            StudentService service = context.getBean(StudentService.class);

            int choice;

            do {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by Name");
                System.out.println("4. Search Student by ID");
                System.out.println("5. Update Student");
                System.out.println("6. Delete Student");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                try {
                    switch (choice) {

                        case 1:
                            System.out.print("Enter ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Full Name: ");
                            String name = sc.nextLine();

                            System.out.print("Enter Email: ");
                            String email = sc.nextLine();

                            System.out.print("Enter Course: ");
                            String course = sc.nextLine();

                            System.out.print("Enter Age: ");
                            int age = sc.nextInt();
                            sc.nextLine();

                            service.addStudent(
                                new Student(id, name, email, course, age));
                            break;

                        case 2:
                            List<Student> students = service.getAllStudents();

                            if (students.isEmpty()) {
                                System.out.println("No students found.");
                            } else {
                                for (Student student : students) {
                                    System.out.println(student);
                                }
                            }
                            break;

                        case 3:
                            System.out.print("Enter student name: ");
                            String searchName = sc.nextLine();

                            List<Student> results =
                                    service.searchStudents(searchName);

                            if (results.isEmpty()) {
                                System.out.println("No matching students found.");
                            } else {
                                results.forEach(System.out::println);
                            }
                            break;

                        case 4:
                            System.out.print("Enter student ID: ");
                            int searchId = sc.nextInt();
                            sc.nextLine();

                            Student found = service.getStudentById(searchId);

                            System.out.println(found != null
                                    ? found : "Student not found.");
                            break;

                        case 5:
                            System.out.print("Enter ID to update: ");
                            int updateId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter new Full Name: ");
                            String newName = sc.nextLine();

                            System.out.print("Enter new Email: ");
                            String newEmail = sc.nextLine();

                            System.out.print("Enter new Course: ");
                            String newCourse = sc.nextLine();

                            System.out.print("Enter new Age: ");
                            int newAge = sc.nextInt();
                            sc.nextLine();

                            boolean updated = service.updateStudent(
                                new Student(updateId, newName,
                                        newEmail, newCourse, newAge));

                            System.out.println(updated
                                    ? "Student updated successfully!"
                                    : "Student not found.");
                            break;

                        case 6:
                            System.out.print("Enter ID to delete: ");
                            int deleteId = sc.nextInt();
                            sc.nextLine();

                            boolean deleted = service.deleteStudent(deleteId);

                            System.out.println(deleted
                                    ? "Student deleted successfully!"
                                    : "Student not found.");
                            break;

                        case 0:
                            System.out.println("Thank you! Exiting...");
                            break;

                        default:
                            System.out.println("Invalid choice!");
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }

            } while (choice != 0);
        }
    }
}
