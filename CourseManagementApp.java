public class CourseManagementApp {

    public static void main(String[] args) {

        PracticalCourse practical1 = new PracticalCourse(
                "DCIT201", "Programming I", 3, "Computer Science", 4, "Computers"
        );

        PracticalCourse practical2 = new PracticalCourse(
                "DCIT204", "Data Structures", 3, "Computer Science", 3, "Computers"
        );

        TheoreticalCourse theoretical1 = new TheoreticalCourse(
                "DCIT203", "Digital Logic", 3, "Computer Science", 3, "Examination"
        );

        TheoreticalCourse theoretical2 = new TheoreticalCourse(
                "MATH121", "Calculus", 2, "Mathematics", 2, "Continuous Assessment"
        );

        Course[] courses = {
                practical1, practical2, theoretical1, theoretical2
        };

        System.out.println("UNIVERSITY COURSE MANAGEMENT SYSTEM");

        for (Course course : courses) {

            System.out.println("\n----------------------------");

            course.displayCourseDetails();

            System.out.println("Course Load: " + course.calculateCourseLoad());

            if (course instanceof PracticalCourse) {

                PracticalCourse practical = (PracticalCourse) course;

                System.out.println("Total Weekly Hours: " +
                        practical.calculateTotalWeeklyHours());
            }
        }

        System.out.println("\nTESTING INVALID CREDIT HOURS");

        try {
            Course invalidCourse = new Course(
                    "DCIT300", "Invalid Course", 0, "Computer Science"
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}