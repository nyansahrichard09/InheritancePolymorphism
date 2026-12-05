public class ExaminationAssessment extends Assessment {

    private double assignmentScore;
    private double examinationScore;

    public ExaminationAssessment(String assessmentId, String studentName,
                                 String studentId, double assignmentScore,
                                 double examinationScore) {

        super(assessmentId, studentName, studentId);

        if (!Double.isFinite(assignmentScore) || assignmentScore < 0 || assignmentScore > 30) {
            throw new IllegalArgumentException("Assignment score must be between 0 and 30.");
        }

        if (!Double.isFinite(examinationScore) || examinationScore < 0 || examinationScore > 70) {
            throw new IllegalArgumentException("Examination score must be between 0 and 70.");
        }

        this.assignmentScore = assignmentScore;
        this.examinationScore = examinationScore;
    }

    @Override
    public double calculateFinalScore() {
        return assignmentScore + examinationScore;
    }
}