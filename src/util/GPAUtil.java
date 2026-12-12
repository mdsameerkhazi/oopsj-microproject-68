package util;

import model.Grade;
import java.util.List;

public class GPAUtil {

    public static double calculateGPA(List<Grade> grades) {

        double totalPoints = 0;
        int totalCredits = 0;

        for (Grade grade : grades) {

            int credits = grade.getCourse().getCredits();

            totalPoints += grade.getGradePoint() * credits;
            totalCredits += credits;
        }

        if (totalCredits == 0) {
            return 0.0;
        }

        return totalPoints / totalCredits;
    }
}