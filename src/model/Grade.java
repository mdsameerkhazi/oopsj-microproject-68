package model;

public class Grade {

    private Course course;
    private int marks;
    private String letterGrade;
    private double gradePoint;

    public Grade(Course course, int marks) {
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    private void calculateGrade() {

        if (marks >= 90) {
            letterGrade = "O";
            gradePoint = 10;
        } else if (marks >= 80) {
            letterGrade = "A+";
            gradePoint = 9;
        } else if (marks >= 70) {
            letterGrade = "A";
            gradePoint = 8;
        } else if (marks >= 60) {
            letterGrade = "B+";
            gradePoint = 7;
        } else if (marks >= 50) {
            letterGrade = "B";
            gradePoint = 6;
        } else if (marks >= 40) {
            letterGrade = "C";
            gradePoint = 5;
        } else {
            letterGrade = "F";
            gradePoint = 0;
        }
    }

    public Course getCourse() {
        return course;
    }

    public int getMarks() {
        return marks;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    public double getGradePoint() {
        return gradePoint;
    }

    public boolean isPassed() {
        return marks >= 40;
    }
}