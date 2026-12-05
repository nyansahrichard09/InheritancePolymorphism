import java.util.ArrayList;

public class AssessmentManager {

    public static void main(String[] args) {

        ArrayList<Assessment> assessments = new ArrayList<>();

        assessments.add(new ExaminationAssessment(
                "A001", "Richard Nyansah", "UG001", 25, 65
        ));

        assessments.add(new ExaminationAssessment(
                "A002", "Comfort Sarpong", "UG002", 27, 55
        ));

        assessments.add(new ProjectAssessment(
                "A003", "Victor Amoah", "UG003", 45, 40
        ));

        assessments.add(new ProjectAssessment(
                "A004", "Richmond Mensah", "UG004", 35, 30
        ));

        assessments.add(new PracticalAssessment(
                "A005", "Daniel Asare", "UG005", 55, 35
        ));

        assessments.add(new PracticalAssessment(
                "A006", "Michael Owusu", "UG006", 40, 25
        ));

        double totalScore = 0;

        System.out.println("UNIVERSITY ASSESSMENT PROCESSING SYSTEM");

        for (Assessment assessment : assessments) {

            System.out.println("\n----------------------------");

            assessment.displayAssessmentDetails();

            double finalScore = assessment.calculateFinalScore();

            System.out.println("Final Score: " + finalScore);

            totalScore += finalScore;
        }

        double averageScore = totalScore / assessments.size();

        System.out.println("\n----------------------------");
        System.out.println("Average Final Score: " + averageScore);

        System.out.println("\nSTUDENTS WHO SCORED 70 OR ABOVE");

        for (Assessment assessment : assessments) {

            if (assessment.calculateFinalScore() >= 70) {

                assessment.displayAssessmentDetails();

                System.out.println("Final Score: " +
                        assessment.calculateFinalScore());

                System.out.println();
            }
        }
    }
}