public class TheoreticalCourse extends Course {

    private int lectureSessions;
    private String assessmentType;

    public TheoreticalCourse(String courseCode, String courseTitle, int creditHours,
                             String department, int lectureSessions, String assessmentType) {

        super(courseCode, courseTitle, creditHours, department);

        if (lectureSessions < 0) {
            throw new IllegalArgumentException("Lecture sessions cannot be negative.");
        }

        this.lectureSessions = lectureSessions;
        this.assessmentType = assessmentType;
    }

    @Override
    public void displayCourseDetails() {

        super.displayCourseDetails();

        System.out.println("Lecture Sessions: " + lectureSessions);
        System.out.println("Assessment Type: " + assessmentType);
    }
}