package service;

import model.Student;
import model.Course;
import model.Grade;

import exception.InvalidMarksException;
import exception.StudentNotFoundException;

import util.GPAUtil;

public class GradeService {

    private StudentService studentService;
    private CourseService courseService;

    public GradeService(StudentService studentService,
                        CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    public void assignMarks(String usn, String courseId, int marks)
            throws InvalidMarksException, StudentNotFoundException {

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException(
                "Marks must be between 0 and 100."
            );
        }

        Student student = studentService.findStudent(usn);

        Course course = courseService.findCourse(courseId);

        if (course == null) {
            throw new IllegalArgumentException("Course not found.");
        }

        for (Grade grade : student.getGrades()) {

            if (grade.getCourse().getCourseId()
                    .equalsIgnoreCase(courseId)) {

                throw new IllegalArgumentException(
                    "Marks already assigned for this course."
                );
            }
        }

        Grade grade = new Grade(course, marks);

        student.addGrade(grade);

        double gpa = GPAUtil.calculateGPA(student.getGrades());

        student.setGpa(gpa);

        System.out.println("Marks assigned successfully!");
    }

    public void displayResult(String usn)
            throws StudentNotFoundException {

        Student student = studentService.findStudent(usn);

        System.out.println("\n========== STUDENT RESULT ==========");
        System.out.println("Name: " + student.getName());
        System.out.println("USN: " + student.getUsn());

        if (student.getGrades().isEmpty()) {
            System.out.println("No grades available.");
            return;
        }

        boolean overallPass = true;

        for (Grade grade : student.getGrades()) {

            System.out.println(
                grade.getCourse().getCourseName()
                + " | Marks: " + grade.getMarks()
                + " | Grade: " + grade.getLetterGrade()
                + " | Grade Point: " + grade.getGradePoint()
            );

            if (!grade.isPassed()) {
                overallPass = false;
            }
        }

        System.out.printf("GPA: %.2f%n", student.getGpa());

        System.out.println(
            "Result: " + (overallPass ? "PASS" : "FAIL")
        );
    }
}