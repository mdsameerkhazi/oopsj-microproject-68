package model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {

    private String usn;
    private List<Grade> grades;
    private double gpa;

    public Student(String name, int age, String usn) {
        super(name, age);
        this.usn = usn;
        grades = new ArrayList<>();
        gpa = 0.0;
    }

    public String getUsn() {
        return usn;
    }

    public double getGpa() {
        return gpa;
    }

    public List<Grade> getGrades() {
        return grades;
    }

    public void addGrade(Grade grade) {
        grades.add(grade);
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    @Override
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("USN: " + usn);
        System.out.printf("GPA: %.2f%n", gpa);
    }
} 
