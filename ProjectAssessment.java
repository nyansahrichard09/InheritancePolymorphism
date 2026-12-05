public class ProjectAssessment extends Assessment {

    private double projectScore;
    private double presentationScore;

    public ProjectAssessment(String assessmentId, String studentName,
                             String studentId, double projectScore,
                             double presentationScore) {

        super(assessmentId, studentName, studentId);

        if (!Double.isFinite(projectScore) || projectScore < 0 || projectScore > 50) {
            throw new IllegalArgumentException("Project score must be between 0 and 50.");
        }

        if (!Double.isFinite(presentationScore) || presentationScore < 0 || presentationScore > 50) {
            throw new IllegalArgumentException("Presentation score must be between 0 and 50.");
        }

        this.projectScore = projectScore;
        this.presentationScore = presentationScore;
    }

    @Override
    public double calculateFinalScore() {
        return projectScore + presentationScore;
    }
}