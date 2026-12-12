package service;

import model.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {

        if (course.getCredits() <= 0) {
            System.out.println("Credits must be greater than zero.");
            return;
        }

        if (course.getCourseId().trim().isEmpty()
                || course.getCourseName().trim().isEmpty()) {
            System.out.println("Course details cannot be empty.");
            return;
        }

        for (Course c : courses) {

            if (c.getCourseId().equalsIgnoreCase(course.getCourseId())) {
                System.out.println("Course already exists!");
                return;
            }
        }

        courses.add(course);
        System.out.println("Course added successfully!");
    }

    public Course findCourse(String courseId) {

        for (Course course : courses) {

            if (course.getCourseId().equalsIgnoreCase(courseId)) {
                return course;
            }
        }

        return null;
    }

    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {
            course.displayCourse();
        }
    }
}

