package demostudentmanagementsystem;

class GradeReport {
public static void generate(Student s) {
    System.out.println("Grade Report for Student ID: " + s.getId());
    Course[] courses = s.getCourses();
    for (int i = 0; i < s.getCourseCount(); i++) {
        String grade;
        int marks = courses[i].getMarks();
        if (marks >= 90) grade = "A";
        else if (marks >= 75) grade = "B";
        else if (marks >= 60) grade = "C";
        else grade = "F";
        System.out.println(courses[i].getName() + ": " + marks + " -> Grade " + grade);
    }
}
}
