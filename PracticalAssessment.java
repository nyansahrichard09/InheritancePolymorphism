public class PracticalAssessment extends Assessment {

    private double labScore;
    private double practicalExamScore;

    public PracticalAssessment(String assessmentId, String studentName,
                               String studentId, double labScore,
                               double practicalExamScore) {

        super(assessmentId, studentName, studentId);

        if (!Double.isFinite(labScore) || labScore < 0 || labScore > 60) {
            throw new IllegalArgumentException("Laboratory score must be between 0 and 60.");
        }

        if (!Double.isFinite(practicalExamScore) || practicalExamScore < 0 || practicalExamScore > 40) {
            throw new IllegalArgumentException("Practical examination score must be between 0 and 40.");
        }

        this.labScore = labScore;
        this.practicalExamScore = practicalExamScore;
    }

    @Override
    public double calculateFinalScore() {
        return labScore + practicalExamScore;
    }
}