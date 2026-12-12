package main;

import java.util.Scanner;
import java.util.InputMismatchException;

import model.Student;
import model.Course;

import service.StudentService;
import service.CourseService;
import service.GradeService;
import service.MeritService;

import exception.InvalidMarksException;
import exception.StudentNotFoundException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();

        GradeService gradeService =
            new GradeService(studentService, courseService);

        MeritService meritService = new MeritService();

        int choice = -1;

        do {

            System.out.println("\n===== STUDENT RESULT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. View Students");
            System.out.println("4. View Courses");
            System.out.println("5. Assign Marks");
            System.out.println("6. View Student Result");
            System.out.println("7. Display Merit List");
            System.out.println("0. Exit");

            try {

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter student name: ");
                        String name = sc.nextLine().trim();

                        System.out.print("Enter age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter USN: ");
                        String usn = sc.nextLine().trim();

                        if (name.isEmpty() || usn.isEmpty() || age <= 0) {
                            System.out.println("Invalid student details.");
                            break;
                        }

                        Student student = new Student(name, age, usn);

                        studentService.addStudent(student);

                        break;

                    case 2:

                        System.out.print("Enter course ID: ");
                        String courseId = sc.nextLine().trim();

                        System.out.print("Enter course name: ");
                        String courseName = sc.nextLine().trim();

                        System.out.print("Enter credits: ");
                        int credits = Integer.parseInt(sc.nextLine());

                        Course course =
                            new Course(courseId, courseName, credits);

                        courseService.addCourse(course);

                        break;

                    case 3:

                        studentService.displayAllStudents();

                        break;

                    case 4:

                        courseService.displayCourses();

                        break;

                    case 5:

                        System.out.print("Enter student USN: ");
                        String studentUsn = sc.nextLine().trim();

                        System.out.print("Enter course ID: ");
                        String cid = sc.nextLine().trim();

                        System.out.print("Enter marks: ");
                        int marks = Integer.parseInt(sc.nextLine());

                        gradeService.assignMarks(studentUsn, cid, marks);

                        break;

                    case 6:

                        System.out.print("Enter student USN: ");
                        String searchUsn = sc.nextLine().trim();

                        gradeService.displayResult(searchUsn);

                        break;

                    case 7:

                        meritService.displayMeritList(
                            studentService.getAllStudents()
                        );

                        break;

                    case 0:

                        System.out.println("Exiting application...");
                        break;

                    default:

                        System.out.println("Invalid menu choice.");
                }

            } catch (InvalidMarksException |
                     StudentNotFoundException |
                     IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Invalid input.");

            }

        } while (choice != 0);

        sc.close();
    }
}