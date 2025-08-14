package demostudentmanagementsystem;
import java.util.Scanner;

class Student {
    private String name;
    private int id;
    private Course[] courses;
    private int courseCount;

    Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.courses = new Course[5]; // Max 5 courses
        this.courseCount = 0;
    }

    public int getId() {
        return id;
    }

    public void addCourse(Course c) {
        if (courseCount < 5) {
            courses[courseCount++] = c;
        } else {
            System.out.println("Cannot add more courses.");
        }
    }

    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + id);
        for (int i = 0; i < courseCount; i++) {
            System.out.println("Course: " + courses[i].getName() + " (ID: " + courses[i].getId() + ")");
            System.out.println("Marks: " + courses[i].getMarks());
        }
    }

    public Course[] getCourses() {
        return courses;
    }

    public int getCourseCount() {
        return courseCount;
    }
}

