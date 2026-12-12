package service;
import model.Person;
import model.Student;
import exception.StudentNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {

        for (Student s : students) {

            if (s.getUsn().equalsIgnoreCase(student.getUsn())) {
                System.out.println("Student already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    public Student findStudent(String usn)
            throws StudentNotFoundException {

        for (Student student : students) {

            if (student.getUsn().equalsIgnoreCase(usn)) {
                return student;
            }
        }

        throw new StudentNotFoundException(
            "Student with USN " + usn + " not found."
        );
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student student : students) {

            Person person = student;
            person.displayDetails();
            System.out.println("--------------------");
        }
    }
}