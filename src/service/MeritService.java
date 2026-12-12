package service;

import model.Student;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MeritService {

    public void displayMeritList(List<Student> students) {

        List<Student> meritList = new ArrayList<>();

        for (Student student : students) {

            if (!student.getGrades().isEmpty()) {
                meritList.add(student);
            }
        }

        meritList.sort(
            Comparator.comparingDouble(Student::getGpa).reversed()
        );

        System.out.println("\n========== MERIT LIST ==========");

        if (meritList.isEmpty()) {
            System.out.println("No results available.");
            return;
        }

        System.out.printf("%-8s %-15s %-15s %-8s%n",
                "Rank", "USN", "Name", "GPA");

        int rank = 1;

        for (Student student : meritList) {

            System.out.printf("%-8d %-15s %-15s %.2f%n",
                    rank++,
                    student.getUsn(),
                    student.getName(),
                    student.getGpa()
            );
        }
    }
}