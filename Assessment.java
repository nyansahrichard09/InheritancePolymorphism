public abstract class Assessment {

    protected String assessmentId;
    protected String studentName;
    protected String studentId;

    public Assessment(String assessmentId, String studentName, String studentId) {

        this.assessmentId = assessmentId;
        this.studentName = studentName;
        this.studentId = studentId;
    }

    public abstract double calculateFinalScore();

    public void displayAssessmentDetails() {

        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
    }
}